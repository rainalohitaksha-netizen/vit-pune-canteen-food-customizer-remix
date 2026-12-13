package com.example

import android.content.Context
import androidx.core.content.ContextCompat
import androidx.test.core.app.ApplicationProvider
import com.example.data.MenuCatalog
import com.example.data.model.MenuCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class MenuImagesAndCatalogTest {

    @Test
    fun `menu catalog contains all 102 items across 10 categories from menu board`() {
        val items = MenuCatalog.items
        assertEquals("Expected exact 102 menu items from the menu board", 102, items.size)
        assertEquals("Expected unique IDs for all menu items", 102, items.map { it.id }.toSet().size)

        assertEquals(5, items.count { it.category == MenuCategory.DRINKS })
        assertEquals(11, items.count { it.category == MenuCategory.BREAKFAST })
        assertEquals(13, items.count { it.category == MenuCategory.SOUTH_INDIAN })
        assertEquals(10, items.count { it.category == MenuCategory.SNACKS })
        assertEquals(9, items.count { it.category == MenuCategory.CHINESE })
        assertEquals(12, items.count { it.category == MenuCategory.SIDES })
        assertEquals(12, items.count { it.category == MenuCategory.MAIN_COURSE })
        assertEquals(12, items.count { it.category == MenuCategory.INDIAN_BREADS })
        assertEquals(11, items.count { it.category == MenuCategory.RICE })
        assertEquals(7, items.count { it.category == MenuCategory.THALI })
    }

    @Test
    fun `key menu items have exact prices from menu board`() {
        val byName = MenuCatalog.items.associateBy { it.name }
        assertEquals(15.0, byName["Tea"]?.price ?: -1.0, 0.01)
        assertEquals(10.0, byName["Cutting Tea"]?.price ?: -1.0, 0.01)
        assertEquals(25.0, byName["Hot Coffee"]?.price ?: -1.0, 0.01)
        assertEquals(25.0, byName["Pohe"]?.price ?: -1.0, 0.01)
        assertEquals(55.0, byName["Misal Pav"]?.price ?: -1.0, 0.01)
        assertEquals(60.0, byName["Masala Dosa"]?.price ?: -1.0, 0.01)
        assertEquals(20.0, byName["Vada Pav"]?.price ?: -1.0, 0.01)
        assertEquals(130.0, byName["Paneer Chilly"]?.price ?: -1.0, 0.01)
        assertEquals(80.0, byName["Veg Cheese Grilled Sandwich"]?.price ?: -1.0, 0.01)
        assertEquals(130.0, byName["Paneer Tikka Masala"]?.price ?: -1.0, 0.01)
        assertEquals(5.0, byName["Extra Pav (Single)"]?.price ?: -1.0, 0.01)
        assertEquals(90.0, byName["Veg Biryani"]?.price ?: -1.0, 0.01)
        assertEquals(120.0, byName["Special Thali"]?.price ?: -1.0, 0.01)
    }

    @Test
    fun `all menu items have valid uploaded drawable resources and image URLs`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val items = MenuCatalog.items

        items.forEach { item ->
            assertTrue("Dish '${item.name}' must have a non-blank name", item.name.isNotBlank())
            assertTrue("Dish '${item.name}' must have a non-blank description", item.description.isNotBlank())
            assertTrue("Dish '${item.name}' must have price > 0", item.price > 0.0)
            assertTrue("Dish '${item.name}' must have dislikableIngredients", item.dislikableIngredients.isNotEmpty())

            val hasValidUrl = !item.imageUrl.isNullOrBlank() && item.imageUrl!!.startsWith("https://")
            val hasDrawable = item.drawableResId != null
            assertTrue(
                "Dish '${item.name}' must have either a bundled drawable or an https imageUrl",
                hasValidUrl || hasDrawable
            )

            if (item.drawableResId != null) {
                val drawable = ContextCompat.getDrawable(context, item.drawableResId!!)
                assertNotNull("Drawable resource for '${item.name}' failed to load", drawable)
            }
        }
    }
}
