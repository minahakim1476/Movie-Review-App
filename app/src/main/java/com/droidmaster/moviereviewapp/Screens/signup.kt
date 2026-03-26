package com.droidmaster.moviereviewapp.Screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ─── Color Palette ───────────────────────────────────────────────────────────
private val BackgroundColor   = Color(0xFF0D0D0D)
private val SurfaceColor      = Color(0xFF1A1A1A)
private val PrimaryRed        = Color(0xFFE53935)
private val TextPrimary       = Color(0xFFFFFFFF)
private val TextSecondary     = Color(0xFF9E9E9E)
private val DividerColor      = Color(0xFF2C2C2C)
private val SocialButtonColor = Color(0xFF1E1E1E)
private val IconBgColor       = Color(0xFFE53935)
private val ErrorColor        = Color(0xFFFF5252)

// Hoisted stable shape/border objects — allocated once, never recreated
private val FieldShape         = RoundedCornerShape(12.dp)
private val ButtonShape        = RoundedCornerShape(12.dp)
private val SocialButtonBorder = BorderStroke(1.dp, DividerColor)

// Hoisted stable KeyboardOptions — immutable, safe to share
private val NameKeyboardOptions = KeyboardOptions(
    keyboardType = KeyboardType.Text,
    imeAction    = ImeAction.Next
)
private val EmailKeyboardOptions = KeyboardOptions(
    keyboardType = KeyboardType.Email,
    imeAction    = ImeAction.Next
)
private val PasswordKeyboardOptions = KeyboardOptions(
    keyboardType = KeyboardType.Password,
    imeAction    = ImeAction.Next
)
private val ConfirmPasswordKeyboardOptions = KeyboardOptions(
    keyboardType = KeyboardType.Password,
    imeAction    = ImeAction.Done
)

// Hoisted stable PasswordVisualTransformation — allocated once, reused
private val StablePasswordTransformation = PasswordVisualTransformation()

