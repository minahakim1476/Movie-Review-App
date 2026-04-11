package com.droidmaster.moviereviewapp.ui.components

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.droidmaster.moviereviewapp.ui.theme.AccentRed
import com.droidmaster.moviereviewapp.ui.theme.CardDark
import com.droidmaster.moviereviewapp.ui.theme.TextPrimary
import com.droidmaster.moviereviewapp.ui.theme.TextSecondary

/**
 * Drop this composable inside any bottom-nav screen.
 * It intercepts the device back button and shows a confirmation
 * dialog before finishing the Activity.
 */
@Composable
fun ExitAppHandler() {
    val context = LocalContext.current
    var showDialog by remember { mutableStateOf(false) }

    // Intercept the system back press
    BackHandler { showDialog = true }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = {
                Text(
                    text = "Exit App",
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = "Are you sure you want to exit the app?",
                    color = TextSecondary
                )
            },
            confirmButton = {
                TextButton(
                    onClick = { (context as? Activity)?.finish() }
                ) {
                    Text(
                        text = "Yes",
                        color = AccentRed,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDialog = false }
                ) {
                    Text(
                        text = "No",
                        color = TextPrimary
                    )
                }
            },
            containerColor = CardDark,
            shape = RoundedCornerShape(16.dp)
        )
    }
}