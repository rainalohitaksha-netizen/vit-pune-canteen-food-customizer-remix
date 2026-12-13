package com.example.data

import com.example.R
import com.example.data.model.MenuCategory
import com.example.data.model.MenuItem

object MenuCatalog {

    private const val IMG_TEA = "https://images.unsplash.com/photo-1571934811356-5cc061b6821f?auto=format&fit=crop&w=600&q=80"
    private const val IMG_COFFEE = "https://images.unsplash.com/photo-1509042239860-f550ce710b93?auto=format&fit=crop&w=600&q=80"
    private const val IMG_POHA_BREAKFAST = "https://images.unsplash.com/photo-1630409346824-4f0e7b080087?auto=format&fit=crop&w=600&q=80"
    private const val IMG_IDLI_VADA = "https://images.unsplash.com/photo-1589301760014-d929f3979dbc?auto=format&fit=crop&w=600&q=80"
    private const val IMG_MISAL = "https://images.unsplash.com/photo-1601050690597-df0568f70950?auto=format&fit=crop&w=600&q=80"
    private const val IMG_DOSA = "https://images.unsplash.com/photo-1668236543090-82eba5ee5976?auto=format&fit=crop&w=600&q=80"
    private const val IMG_VADA_PAV = "https://images.unsplash.com/photo-1606491956689-2ea866880c84?auto=format&fit=crop&w=600&q=80"
    private const val IMG_MAGGI = "https://images.unsplash.com/photo-1612929633738-8fe44f7ec841?auto=format&fit=crop&w=600&q=80"
    private const val IMG_PAV_BHAJI = "https://images.unsplash.com/photo-1606491956689-2ea866880c84?auto=format&fit=crop&w=600&q=80"
    private const val IMG_CHINESE = "https://images.unsplash.com/photo-1585032226651-759b368d7246?auto=format&fit=crop&w=600&q=80"
    private const val IMG_FRIES = "https://images.unsplash.com/photo-1576107232684-1279f390859f?auto=format&fit=crop&w=600&q=80"
    private const val IMG_SANDWICH = "https://images.unsplash.com/photo-1528735602780-2552fd46c7af?auto=format&fit=crop&w=600&q=80"
    private const val IMG_MOMOS = "https://images.unsplash.com/photo-1534422298391-e4f8c172dddb?auto=format&fit=crop&w=600&q=80"
    private const val IMG_CURRY = "https://images.unsplash.com/photo-1585937421612-70a008356fbe?auto=format&fit=crop&w=600&q=80"
    private const val IMG_PANEER = "https://images.unsplash.com/photo-1631452180519-c014fe946bc7?auto=format&fit=crop&w=600&q=80"
    private const val IMG_BREADS = "https://images.unsplash.com/photo-1626074353765-517a681e40be?auto=format&fit=crop&w=600&q=80"
    private const val IMG_RICE = "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?auto=format&fit=crop&w=600&q=80"
    private const val IMG_THALI = "https://images.unsplash.com/photo-1546833999-b9f581a1996d?auto=format&fit=crop&w=600&q=80"

    private val drinkIngredients = listOf("Sugar", "Milk", "Ginger (Aale)", "Cardamom (Velchi)", "Lemon")
    private val breakfastIngredients = listOf("Onions (Kanda)", "Green Chillies (Mirchi)", "Fresh Coriander (Kothimbir)", "Mustard Seeds (Mohari)", "Curry Leaves (Kadi Patta)", "Roasted Peanuts (Shengdana)")
    private val southIndianIngredients = listOf("Onions (Kanda)", "Tomatoes", "Green Chillies (Mirchi)", "Coconut Chutney", "Sambar", "Butter / Cheese")
    private val snackIngredients = listOf("Onions (Kanda)", "Garlic Chutney", "Green Chillies (Mirchi)", "Butter / Cheese", "Fresh Coriander (Kothimbir)")
    private val chineseIngredients = listOf("Garlic (Lasun)", "Onions (Kanda)", "Spring Onions", "Capsicum / Bell Peppers", "Schezwan Sauce", "Green Chillies (Mirchi)")
    private val sidesIngredients = listOf("Peri Peri Masala", "Cheese", "Mayonnaise", "Onions (Kanda)", "Capsicum / Bell Peppers", "Tomatoes")
    private val mainCourseIngredients = listOf("Onions (Kanda)", "Garlic (Lasun)", "Ginger (Aale)", "Green Chillies (Mirchi)", "Fresh Coriander (Kothimbir)", "Cream / Butter")
    private val breadIngredients = listOf("Butter / Ghee", "Cheese", "Green Chillies (Mirchi)", "Fresh Coriander (Kothimbir)", "Onions (Kanda)")
    private val riceIngredients = listOf("Onions (Kanda)", "Garlic (Lasun)", "Green Chillies (Mirchi)", "Fresh Coriander (Kothimbir)", "Ghee / Butter", "Whole Spices")
    private val thaliIngredients = listOf("Onions (Kanda)", "Garlic (Lasun)", "Green Chillies (Mirchi)", "Fresh Coriander (Kothimbir)", "Pickle / Papad", "Ghee")