// ─── Screen ──────────────────────────────────────────────────────────────────
@Composable
fun SignUpScreen(
    onSignUp: (name: String, email: String, password: String) -> Unit = { _, _, _ -> },
    onGoogleSignIn: () -> Unit  = {},
    onAppleSignIn: () -> Unit   = {},
    onXSignIn: () -> Unit       = {},
    onSignIn: () -> Unit        = {}
) {
    var name            by remember { mutableStateOf("") }
    var email           by remember { mutableStateOf("") }
    var password        by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible        by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    val focusManager = LocalFocusManager.current

    // derivedStateOf — only recomputes when relevant fields change
    val canSubmit by remember {
        derivedStateOf {
            name.isNotBlank() &&
                    email.isNotBlank() &&
                    password.isNotBlank() &&
                    confirmPassword == password
        }
    }

    val passwordMismatch by remember {
        derivedStateOf { confirmPassword.isNotEmpty() && confirmPassword != password }
    }

    // Stable lambda references — prevent recomposition of click consumers
    val stableOnSignUp       = remember { onSignUp }
    val stableOnGoogleSignIn = remember { onGoogleSignIn }
    val stableOnAppleSignIn  = remember { onAppleSignIn }
    val stableOnXSignIn      = remember { onXSignIn }
    val stableOnSignIn       = remember { onSignIn }

    // Stable interaction source for background dismiss tap
    val bgInteractionSource = remember { MutableInteractionSource() }

    // Shared TextField colors — all args are top-level constants,
    // computed once and reused across all four fields
    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor   = SurfaceColor,
        unfocusedContainerColor = SurfaceColor,
        focusedBorderColor      = PrimaryRed,
        unfocusedBorderColor    = Color.Transparent,
        errorBorderColor        = ErrorColor,
        cursorColor             = PrimaryRed,
        focusedTextColor        = TextPrimary,
        unfocusedTextColor      = TextPrimary
    )

    // Memoized per toggle — avoids allocation on every recomposition
    val passwordTransformation = remember(passwordVisible) {
        if (passwordVisible) VisualTransformation.None else StablePasswordTransformation
    }
    val confirmPasswordTransformation = remember(confirmPasswordVisible) {
        if (confirmPasswordVisible) VisualTransformation.None else StablePasswordTransformation
    }

    val passwordIcon     = remember(passwordVisible) {
        if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
    }
    val passwordIconDesc = remember(passwordVisible) {
        if (passwordVisible) "Hide password" else "Show password"
    }
    val confirmPasswordIcon     = remember(confirmPasswordVisible) {
        if (confirmPasswordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
    }
    val confirmPasswordIconDesc = remember(confirmPasswordVisible) {
        if (confirmPasswordVisible) "Hide password" else "Show password"
    }

    // Stable KeyboardActions — only recreated if focusManager reference changes
    val nameKeyboardActions = remember(focusManager) {
        KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) })
    }
    val emailKeyboardActions = remember(focusManager) {
        KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) })
    }
    val passwordKeyboardActions = remember(focusManager) {
        KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) })
    }
    val confirmPasswordKeyboardActions = remember(focusManager, stableOnSignUp) {
        KeyboardActions(onDone = {
            focusManager.clearFocus()
            if (canSubmit) stableOnSignUp(name, email, password)
        })
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .clickable(
                indication        = null,
                interactionSource = bgInteractionSource
            ) { focusManager.clearFocus() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(64.dp))

            // ── App Icon ──────────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(IconBgColor),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "🎬", fontSize = 28.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ── Title ─────────────────────────────────────────────────────
            Text(
                text = "CREATE ACCOUNT",
                color = TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Join the community of movie lovers",
                color = TextSecondary,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(40.dp))

            // ── Full Name Field ───────────────────────────────────────────
            FieldBlock(label = "FULL NAME") {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = {
                        Text("John Doe", color = TextSecondary, fontSize = 14.sp)
                    },
                    modifier        = Modifier.fillMaxWidth(),
                    shape           = FieldShape,
                    colors          = fieldColors,
                    singleLine      = true,
                    keyboardOptions = NameKeyboardOptions,
                    keyboardActions = nameKeyboardActions
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ── Email Field ───────────────────────────────────────────────
            FieldBlock(label = "EMAIL") {
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    placeholder = {
                        Text("your@email.com", color = TextSecondary, fontSize = 14.sp)
                    },
                    modifier        = Modifier.fillMaxWidth(),
                    shape           = FieldShape,
                    colors          = fieldColors,
                    singleLine      = true,
                    keyboardOptions = EmailKeyboardOptions,
                    keyboardActions = emailKeyboardActions
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ── Password Field ────────────────────────────────────────────
            FieldBlock(label = "PASSWORD") {
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    placeholder = {
                        Text("••••••••", color = TextSecondary, fontSize = 14.sp)
                    },
                    modifier             = Modifier.fillMaxWidth(),
                    shape                = FieldShape,
                    visualTransformation = passwordTransformation,
                    trailingIcon = {
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(
                                imageVector        = passwordIcon,
                                contentDescription = passwordIconDesc,
                                tint               = TextSecondary
                            )
                        }
                    },
                    colors          = fieldColors,
                    singleLine      = true,
                    keyboardOptions = PasswordKeyboardOptions,
                    keyboardActions = passwordKeyboardActions
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ── Confirm Password Field ────────────────────────────────────
            FieldBlock(label = "CONFIRM PASSWORD") {
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    placeholder = {
                        Text("••••••••", color = TextSecondary, fontSize = 14.sp)
                    },
                    modifier             = Modifier.fillMaxWidth(),
                    shape                = FieldShape,
                    visualTransformation = confirmPasswordTransformation,
                    isError              = passwordMismatch,
                    trailingIcon = {
                        IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                            Icon(
                                imageVector        = confirmPasswordIcon,
                                contentDescription = confirmPasswordIconDesc,
                                tint               = TextSecondary
                            )
                        }
                    },
                    colors          = fieldColors,
                    singleLine      = true,
                    keyboardOptions = ConfirmPasswordKeyboardOptions,
                    keyboardActions = confirmPasswordKeyboardActions
                )
                // Mismatch hint — only allocates string when visible
                if (passwordMismatch) {
                    Text(
                        text = "Passwords do not match",
                        color = ErrorColor,
                        fontSize = 11.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // ── Sign Up Button ────────────────────────────────────────────
            Button(
                onClick = { if (canSubmit) stableOnSignUp(name, email, password) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                enabled = canSubmit,
                shape   = ButtonShape,
                colors  = ButtonDefaults.buttonColors(
                    containerColor         = PrimaryRed,
                    disabledContainerColor = SurfaceColor,
                    contentColor           = TextPrimary,
                    disabledContentColor   = TextSecondary
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = "CREATE ACCOUNT",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // ── Divider ───────────────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Divider(modifier = Modifier.weight(1f), color = DividerColor, thickness = 1.dp)
                Text(text = "  or continue with  ", color = TextSecondary, fontSize = 12.sp)
                Divider(modifier = Modifier.weight(1f), color = DividerColor, thickness = 1.dp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ── Social Buttons ────────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SocialButton(label = "Google", modifier = Modifier.weight(1f), onClick = stableOnGoogleSignIn)
                SocialButton(label = "Apple",  modifier = Modifier.weight(1f), onClick = stableOnAppleSignIn)
                SocialButton(label = "X",      modifier = Modifier.weight(1f), onClick = stableOnXSignIn)
            }

            Spacer(modifier = Modifier.height(36.dp))

            // ── Sign In Link ──────────────────────────────────────────────
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text(
                    text = "Already have an account? ",
                    color = TextSecondary,
                    fontSize = 13.sp
                )
                Text(
                    text = "Sign In",
                    color = PrimaryRed,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable { stableOnSignIn() }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// ─── Field Block ─────────────────────────────────────────────────────────────
// Extracted to avoid repeating label + content pattern across all 4 fields
@Composable
private fun FieldBlock(
    label: String,
    content: @Composable () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            color = TextSecondary,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        content()
    }
}

// ─── Social Button ────────────────────────────────────────────────────────────
@Composable
private fun SocialButton(
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val stableOnClick = remember { onClick }

    OutlinedButton(
        onClick  = stableOnClick,
        modifier = modifier.height(48.dp),
        shape    = FieldShape,
        border   = SocialButtonBorder,
        colors   = ButtonDefaults.outlinedButtonColors(
            containerColor = SocialButtonColor,
            contentColor   = TextPrimary
        )
    ) {
        Text(
            text       = label,
            fontSize   = 13.sp,
            fontWeight = FontWeight.Medium,
            color      = TextPrimary,
            textAlign  = TextAlign.Center
        )
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────
@Preview(
    showBackground = true,
    backgroundColor = 0xFF0D0D0D,
    device = "spec:width=411dp,height=891dp",
    showSystemUi = true
)
@Composable
fun SignUpScreenPreview() {
    MaterialTheme {
        SignUpScreen()
    }
}