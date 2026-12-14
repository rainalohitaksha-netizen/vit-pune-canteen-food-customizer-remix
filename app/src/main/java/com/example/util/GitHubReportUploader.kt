package com.example.util

import android.content.Context
import android.util.Base64
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

/**
 * Uploads Admin monthly revenue report PDFs directly to the GitHub storage repository:
 * https://github.com/rainalohitaksha-netizen/vit-pune-canteen-revenue-report-storage
 */
object GitHubReportUploader {
    const val REPO_OWNER = "rainalohitaksha-netizen"
    const val REPO_NAME = "vit-pune-canteen-revenue-report-storage"
    const val REPO_URL = "https://github.com/$REPO_OWNER/$REPO_NAME.git"

    private const val PREFS_NAME = "vit_canteen_prefs"
    private const val KEY_GITHUB_TOKEN = "github_revenue_report_token"

    fun getToken(context: Context): String {
        val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val saved = prefs.getString(KEY_GITHUB_TOKEN, "")?.trim().orEmpty()
        if (saved.isNotBlank()) return saved
        return BuildConfig.GITHUB_REPORT_TOKEN.trim()
    }

    fun saveToken(context: Context, token: String) {
        val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_GITHUB_TOKEN, token.trim()).apply()
    }

    suspend fun uploadPdf(
        context: Context,
        fileName: String,
        pdfBytes: ByteArray
    ): Result<String> = withContext(Dispatchers.IO) {
        val token = getToken(context)
        if (token.isBlank()) {
            return@withContext Result.failure(
                IllegalStateException("GitHub token not set. Tap 'Set GitHub Token' to connect repo upload.")
            )
        }

        val fullFileName = if (fileName.endsWith(".pdf", ignoreCase = true)) fileName else "$fileName.pdf"
        val safeName = fullFileName.replace(Regex("[^A-Za-z0-9._-]"), "_")
        val apiUrl = "https://api.github.com/repos/$REPO_OWNER/$REPO_NAME/contents/reports/$safeName"

        try {
            // Check if file already exists to retrieve its SHA for updating
            val existingSha = fetchExistingSha(apiUrl, token)

            val payload = JSONObject().apply {
                put("message", "Upload revenue report $safeName")
                put("content", Base64.encodeToString(pdfBytes, Base64.NO_WRAP))
                if (!existingSha.isNullOrBlank()) {
                    put("sha", existingSha)
                }
            }

            val conn = (URL(apiUrl).openConnection() as HttpURLConnection).apply {
                requestMethod = "PUT"
                connectTimeout = 15000
                readTimeout = 20000
                doOutput = true
                setRequestProperty("Authorization", "Bearer $token")
                setRequestProperty("Accept", "application/vnd.github+json")
                setRequestProperty("X-GitHub-Api-Version", "2022-11-28")
                setRequestProperty("Content-Type", "application/json; charset=utf-8")
            }

            OutputStreamWriter(conn.outputStream, Charsets.UTF_8).use { writer ->
                writer.write(payload.toString())
                writer.flush()
            }

            val code = conn.responseCode
            val body = readResponseBody(conn, code in 200..299)
            conn.disconnect()

            if (code in 200..299) {
                Result.success("reports/$safeName")
            } else {
                val errMsg = runCatching { JSONObject(body).optString("message", body) }.getOrDefault(body)
                Result.failure(Exception("GitHub upload failed (HTTP $code): $errMsg"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun fetchExistingSha(apiUrl: String, token: String): String? {
        return try {
            val conn = (URL(apiUrl).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 10000
                readTimeout = 10000
                setRequestProperty("Authorization", "Bearer $token")
                setRequestProperty("Accept", "application/vnd.github+json")
                setRequestProperty("X-GitHub-Api-Version", "2022-11-28")
            }
            val code = conn.responseCode
            val sha = if (code == 200) {
                val body = readResponseBody(conn, true)
                JSONObject(body).optString("sha").takeIf { it.isNotBlank() }
            } else {
                null
            }
            conn.disconnect()
            sha
        } catch (_: Exception) {
            null
        }
    }

    private fun readResponseBody(conn: HttpURLConnection, isSuccess: Boolean): String {
        val stream = if (isSuccess) conn.inputStream else (conn.errorStream ?: conn.inputStream)
        if (stream == null) return ""
        return BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use { it.readText() }
    }
}
