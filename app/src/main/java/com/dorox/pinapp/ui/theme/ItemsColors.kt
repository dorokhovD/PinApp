package com.dorox.pinapp.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

data class CategoryColorPair(
    val icon: Color,
    val background: Color
)

val CategoryColorPairs = listOf(
    CategoryColorPair(PrimaryOrange, PrimaryOrange.copy(alpha = 0.20f)),
    CategoryColorPair(DeepBrown, DeepBrown.copy(alpha = 0.20f)),
    CategoryColorPair(WarmYellow, WarmYellow.copy(alpha = 0.20f)),
    CategoryColorPair(Terracotta, Terracotta.copy(alpha = 0.20f)),
    CategoryColorPair(Copper, Copper.copy(alpha = 0.20f)),
    CategoryColorPair(SandGold, SandGold.copy(alpha = 0.20f)),
    CategoryColorPair(Rust,Rust.copy(alpha = 0.20f)),
    CategoryColorPair(Amber,Amber.copy(alpha = 0.20f)),
)

data class SelectButtonColors(
    val text: Color,
    val background: Color
)

@Composable
fun selectButtonColors(isSelected: Boolean): SelectButtonColors {
    return if (isSelected) {
        SelectButtonColors(text = White100, background = Orange300)
    } else {
        SelectButtonColors(text = Gray500, background = White100)
    }
}

//@Composable
//fun selectSheetColors(isSelected: Boolean): SelectButtonColors {
//    return if (isSelected) {
//        SelectButtonColors(text = White100, background = Orange300)
//    } else
//        SelectButtonColors(text = Gray550, background = White100)
//}