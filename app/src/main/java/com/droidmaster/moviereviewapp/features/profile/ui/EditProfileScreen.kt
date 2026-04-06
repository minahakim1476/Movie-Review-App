package com.droidmaster.moviereviewapp.features.profile.ui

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
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.droidmaster.moviereviewapp.features.profile.ProfileUpdateState
import com.droidmaster.moviereviewapp.features.profile.ProfileViewModel
import kotlinx.coroutines.launch

private val BgDark        = Color(0xFF0A0A0F)
private val BgField       = Color(0xFF141418)
private val AccentRed     = Color(0xFFE53935)
private val CameraIconBg  = Color(0xFFE53935)
private val TextPrimary   = Color(0xFFFFFFFF)
private val TextSecondary = Color(0xFF9E9E9E)
private val LabelColor    = Color(0xFF7A7A8A)
private val SuccessGreen  = Color(0xFF4CAF50)

@Composable
fun EditProfileScreen(
    viewModel: ProfileViewModel,
    navController: NavController
) {
    val userProfile by viewModel.userProfile.collectAsState()
    val updateState by viewModel.updateState.collectAsState()

    var fullName by remember(userProfile.name) { mutableStateOf(userProfile.name) }

    val focusManager = LocalFocusManager.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val isLoading = updateState is ProfileUpdateState.Loading

    // React to update state changes
    LaunchedEffect(updateState) {
        when (val state = updateState) {
            is ProfileUpdateState.Success -> {
                scope.launch {
                    snackbarHostState.showSnackbar(
                        message = "Profile updated successfully!",
                        duration = SnackbarDuration.Short
                    )
                }
                viewModel.resetUpdateState()
            }
            is ProfileUpdateState.Error -> {
                scope.launch {
                    snackbarHostState.showSnackbar(
                        message = state.message,
                        duration = SnackbarDuration.Short
                    )
                }
                viewModel.resetUpdateState()
            }
            else -> {}
        }
    }

    Scaffold(
        containerColor = BgDark,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                val isError = updateState is ProfileUpdateState.Error ||
                        data.visuals.message.contains("failed", ignoreCase = true) ||
                        data.visuals.message.contains("error", ignoreCase = true) ||
                        data.visuals.message.contains("empty", ignoreCase = true)

                Snackbar(
                    snackbarData = data,
                    containerColor = if (isError) Color(0xFF1A0A0A) else Color(0xFF0A1A0A),
                    contentColor = if (isError) AccentRed else SuccessGreen,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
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
                IconButton(onClick = { navController.popBackStack() }) {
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
                Box(modifier = Modifier.align(Alignment.CenterHorizontally)) {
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
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Avatar",
                                tint = TextSecondary,
                                modifier = Modifier.size(48.dp)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(CameraIconBg)
                            .align(Alignment.BottomEnd)
                            .clickable { },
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
                    label = "FULL NAME",
                    value = fullName,
                    onValueChange = { fullName = it },
                    placeholder = "Enter your full name",
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = { focusManager.clearFocus() }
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
                            .background(BgField.copy(alpha = 0.5f))
                            .padding(horizontal = 16.dp, vertical = 16.dp)
                    ) {
                        Text(
                            text = userProfile.email.ifEmpty { "No email" },
                            color = TextSecondary,
                            fontSize = 14.sp
                        )
                    }
                    Text(
                        text = "Email cannot be changed here",
                        color = LabelColor,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(top = 4.dp, start = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))
            }

            // ── Save Button ───────────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BgDark)
                    .padding(horizontal = 20.dp, vertical = 16.dp)
                    .navigationBarsPadding()
            ) {
                Button(
                    onClick = {
                        focusManager.clearFocus()
                        viewModel.updateProfile(fullName)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AccentRed,
                        disabledContainerColor = Color(0xFF2A2A2A)
                    ),
                    enabled = !isLoading && fullName.isNotBlank() && fullName.trim() != userProfile.name,
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            color = TextPrimary,
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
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
    }
}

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
            minLines = minLines,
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