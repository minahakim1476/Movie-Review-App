package com.droidmaster.moviereviewapp.features.moviedetails.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.droidmaster.moviereviewapp.ui.theme.TextPrimary

@Composable
fun SectionLabel(title: String, modifier: Modifier = Modifier) {
    Text(
        text = title,
        fontSize = 13.sp,
        fontWeight = FontWeight.Black,
        color = TextPrimary,
        letterSpacing = 2.sp,
        modifier = modifier
    )
}