    private fun item(
        id: String,
        name: String,
        category: MenuCategory,
        price: Double,
        description: String,
        imageUrl: String,
        drawableResId: Int? = null,
        spiciness: Int = 1,
        badge: String? = null,
        dislikableIngredients: List<String>
    ) = MenuItem(
        id = id,
        name = name,
        category = category,
        description = description,
        price = price,
        isVeg = true,
        drawableResId = drawableResId,
        imageUrl = imageUrl,
        spiciness = spiciness,
        badge = badge,
        dislikableIngredients = dislikableIngredients
    )

    val items: List<MenuItem> = listOf(
        // ==================== DRINKS ====================
        item("vit_drk_01", "Tea", MenuCategory.DRINKS, 15.0, "Classic hot Indian canteen milk tea.", IMG_TEA, spiciness = 0, dislikableIngredients = drinkIngredients),
        item("vit_bev_02", "Cutting Tea", MenuCategory.DRINKS, 10.0, "Strong kadak half-glass campus cutting chai.", IMG_TEA, spiciness = 0, badge = "Campus Favorite", dislikableIngredients = drinkIngredients),
        item("vit_drk_03", "Special Tea", MenuCategory.DRINKS, 20.0, "Rich masala-infused special milk tea.", IMG_TEA, spiciness = 0, dislikableIngredients = drinkIngredients),
        item("vit_drk_04", "Black/Lemon Tea", MenuCategory.DRINKS, 20.0, "Refreshing brewed black tea with tangy lemon.", IMG_TEA, spiciness = 0, dislikableIngredients = drinkIngredients),
        item("vit_bev_01", "Hot Coffee", MenuCategory.DRINKS, 25.0, "Steaming frothy hot canteen coffee.", IMG_COFFEE, drawableResId = R.drawable.vit_cold_coffee_1794233579575, spiciness = 0, dislikableIngredients = drinkIngredients),

        // ==================== BREAKFAST ====================
        item("vit_brk_01", "Pohe", MenuCategory.BREAKFAST, 25.0, "Light Maharashtrian kanda pohe with peanuts and lemon.", IMG_POHA_BREAKFAST, spiciness = 1, badge = "Morning Nashta", dislikableIngredients = breakfastIngredients),
        item("vit_brk_02", "Pohe Sambar", MenuCategory.BREAKFAST, 30.0, "Warm pohe served with hot tangy sambar.", IMG_POHA_BREAKFAST, spiciness = 1, dislikableIngredients = breakfastIngredients),
        item("vit_brk_03", "Upma", MenuCategory.BREAKFAST, 30.0, "Soft roasted rava upma tempered with mustard and curry leaves.", IMG_POHA_BREAKFAST, spiciness = 1, dislikableIngredients = breakfastIngredients),
        item("vit_brk_04", "Idli Sambar", MenuCategory.BREAKFAST, 45.0, "Steamed fluffy idlis served with hot sambar and coconut chutney.", IMG_IDLI_VADA, spiciness = 1, dislikableIngredients = southIndianIngredients),
        item("vit_brk_05", "Meduvada Sambar", MenuCategory.BREAKFAST, 55.0, "Crispy lentil meduvada rings dipped in hot sambar.", IMG_IDLI_VADA, spiciness = 1, dislikableIngredients = southIndianIngredients),
        item("vit_brk_06", "Batata Vada Sambar", MenuCategory.BREAKFAST, 55.0, "Spiced potato batata vada served with steaming sambar.", IMG_IDLI_VADA, spiciness = 2, dislikableIngredients = breakfastIngredients),
        item("vit_brk_07", "Idli Vada Mix", MenuCategory.BREAKFAST, 55.0, "Combo plate of soft idli and crispy meduvada with sambar.", IMG_IDLI_VADA, spiciness = 1, dislikableIngredients = southIndianIngredients),
        item("vit_snack_01", "Misal Pav", MenuCategory.BREAKFAST, 55.0, "Spicy Puneri misal topped with farsan, onions, and pav.", IMG_MISAL, drawableResId = R.drawable.vit_misal_pav_1794233551945, spiciness = 3, badge = "VIT Favorite", dislikableIngredients = breakfastIngredients),
        item("vit_brk_09", "Puri Bhaji", MenuCategory.BREAKFAST, 55.0, "Golden puffed puris served with classic potato bhaji.", IMG_THALI, spiciness = 1, dislikableIngredients = breakfastIngredients),
        item("vit_brk_10", "Shabudana Khichdi", MenuCategory.BREAKFAST, 35.0, "Upvas special sago khichdi with roasted peanuts.", IMG_POHA_BREAKFAST, spiciness = 1, dislikableIngredients = breakfastIngredients),
        item("vit_brk_11", "Shabudana Vada", MenuCategory.BREAKFAST, 45.0, "Crispy golden sago-peanut vadas served with curd/chutney.", IMG_POHA_BREAKFAST, spiciness = 1, dislikableIngredients = breakfastIngredients),

        // ==================== SOUTH INDIAN ====================
        item("vit_si_01", "Sada Dosa", MenuCategory.SOUTH_INDIAN, 50.0, "Crisp golden plain dosa with sambar and coconut chutney.", IMG_DOSA, spiciness = 1, dislikableIngredients = southIndianIngredients),
        item("vit_si_02", "Masala Dosa", MenuCategory.SOUTH_INDIAN, 60.0, "Crispy dosa stuffed with spiced potato masala.", IMG_DOSA, spiciness = 1, badge = "Popular", dislikableIngredients = southIndianIngredients),
        item("vit_si_03", "Cheese Masala Dosa", MenuCategory.SOUTH_INDIAN, 75.0, "Masala dosa loaded with melted grated cheese.", IMG_DOSA, spiciness = 1, dislikableIngredients = southIndianIngredients),
        item("vit_si_04", "Mysore Masala Dosa", MenuCategory.SOUTH_INDIAN, 70.0, "Fiery red-chutney spread dosa with potato masala.", IMG_DOSA, spiciness = 2, dislikableIngredients = southIndianIngredients),
        item("vit_si_05", "Schezwan Masala Dosa", MenuCategory.SOUTH_INDIAN, 70.0, "Indo-fusion masala dosa with spicy Schezwan sauce.", IMG_DOSA, spiciness = 3, dislikableIngredients = southIndianIngredients),
        item("vit_si_06", "Cut Dosa", MenuCategory.SOUTH_INDIAN, 70.0, "Stuffed masala dosa sliced into bite-sized pieces.", IMG_DOSA, spiciness = 2, dislikableIngredients = southIndianIngredients),
        item("vit_si_07", "Loni sponge Dosa", MenuCategory.SOUTH_INDIAN, 65.0, "Soft fluffy sponge dosa topped with fresh white butter (loni).", IMG_DOSA, spiciness = 1, dislikableIngredients = southIndianIngredients),
        item("vit_si_08", "Plain Uttappa", MenuCategory.SOUTH_INDIAN, 55.0, "Thick soft fermented rice-lentil pancake.", IMG_DOSA, spiciness = 1, dislikableIngredients = southIndianIngredients),
        item("vit_si_09", "Onion Uttappa", MenuCategory.SOUTH_INDIAN, 65.0, "Soft uttappa topped with caramelized chopped onions.", IMG_DOSA, spiciness = 1, dislikableIngredients = southIndianIngredients),
        item("vit_si_10", "Cheese Onion Uttappa", MenuCategory.SOUTH_INDIAN, 80.0, "Onion uttappa topped generously with melted cheese.", IMG_DOSA, spiciness = 1, dislikableIngredients = southIndianIngredients),
        item("vit_si_11", "Tomato Onion Uttappa", MenuCategory.SOUTH_INDIAN, 75.0, "Uttappa topped with fresh tomatoes, onions, and coriander.", IMG_DOSA, spiciness = 1, dislikableIngredients = southIndianIngredients),
        item("vit_si_12", "Tomato Onion-Cheese Uttappa", MenuCategory.SOUTH_INDIAN, 85.0, "Tomato onion uttappa finished with melted cheese.", IMG_DOSA, spiciness = 1, dislikableIngredients = southIndianIngredients),
        item("vit_si_13", "Bombay Uttappa", MenuCategory.SOUTH_INDIAN, 85.0, "Loaded Mumbai-style veggie & masala uttappa.", IMG_DOSA, spiciness = 2, dislikableIngredients = southIndianIngredients),

        // ==================== SNACKS ====================
        item("vit_snack_02", "Vada Pav", MenuCategory.SNACKS, 20.0, "Hot batata vada tucked in soft pav with garlic chutney.", IMG_VADA_PAV, drawableResId = R.drawable.vit_vada_pav_1794233566141, spiciness = 2, badge = "Daily Classic", dislikableIngredients = snackIngredients),
        item("vit_snk_02", "Bread Pattice", MenuCategory.SNACKS, 25.0, "Crispy batter-fried potato-stuffed bread pattice.", IMG_VADA_PAV, spiciness = 2, dislikableIngredients = snackIngredients),
        item("vit_snk_03", "Samosa", MenuCategory.SNACKS, 20.0, "Golden flaky pastry stuffed with spiced potatoes and peas.", IMG_VADA_PAV, spiciness = 2, dislikableIngredients = snackIngredients),
        item("vit_snk_04", "Kanda Bhaji", MenuCategory.SNACKS, 40.0, "Crunchy deep-fried onion pakoras served hot.", IMG_VADA_PAV, spiciness = 2, dislikableIngredients = snackIngredients),
        item("vit_snk_05", "Plain Maggie", MenuCategory.SNACKS, 30.0, "Classic hot canteen-style Maggi noodles.", IMG_MAGGI, spiciness = 1, dislikableIngredients = snackIngredients),
        item("vit_snk_06", "Masala Maggie", MenuCategory.SNACKS, 40.0, "Extra-spiced masala Maggi cooked with onions and chillies.", IMG_MAGGI, spiciness = 2, dislikableIngredients = snackIngredients),
        item("vit_snk_07", "Cheese Masala Maggie", MenuCategory.SNACKS, 50.0, "Hot masala Maggi topped with rich melted cheese.", IMG_MAGGI, spiciness = 2, dislikableIngredients = snackIngredients),
        item("vit_snk_08", "Veg Maggie", MenuCategory.SNACKS, 50.0, "Maggi loaded with fresh crunchy garden vegetables.", IMG_MAGGI, spiciness = 1, dislikableIngredients = snackIngredients),
        item("vit_snk_09", "Amul Pav Bhaji", MenuCategory.SNACKS, 70.0, "Rich spiced vegetable bhaji cooked in Amul butter with 2 pav.", IMG_PAV_BHAJI, spiciness = 2, badge = "Bestseller", dislikableIngredients = snackIngredients),
        item("vit_snk_10", "Cheese Pav Bhaji", MenuCategory.SNACKS, 80.0, "Amul pav bhaji topped with grated melted cheese.", IMG_PAV_BHAJI, spiciness = 2, dislikableIngredients = snackIngredients),

        // ==================== CHINESE ====================
        item("vit_chi_01", "Veg Manchurian", MenuCategory.CHINESE, 70.0, "Crispy vegetable balls tossed in tangy soy-garlic Manchurian gravy.", IMG_CHINESE, spiciness = 2, dislikableIngredients = chineseIngredients),
        item("vit_chi_02", "Veg Crispy", MenuCategory.CHINESE, 70.0, "Crunchy fried mixed vegetables glazed in spicy Indo-Chinese sauce.", IMG_CHINESE, spiciness = 2, dislikableIngredients = chineseIngredients),
        item("vit_chi_03", "Veg Hakka Noodles", MenuCategory.CHINESE, 75.0, "Wok-tossed noodles with shredded cabbage, carrots, and capsicum.", IMG_CHINESE, spiciness = 1, dislikableIngredients = chineseIngredients),
        item("vit_chi_04", "Veg Schezwan Noodles", MenuCategory.CHINESE, 85.0, "Fiery Schezwan-tossed noodles with crisp veggies.", IMG_CHINESE, spiciness = 3, dislikableIngredients = chineseIngredients),
        item("vit_chi_05", "Veg Fried Rice", MenuCategory.CHINESE, 75.0, "Fragrant wok-tossed rice with mixed vegetables and soy.", IMG_CHINESE, spiciness = 1, dislikableIngredients = chineseIngredients),
        item("vit_chi_06", "Veg Schezwan Rice", MenuCategory.CHINESE, 85.0, "Spicy Schezwan fried rice with crunchy vegetables.", IMG_CHINESE, spiciness = 3, dislikableIngredients = chineseIngredients),
        item("vit_chi_07", "Soya Chilly", MenuCategory.CHINESE, 90.0, "Protein-rich soya chunks tossed in spicy chilli-garlic sauce.", IMG_CHINESE, spiciness = 3, dislikableIngredients = chineseIngredients),
        item("vit_chi_08", "Paneer Chilly", MenuCategory.CHINESE, 130.0, "Crispy paneer cubes tossed with capsicum, onions, and chilli sauce.", IMG_PANEER, drawableResId = R.drawable.paneer_tikka_1792251744295, spiciness = 2, badge = "Chef Special", dislikableIngredients = chineseIngredients),
        item("vit_chi_09", "Paneer Crispy", MenuCategory.CHINESE, 130.0, "Golden crispy paneer strips glazed in spicy Indo-Chinese sauce.", IMG_PANEER, drawableResId = R.drawable.paneer_tikka_1792251744295, spiciness = 2, dislikableIngredients = chineseIngredients),

        // ==================== SIDES ====================
        item("vit_sid_01", "French Fries", MenuCategory.SIDES, 70.0, "Crispy golden salted potato fries.", IMG_FRIES, drawableResId = R.drawable.cajun_potato_1792251731311, spiciness = 0, dislikableIngredients = sidesIngredients),
        item("vit_sid_02", "Peri Peri Fries", MenuCategory.SIDES, 85.0, "Crispy fries dusted with zesty peri peri seasoning.", IMG_FRIES, drawableResId = R.drawable.cajun_potato_1792251731311, spiciness = 2, dislikableIngredients = sidesIngredients),
        item("vit_sid_03", "Cheesy Peri Peri Fries", MenuCategory.SIDES, 90.0, "Peri peri fries drizzled with warm melted cheese sauce.", IMG_FRIES, drawableResId = R.drawable.cajun_potato_1792251731311, spiciness = 2, dislikableIngredients = sidesIngredients),
        item("vit_sid_04", "Veg Cheese Nuggets", MenuCategory.SIDES, 80.0, "Crunchy golden vegetable & melted cheese nuggets.", IMG_FRIES, spiciness = 1, dislikableIngredients = sidesIngredients),
        item("vit_sid_05", "Veg Sandwich", MenuCategory.SIDES, 55.0, "Fresh vegetable sandwich with mint chutney.", IMG_SANDWICH, spiciness = 1, dislikableIngredients = sidesIngredients),
        item("vit_sid_06", "Veg Cheese Sandwich", MenuCategory.SIDES, 70.0, "Fresh veggie sandwich layered with cheese slices.", IMG_SANDWICH, spiciness = 1, dislikableIngredients = sidesIngredients),
        item("vit_sid_07", "Veg Grilled Sandwich", MenuCategory.SIDES, 65.0, "Crisp butter-grilled vegetable sandwich.", IMG_SANDWICH, spiciness = 1, dislikableIngredients = sidesIngredients),
        item("vit_ff_01", "Veg Cheese Grilled Sandwich", MenuCategory.SIDES, 80.0, "Golden grilled sandwich stuffed with spiced veggies and melted cheese.", IMG_SANDWICH, spiciness = 1, badge = "Popular", dislikableIngredients = sidesIngredients),
        item("vit_sid_09", "Bombay Sandwich", MenuCategory.SIDES, 85.0, "Classic Mumbai-style multi-layered masala sandwich.", IMG_SANDWICH, spiciness = 2, dislikableIngredients = sidesIngredients),
        item("vit_sid_10", "Fried Momos", MenuCategory.SIDES, 75.0, "Crispy golden fried vegetable momos with spicy red chutney.", IMG_MOMOS, spiciness = 2, dislikableIngredients = chineseIngredients),
        item("vit_sid_11", "Paneer Momos", MenuCategory.SIDES, 90.0, "Soft dumplings stuffed with spiced paneer filling.", IMG_MOMOS, spiciness = 2, dislikableIngredients = chineseIngredients),
        item("vit_sid_12", "Kurkure Momos", MenuCategory.SIDES, 80.0, "Extra-crunchy coated fried momos served with spicy dip.", IMG_MOMOS, spiciness = 2, dislikableIngredients = chineseIngredients),

        // ==================== MAIN COURSE ====================
        item("vit_mc_01", "Aloo Matar", MenuCategory.MAIN_COURSE, 90.0, "Homestyle potato and green peas curry.", IMG_CURRY, spiciness = 1, dislikableIngredients = mainCourseIngredients),
        item("vit_mc_02", "Green Peas Masala", MenuCategory.MAIN_COURSE, 90.0, "Tender green peas simmered in rich onion-tomato gravy.", IMG_CURRY, spiciness = 2, dislikableIngredients = mainCourseIngredients),
        item("vit_mc_03", "Shev Bhaji", MenuCategory.MAIN_COURSE, 90.0, "Spicy Maharashtrian curry topped with crunchy thick shev.", IMG_CURRY, spiciness = 3, dislikableIngredients = mainCourseIngredients),
        item("vit_mc_04", "Akkha Masoor", MenuCategory.MAIN_COURSE, 90.0, "Whole red lentils slow-cooked in Kolhapuri spices.", IMG_CURRY, spiciness = 2, dislikableIngredients = mainCourseIngredients),
        item("vit_mc_05", "Matki Usal", MenuCategory.MAIN_COURSE, 90.0, "Sprouted moth bean usal cooked in traditional spices.", IMG_CURRY, spiciness = 2, dislikableIngredients = mainCourseIngredients),
        item("vit_mc_06", "Baingan Masala", MenuCategory.MAIN_COURSE, 90.0, "Stuffed/spiced brinjal cooked in peanut-onion masala.", IMG_CURRY, spiciness = 2, dislikableIngredients = mainCourseIngredients),
        item("vit_mc_07", "Matar Paneer", MenuCategory.MAIN_COURSE, 120.0, "Soft paneer cubes and green peas in spiced tomato gravy.", IMG_PANEER, drawableResId = R.drawable.paneer_tikka_1792251744295, spiciness = 2, dislikableIngredients = mainCourseIngredients),
        item("vit_mc_08", "Paneer Tikka Masala", MenuCategory.MAIN_COURSE, 130.0, "Char-grilled paneer cubes in creamy rich tikka masala gravy.", IMG_PANEER, drawableResId = R.drawable.paneer_tikka_1792251744295, spiciness = 2, badge = "Chef Special", dislikableIngredients = mainCourseIngredients),
        item("vit_mc_09", "Mix Veg", MenuCategory.MAIN_COURSE, 110.0, "Assorted seasonal vegetables cooked in rich masala.", IMG_CURRY, spiciness = 1, dislikableIngredients = mainCourseIngredients),
        item("vit_mc_10", "Kaju Masala", MenuCategory.MAIN_COURSE, 130.0, "Roasted cashews simmered in creamy spiced gravy.", IMG_CURRY, spiciness = 1, dislikableIngredients = mainCourseIngredients),
        item("vit_mc_11", "Dal Tadka", MenuCategory.MAIN_COURSE, 110.0, "Yellow lentils tempered with sizzling ghee, cumin, and garlic.", IMG_CURRY, spiciness = 2, dislikableIngredients = mainCourseIngredients),
        item("vit_mc_12", "Dal Fry", MenuCategory.MAIN_COURSE, 90.0, "Comforting yellow dal sautéed with onions and tomatoes.", IMG_CURRY, spiciness = 1, dislikableIngredients = mainCourseIngredients),

        // ==================== INDIAN BREADS ====================
        item("vit_brd_01", "Chapati", MenuCategory.INDIAN_BREADS, 10.0, "Soft whole-wheat tawa chapati.", IMG_BREADS, spiciness = 0, dislikableIngredients = breadIngredients),
        item("vit_brd_02", "Bhakri", MenuCategory.INDIAN_BREADS, 20.0, "Traditional hand-patted jowar/bajra bhakri.", IMG_BREADS, spiciness = 0, dislikableIngredients = breadIngredients),
        item("vit_brd_03", "Aloo Paratha", MenuCategory.INDIAN_BREADS, 50.0, "Stuffed spiced potato paratha served with curd/pickle.", IMG_BREADS, spiciness = 1, dislikableIngredients = breadIngredients),
        item("vit_brd_04", "Methi Paratha", MenuCategory.INDIAN_BREADS, 60.0, "Fresh fenugreek-infused whole-wheat paratha.", IMG_BREADS, spiciness = 1, dislikableIngredients = breadIngredients),
        item("vit_brd_05", "Mix Veg Paratha", MenuCategory.INDIAN_BREADS, 65.0, "Stuffed mixed vegetable paratha.", IMG_BREADS, spiciness = 1, dislikableIngredients = breadIngredients),
        item("vit_brd_06", "Cheese Mix Veg Paratha", MenuCategory.INDIAN_BREADS, 75.0, "Mix veg paratha stuffed with melted cheese.", IMG_BREADS, spiciness = 1, dislikableIngredients = breadIngredients),
        item("vit_brd_07", "Paneer Paratha", MenuCategory.INDIAN_BREADS, 80.0, "Grated spiced paneer stuffed paratha.", IMG_BREADS, spiciness = 1, dislikableIngredients = breadIngredients),
        item("vit_brd_08", "Paneer Cheese Paratha", MenuCategory.INDIAN_BREADS, 90.0, "Rich paneer and cheese stuffed paratha.", IMG_BREADS, spiciness = 1, dislikableIngredients = breadIngredients),
        item("vit_brd_09", "Bhature", MenuCategory.INDIAN_BREADS, 15.0, "Fluffy deep-fried golden bhatura.", IMG_BREADS, spiciness = 0, dislikableIngredients = breadIngredients),
        item("vit_brd_10", "Laccha Paratha", MenuCategory.INDIAN_BREADS, 15.0, "Flaky multi-layered crispy laccha paratha.", IMG_BREADS, spiciness = 0, dislikableIngredients = breadIngredients),
        item("vit_brd_11", "Extra Pav (Single)", MenuCategory.INDIAN_BREADS, 5.0, "Single soft bakery pav.", IMG_BREADS, spiciness = 0, dislikableIngredients = breadIngredients),
        item("vit_brd_12", "Pav Jodi (Butter)", MenuCategory.INDIAN_BREADS, 20.0, "Pair of toasted buttered pav.", IMG_BREADS, spiciness = 0, dislikableIngredients = breadIngredients),

        // ==================== RICE ====================
        item("vit_rice_01", "Steam Rice", MenuCategory.RICE, 60.0, "Fluffy steamed plain basmati rice.", IMG_RICE, spiciness = 0, dislikableIngredients = riceIngredients),
        item("vit_rice_02", "Jeera Rice", MenuCategory.RICE, 70.0, "Fragrant cumin-tempered basmati rice.", IMG_RICE, spiciness = 0, dislikableIngredients = riceIngredients),
        item("vit_rice_03", "Dal Rice", MenuCategory.RICE, 90.0, "Classic comforting dal and steamed rice combo.", IMG_RICE, spiciness = 1, dislikableIngredients = riceIngredients),
        item("vit_rice_04", "Dal Jeera Rice", MenuCategory.RICE, 100.0, "Spiced dal served with aromatic jeera rice.", IMG_RICE, spiciness = 1, dislikableIngredients = riceIngredients),
        item("vit_rice_05", "Dal Khichdi", MenuCategory.RICE, 90.0, "Wholesome lentil-rice khichdi tempered with ghee.", IMG_RICE, spiciness = 1, dislikableIngredients = riceIngredients),
        item("vit_rice_06", "Veg Pulao", MenuCategory.RICE, 80.0, "Aromatic basmati rice cooked with mixed veggies and whole spices.", IMG_RICE, spiciness = 1, dislikableIngredients = riceIngredients),
        item("vit_rice_07", "Veg Biryani", MenuCategory.RICE, 90.0, "Layered spiced vegetable dum biryani.", IMG_RICE, drawableResId = R.drawable.bbq_biryani_1792251776046, spiciness = 2, badge = "Bestseller", dislikableIngredients = riceIngredients),
        item("vit_rice_08", "Chole Rice", MenuCategory.RICE, 80.0, "Tangy Punjabi chole served with steamed rice.", IMG_RICE, spiciness = 2, dislikableIngredients = riceIngredients),
        item("vit_rice_09", "Tawa Pulao", MenuCategory.RICE, 90.0, "Mumbai-style spicy pav-bhaji masala tawa pulao.", IMG_RICE, spiciness = 2, dislikableIngredients = riceIngredients),
        item("vit_rice_10", "Cheese Tawa Pulao", MenuCategory.RICE, 100.0, "Tawa pulao topped with grated melted cheese.", IMG_RICE, spiciness = 2, dislikableIngredients = riceIngredients),
        item("vit_rice_11", "Paneer Tawa Pulao", MenuCategory.RICE, 110.0, "Tawa pulao tossed with golden paneer cubes.", IMG_RICE, spiciness = 2, dislikableIngredients = riceIngredients),

        // ==================== THALI ====================
        item("vit_thl_01", "Chapati Bhaji", MenuCategory.THALI, 60.0, "3 fresh chapatis served with vegetable bhaji of the day.", IMG_THALI, drawableResId = R.drawable.vit_student_thali_1794233595020, spiciness = 1, dislikableIngredients = thaliIngredients),
        item("vit_meal_01", "Veg Thali", MenuCategory.THALI, 75.0, "Complete student thali with chapatis, bhaji, dal, rice, and salad.", IMG_THALI, drawableResId = R.drawable.vit_student_thali_1794233595020, spiciness = 1, badge = "Student Favorite", dislikableIngredients = thaliIngredients),
        item("vit_thl_03", "Special Thali", MenuCategory.THALI, 120.0, "Grand canteen thali with paneer gravy, dry veg, dal, jeera rice, chapatis & sweet.", IMG_THALI, drawableResId = R.drawable.vit_student_thali_1794233595020, spiciness = 1, badge = "Full Meal", dislikableIngredients = thaliIngredients),
        item("vit_thl_04", "Pithla Bhakri", MenuCategory.THALI, 70.0, "Authentic Maharashtrian besan pithla with bhakri and thecha.", IMG_THALI, spiciness = 2, dislikableIngredients = thaliIngredients),
        item("vit_thl_05", "Chole Bhature", MenuCategory.THALI, 70.0, "2 fluffy bhature served with spicy Punjabi chole.", IMG_THALI, spiciness = 2, dislikableIngredients = thaliIngredients),
        item("vit_thl_06", "Chole Lachha Paratha", MenuCategory.THALI, 75.0, "Crispy laccha parathas served with spiced chole.", IMG_THALI, spiciness = 2, dislikableIngredients = thaliIngredients),
        item("vit_thl_07", "Paneer Bhurji Chapati", MenuCategory.THALI, 90.0, "Scrambled spiced paneer bhurji served with hot chapatis.", IMG_THALI, spiciness = 2, dislikableIngredients = thaliIngredients)
    )
}
