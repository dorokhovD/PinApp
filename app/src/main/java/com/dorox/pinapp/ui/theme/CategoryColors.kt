package com.dorox.pinapp.ui.theme

import androidx.compose.ui.graphics.Color

data class CategoryColorPair(val icon: Color, val background: Color)
val categoryIconColor = listOf(
    Color.Red,
    Color.Green.copy(0.7f),
    Color.Blue,
    Color.Cyan,
    Color.Magenta
)
val categoryIconBackgroundColor = listOf(
    Color.Red.copy(0.3f),
    Color.Green.copy(0.3f),
    Color.Blue.copy(0.3f),
    Color.Cyan.copy(0.3f),
    Color.Magenta.copy(0.3f)
)
val CategoryColorPairs = listOf(
    CategoryColorPair(PrimaryOrange, PrimaryOrange.copy(alpha = 0.20f)),
    CategoryColorPair(DeepBrown, DeepBrown.copy(alpha = 0.15f)),
    CategoryColorPair(WarmYellow, WarmYellow.copy(alpha = 0.25f)),
    CategoryColorPair(Terracotta, Terracotta.copy(alpha = 0.20f)),
    CategoryColorPair(Copper, Copper.copy(alpha = 0.20f)),
    CategoryColorPair(SandGold, SandGold.copy(alpha = 0.25f)),
    CategoryColorPair(Rust,Rust.copy(alpha = 0.15f)),
    CategoryColorPair(Amber,Amber.copy(alpha = 0.25f)),
)