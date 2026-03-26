package com.droidmaster.moviereviewapp.features.auth.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.droidmaster.moviereviewapp.features.auth.AuthViewModel

// ─── Color Palette ───────────────────────────────────────────────────────────
private val BackgroundColor   = Color(0xFF0D0D0D)
private val SurfaceColor      = Color(0xFF1A1A1A)
private val PrimaryRed        = Color(0xFFE53935)
private val TextPrimary       = Color(0xFFFFFFFF)
private val TextSecondary     = Color(0xFF9E9E9E)
private val DividerColor      = Color(0xFF2C2C2C)
private val SocialButtonColor = Color(0xFF1E1E1E)
private val IconBgColor       = Color(0xFFE53935)

private val FieldShape        = RoundedCornerShape(12.dp)
private val ButtonShape       = RoundedCornerShape(12.dp)
private val SocialButtonBorder = BorderStroke(1.dp, DividerColor)

private val EmailKeyboardOptions = KeyboardOptions(
    keyboardType = KeyboardType.Email,
    imeAction    = ImeAction.Next
)
private val PasswordKeyboardOptions = KeyboardOptions(
    keyboardType = KeyboardType.Password,
    imeAction    = ImeAction.Done
)

private val StablePasswordTransformation = PasswordVisualTransformation()

@Composable
fun LoginScreen(
    viewModel: AuthViewModel,
    onSuccess: () -> Unit,
    onSignUp: () -> Unit
) {
    var email           by remember { mutableStateOf("") }
    var password        by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    val isLoading by viewModel.isLoading.collectAsState()

    val focusManager = LocalFocusManager.current
    val bgInteractionSource = remember { MutableInteractionSource() }

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor   = SurfaceColor,
        unfocusedContainerColor = SurfaceColor,
        focusedBorderColor      = PrimaryRed,
        unfocusedBorderColor    = Color.Transparent,
        cursorColor             = PrimaryRed,
        focusedTextColor        = TextPrimary,
        unfocusedTextColor      = TextPrimary
    )

    val passwordTransformation = remember(passwordVisible) {
        if (passwordVisible) VisualTransformation.None else StablePasswordTransformation
    }

    val passwordIcon = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
    
    val emailKeyboardActions = remember(focusManager) {
        KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) })
    }
    val passwordKeyboardActions = remember(focusManager, email, password) {
        KeyboardActions(onDone = {
            focusManager.clearFocus()
            viewModel.login(email, password, onSuccess)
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
            Spacer(modifier = Modifier.height(72.dp))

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

            Text(
                text = "WELCOME BACK",
                color = TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Sign in to your account",
                color = TextSecondary,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(40.dp))

            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "EMAIL",
                    color = TextSecondary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.sp,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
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

            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "PASSWORD",
                    color = TextSecondary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 1.sp,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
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
                                contentDescription = null,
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

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = { viewModel.login(email, password, onSuccess) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape  = ButtonShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryRed,
                    contentColor   = TextPrimary
                ),
                enabled = !isLoading
            ) {
                if (isLoading) {
                    CircularProgressIndicator(color = TextPrimary, modifier = Modifier.size(24.dp))
                } else {
                    Text(
                        text = "SIGN IN",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(modifier = Modifier.weight(1f), color = DividerColor, thickness = 1.dp)
                Text(text = "  or continue with  ", color = TextSecondary, fontSize = 12.sp)
                HorizontalDivider(modifier = Modifier.weight(1f), color = DividerColor, thickness = 1.dp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SocialButton(label = "Google", modifier = Modifier.weight(1f), onClick = {})
                SocialButton(label = "Apple",  modifier = Modifier.weight(1f), onClick = {})
                SocialButton(label = "X",      modifier = Modifier.weight(1f), onClick = {})
            }

            Spacer(modifier = Modifier.height(36.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text(
                    text = "Don't have an account? ",
                    color = TextSecondary,
                    fontSize = 13.sp
                )
                Text(
                    text = "Sign Up",
                    color = PrimaryRed,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable { onSignUp() }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun SocialButton(
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick  = onClick,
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