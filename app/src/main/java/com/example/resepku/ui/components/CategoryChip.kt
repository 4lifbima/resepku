package com.example.resepku.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BreakfastDining
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.Cookie
import androidx.compose.material.icons.filled.DinnerDining
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.LocalBar
import androidx.compose.material.icons.filled.LunchDining
import androidx.compose.material.icons.filled.RamenDining
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.SetMeal
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.resepku.data.model.Category

@Composable
fun CategoryChip(
    category: Category,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (isSelected) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.surface
    }
    
    val contentColor = if (isSelected) {
        Color.White
    } else {
        MaterialTheme.colorScheme.onSurface
    }
    
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .background(backgroundColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = getCategoryMaterialIcon(category),
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = contentColor
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = getCategoryDisplayName(category),
            style = MaterialTheme.typography.labelLarge,
            color = contentColor,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}

fun getCategoryDisplayName(category: Category): String {
    return when (category) {
        Category.BREAKFAST -> "Sarapan"
        Category.LUNCH -> "Makan Siang"
        Category.DINNER -> "Makan Malam"
        Category.DESSERT -> "Dessert"
        Category.SNACK -> "Camilan"
        Category.DRINK -> "Minuman"
        Category.APPETIZER -> "Appetizer"
        Category.VEGETARIAN -> "Vegetarian"
        Category.SEAFOOD -> "Seafood"
        Category.TRADITIONAL -> "Tradisional"
    }
}

fun getCategoryMaterialIcon(category: Category): ImageVector {
    return when (category) {
        Category.BREAKFAST -> Icons.Default.BreakfastDining
        Category.LUNCH -> Icons.Default.LunchDining
        Category.DINNER -> Icons.Default.DinnerDining
        Category.DESSERT -> Icons.Default.Cake
        Category.SNACK -> Icons.Default.Cookie
        Category.DRINK -> Icons.Default.LocalBar
        Category.APPETIZER -> Icons.Default.RamenDining
        Category.VEGETARIAN -> Icons.Default.Eco
        Category.SEAFOOD -> Icons.Default.SetMeal
        Category.TRADITIONAL -> Icons.Default.Restaurant
    }
}
