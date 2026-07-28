package com.example.reciperadar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 1. Expanded Data Model
data class Recipe(
    val name: String,
    val category: String,
    val time: String,
    val kcal: String,
    val ingredients: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                // Background color for the whole screen
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF1F8E9)) {
                    RecipeRadarApp()
                }
            }
        }
    }
}

@Composable
fun RecipeRadarApp() {
    var selectedCategory by remember { mutableStateOf("All") }
    var selectedRecipe by remember { mutableStateOf<Recipe?>(null) }

    val categories = listOf("All", "Breakfast", "Lunch", "Dinner", "Desserts")

    // 2. Large Data Set (10 recipes per category)
    val allRecipes = remember {
        listOf(
            // BREAKFAST
            Recipe("Classic Pancakes", "Breakfast", "15m", "350 kcal", "Flour, Eggs, Milk, Syrup"),
            Recipe("Avocado Toast", "Breakfast", "10m", "250 kcal", "Sourdough, Avocado, Egg, Chili"),
            Recipe("Oatmeal Bowl", "Breakfast", "5m", "300 kcal", "Oats, Blueberries, Honey"),
            Recipe("Greek Yogurt Parfait", "Breakfast", "5m", "200 kcal", "Yogurt, Granola, Berries"),
            Recipe("French Toast", "Breakfast", "20m", "400 kcal", "Bread, Cinnamon, Eggs, Butter"),
            Recipe("Breakfast Burrito", "Breakfast", "15m", "500 kcal", "Tortilla, Eggs, Beans, Cheese"),
            Recipe("Fruit Smoothie", "Breakfast", "5m", "150 kcal", "Banana, Spinach, Almond Milk"),
            Recipe("Waffle Delight", "Breakfast", "20m", "450 kcal", "Waffle Mix, Berries, Cream"),
            Recipe("Eggs Benedict", "Breakfast", "25m", "550 kcal", "English Muffin, Ham, Hollandaise"),
            Recipe("Shakshuka", "Breakfast", "30m", "320 kcal", "Eggs, Tomato Sauce, Peppers"),

            // LUNCH
            Recipe("Tomato Pasta", "Lunch", "20m", "400 kcal", "Pasta, Tomatoes, Basil"),
            Recipe("Caesar Salad", "Lunch", "15m", "300 kcal", "Lettuce, Croutons, Dressing"),
            Recipe("Chicken Wrap", "Lunch", "10m", "450 kcal", "Chicken, Tortilla, Lettuce, Mayo"),
            Recipe("Margarita Pizza", "Lunch", "25m", "700 kcal", "Dough, Mozzarella, Basil"),
            Recipe("Lentil Soup", "Lunch", "40m", "250 kcal", "Lentils, Carrots, Onions, Spices"),
            Recipe("Quinoa Bowl", "Lunch", "20m", "350 kcal", "Quinoa, Chickpeas, Cucumber"),
            Recipe("Club Sandwich", "Lunch", "15m", "500 kcal", "Bread, Turkey, Bacon, Lettuce"),
            Recipe("Sushi Rolls", "Lunch", "50m", "300 kcal", "Rice, Seaweed, Salmon, Avocado"),
            Recipe("Beef Burger", "Lunch", "20m", "800 kcal", "Bun, Beef Patty, Cheese, Onion"),
            Recipe("Pad Thai", "Lunch", "30m", "550 kcal", "Noodles, Peanuts, Sprouts, Shrimp"),

            // DINNER
            Recipe("Grilled Chicken", "Dinner", "30m", "450 kcal", "Chicken, Lemon, Herbs"),
            Recipe("Salmon Steak", "Dinner", "25m", "500 kcal", "Salmon, Asparagus, Olive Oil"),
            Recipe("Beef Stir-fry", "Dinner", "20m", "600 kcal", "Beef, Broccoli, Soy Sauce"),
            Recipe("Vegetable Curry", "Dinner", "40m", "350 kcal", "Potato, Coconut Milk, Curry Paste"),
            Recipe("Spaghetti Bolognese", "Dinner", "45m", "700 kcal", "Pasta, Ground Beef, Celery"),
            Recipe("Lamb Chops", "Dinner", "35m", "650 kcal", "Lamb, Garlic, Rosemary"),
            Recipe("Risotto", "Dinner", "40m", "450 kcal", "Rice, Mushroom, Broth, Butter"),
            Recipe("Tacos Al Pastor", "Dinner", "30m", "400 kcal", "Pork, Pineapple, Tortilla"),
            Recipe("Roasted Turkey", "Dinner", "2h", "800 kcal", "Turkey, Cranberry, Stuffing"),
            Recipe("Lasagna", "Dinner", "1h", "750 kcal", "Pasta Sheets, Ragu, Bechamel"),

            // DESSERTS
            Recipe("Chocolate Cake", "Desserts", "45m", "500 kcal", "Cocoa, Flour, Dark Chocolate"),
            Recipe("Apple Pie", "Desserts", "1h", "400 kcal", "Apples, Cinnamon, Crust"),
            Recipe("Cheesecake", "Desserts", "3h", "600 kcal", "Cream Cheese, Biscuit Base"),
            Recipe("Ice Cream Sundae", "Desserts", "5m", "350 kcal", "Vanilla Ice Cream, Sprinkles"),
            Recipe("Brownies", "Desserts", "30m", "300 kcal", "Chocolate, Walnuts, Butter"),
            Recipe("Macarons", "Desserts", "2h", "150 kcal", "Almond Flour, Sugar, Ganache"),
            Recipe("Fruit Tart", "Desserts", "45m", "250 kcal", "Pastry, Custard, Fresh Fruit"),
            Recipe("Tiramisu", "Desserts", "4h", "500 kcal", "Ladyfingers, Espresso, Mascarpone"),
            Recipe("Panna Cotta", "Desserts", "2h", "300 kcal", "Cream, Vanilla, Berry Sauce"),
            Recipe("Churros", "Desserts", "20m", "450 kcal", "Dough, Cinnamon Sugar, Chocolate")
        )
    }

    val filteredRecipes = if (selectedCategory == "All") allRecipes
    else allRecipes.filter { it.category == selectedCategory }

    Column(modifier = Modifier.padding(16.dp)) {
        // App Header
        Text("RecipeRadar", fontSize = 34.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF00796B))
        Text("Discover 40+ healthy meals", color = Color.DarkGray, modifier = Modifier.padding(bottom = 16.dp))

        // Horizontal Category Selection
        LazyRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(categories) { cat ->
                val isSelected = selectedCategory == cat
                Button(
                    onClick = { selectedCategory = cat },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSelected) Color(0xFF00796B) else Color.White,
                        contentColor = if (isSelected) Color.White else Color(0xFF00796B)
                    ),
                    shape = RoundedCornerShape(20.dp),
                    elevation = ButtonDefaults.buttonElevation(2.dp)
                ) {
                    Text(cat)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Vertical Recipe List
        Text("$selectedCategory Recipes (${filteredRecipes.size})", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(filteredRecipes) { recipe ->
                RecipeItemCard(recipe) { selectedRecipe = recipe }
            }
        }
    }

    // Detail Dialog
    if (selectedRecipe != null) {
        AlertDialog(
            onDismissRequest = { selectedRecipe = null },
            title = { Text(selectedRecipe!!.name, fontWeight = FontWeight.Bold, color = Color(0xFF00796B)) },
            text = {
                Column {
                    Text("Category: ${selectedRecipe!!.category}", fontWeight = FontWeight.SemiBold)
                    Text("Time: ${selectedRecipe!!.time} | Energy: ${selectedRecipe!!.kcal}")
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    Text("What you need:", fontWeight = FontWeight.Bold)
                    Text(selectedRecipe!!.ingredients)
                }
            },
            confirmButton = {
                TextButton(onClick = { selectedRecipe = null }) { Text("Got it!") }
            }
        )
    }
}

@Composable
fun RecipeItemCard(recipe: Recipe, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(recipe.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(recipe.category, color = Color.Gray, fontSize = 14.sp)
            }
            // Small badge for time
            Box(
                modifier = Modifier
                    .background(Color(0xFFE0F2F1), RoundedCornerShape(8.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(recipe.time, color = Color(0xFF00796B), fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }
    }
}
