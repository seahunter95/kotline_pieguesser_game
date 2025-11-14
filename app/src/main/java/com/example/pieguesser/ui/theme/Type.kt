package com.example.pieguesser.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp


val BakeryTypography = Typography(
    headlineLarge = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 50.sp,
        color = BakeryDarkText
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Serif,
        fontSize = 25.sp,
        color = BakeryDarkText
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.Serif,
        fontSize = 30.sp,
        color = BakeryCream
    ),

)