package com.droidmaster.moviereviewapp.Screens


import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.*
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*

// ─── Colors ───────────────────────────────────────────────────────────────────
private val BgDark        = Color(0xFF0A0A0F)
private val BgField       = Color(0xFF141418)
private val AccentRed     = Color(0xFFE53935)
private val CameraIconBg  = Color(0xFFE53935)
private val TextPrimary   = Color(0xFFFFFFFF)
private val TextSecondary = Color(0xFF9E9E9E)
private val LabelColor    = Color(0xFF7A7A8A)

// ─── Screen ───────────────────────────────────────────────────────────────────
@Composable
fun EditProfileScreen(
    initialFullName: String = "Alex Morgan",
    initialUsername: String = "alexmorgan",
    initialBio: String     = "Movie enthusiast & popcorn addict 🍿",
    initialEmail: String   = "alex.morgan@email.com",
    onBack: () -> Unit = {},
    onSaveChanges: (fullName: String, username: String, bio: String) -> Unit = { _, _, _ -> },
    onChangeAvatar: () -> Unit = {}
) {
    var fullName by remember { mutableStateOf(initialFullName) }
    var username by remember { mutableStateOf(initialUsername) }
    var bio      by remember { mutableStateOf(initialBio) }
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDark)
            .statusBarsPadding()
    ) {
        // ── Top Bar ───────────────────────────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = TextPrimary)
            }
            Text(
                text = "EDIT PROFILE",
                color = TextPrimary,
                fontSize = 19.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 2.sp,
                modifier = Modifier.padding(start = 4.dp)
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // ── Avatar ────────────────────────────────────────────────────
            Box(
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                // Red ring + avatar
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.sweepGradient(listOf(AccentRed, Color(0xFF880000), AccentRed))
                        )
                        .padding(3.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                            .background(Color(0xFF1A1A20)),
                        contentAlignment = Alignment.Center
                    ) {
                        // Replace with AsyncImage for real photo
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Avatar",
                            tint = TextSecondary,
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }

                // Camera badge
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(CameraIconBg)
                        .align(Alignment.BottomEnd)
                        .clickable { onChangeAvatar() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = "Change photo",
                        tint = TextPrimary,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // ── Full Name ─────────────────────────────────────────────────
            ProfileField(
                label       = "FULL NAME",
                value       = fullName,
                onValueChange = { fullName = it },
                placeholder = "Enter your full name",
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            // ── Username ──────────────────────────────────────────────────
            ProfileField(
                label       = "USERNAME",
                value       = username,
                onValueChange = { username = it },
                placeholder = "Enter your username",
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            // ── Bio ───────────────────────────────────────────────────────
            ProfileField(
                label       = "BIO",
                value       = bio,
                onValueChange = { bio = it },
                placeholder = "Tell us about yourself",
                singleLine  = false,
                minLines    = 3,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            // ── Email (read-only) ─────────────────────────────────────────
            Column {
                Text(
                    text = "EMAIL",
                    color = LabelColor,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.sp,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(BgField.copy(alpha = 0.6f))
                        .padding(horizontal = 16.dp, vertical = 16.dp)
                ) {
                    Text(
                        text = initialEmail,
                        color = TextSecondary,
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }

        // ── Save Changes Button ───────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(BgDark)
                .padding(horizontal = 20.dp, vertical = 16.dp)
                .navigationBarsPadding()
        ) {
            Button(
                onClick = { onSaveChanges(fullName, username, bio) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AccentRed),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = "Save Changes",
                    color = TextPrimary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// ─── Reusable Profile Field ───────────────────────────────────────────────────
@Composable
private fun ProfileField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    singleLine: Boolean = true,
    minLines: Int = 1,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default
) {
    Column {
        Text(
            text = label,
            color = LabelColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(placeholder, color = TextSecondary.copy(alpha = 0.6f), fontSize = 14.sp)
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            singleLine = singleLine,
            minLines  = minLines,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor   = BgField,
                unfocusedContainerColor = BgField,
                focusedBorderColor      = AccentRed,
                unfocusedBorderColor    = Color.Transparent,
                cursorColor             = AccentRed,
                focusedTextColor        = TextPrimary,
                unfocusedTextColor      = TextPrimary
            ),
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            textStyle = LocalTextStyle.current.copy(fontSize = 14.sp)
        )
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────
@Preview(showBackground = true, backgroundColor = 0xFF0A0A0F, showSystemUi = true)
@Composable
fun EditProfileScreenPreview() {
    MaterialTheme {
        EditProfileScreen()
    }
}