package com.gttms.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gttms.app.R
import com.gttms.app.model.UserRole
import com.gttms.app.ui.components.GttmsAuthOutlinedButton
import com.gttms.app.ui.components.GttmsInputField
import com.gttms.app.ui.theme.BrandBlue
import com.gttms.app.ui.theme.GTTMSTheme
import com.gttms.app.ui.theme.KarlaFont
import com.gttms.app.ui.theme.MontserratFont

@Composable
fun LoginScreen(
    selectedRole: UserRole,
    onSelectRole: (UserRole) -> Unit,
    onLoginClick: (username: String, role: UserRole) -> Unit,
    onContinueAsGuestClick: () -> Unit,
    onSignUpClick: () -> Unit,
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showForgotDialog by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandBlue)
            .statusBarsPadding(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 31.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.height(76.dp))
            Image(
                painter = painterResource(R.drawable.gttms_logo),
                contentDescription = "GTTMS Logo",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(133.dp),
            )
            Spacer(modifier = Modifier.height(28.dp))

            // Role selector pill so reviewers can switch between Resident and Driver landing modes
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.14f))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                RoleChip(
                    label = "Resident / Guest",
                    selected = selectedRole != UserRole.DRIVER,
                    onClick = { onSelectRole(UserRole.RESIDENT) },
                )
                RoleChip(
                    label = "Driver",
                    selected = selectedRole == UserRole.DRIVER,
                    onClick = { onSelectRole(UserRole.DRIVER) },
                )
            }

            Spacer(modifier = Modifier.height(22.dp))
            GttmsInputField(
                value = username,
                onValueChange = { username = it },
                placeholder = "Username",
            )
            Spacer(modifier = Modifier.height(28.dp))
            GttmsInputField(
                value = password,
                onValueChange = { password = it },
                placeholder = "Password",
                isPassword = true,
                keyboardType = KeyboardType.Password,
            )
            Spacer(modifier = Modifier.height(18.dp))
            Box(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Forgot Your Password?",
                    fontFamily = KarlaFont,
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp,
                    color = Color.White,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .clickable { showForgotDialog = true },
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            GttmsAuthOutlinedButton(
                text = "LOGIN",
                onClick = { onLoginClick(username, selectedRole) },
            )

            if (selectedRole != UserRole.DRIVER) {
                Spacer(modifier = Modifier.height(14.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.Start,
                ) {
                    Text(
                        text = "Don’t Have an Account?",
                        fontFamily = KarlaFont,
                        fontWeight = FontWeight.Normal,
                        fontSize = 16.sp,
                        color = Color.White,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Sign-Up",
                            fontFamily = KarlaFont,
                            fontWeight = FontWeight.Medium,
                            fontSize = 16.sp,
                            color = Color.White,
                            textDecoration = TextDecoration.Underline,
                            modifier = Modifier.clickable(onClick = onSignUpClick),
                        )
                        Text(
                            text = "  or  ",
                            fontFamily = KarlaFont,
                            fontWeight = FontWeight.Normal,
                            fontSize = 16.sp,
                            color = Color.White,
                        )
                        Text(
                            text = "Continue as Guest",
                            fontFamily = KarlaFont,
                            fontWeight = FontWeight.Medium,
                            fontSize = 16.sp,
                            color = Color.White,
                            textDecoration = TextDecoration.Underline,
                            modifier = Modifier.clickable(onClick = onContinueAsGuestClick),
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
        }
    }

    if (showForgotDialog) {
        AlertDialog(
            onDismissRequest = { showForgotDialog = false },
            title = { Text("Reset Password", fontFamily = MontserratFont, fontWeight = FontWeight.Bold) },
            text = {
                Text(
                    "Password recovery requests for West Bank Road residents and GTTMS drivers are verified by the Barangay San Andres Administrator.",
                    fontFamily = KarlaFont,
                )
            },
            confirmButton = {
                TextButton(onClick = { showForgotDialog = false }) {
                    Text("OK", color = BrandBlue, fontWeight = FontWeight.Bold)
                }
            },
        )
    }
}

@Composable
private fun RoleChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(9.dp),
        color = if (selected) Color.White else Color.Transparent,
    ) {
        Text(
            text = label,
            fontFamily = KarlaFont,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            color = if (selected) BrandBlue else Color.White,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
        )
    }
}

@Composable
fun SignUpScreen(
    onSignUpComplete: (username: String) -> Unit,
    onBackToLogin: () -> Unit,
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var otpDigits by remember { mutableStateOf(List(4) { "" }) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandBlue)
            .statusBarsPadding(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 31.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.height(64.dp))
            Image(
                painter = painterResource(R.drawable.gttms_logo),
                contentDescription = "GTTMS Logo",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(133.dp),
            )
            Spacer(modifier = Modifier.height(24.dp))

            GttmsInputField(
                value = username,
                onValueChange = { username = it },
                placeholder = "Username",
            )
            Spacer(modifier = Modifier.height(18.dp))
            GttmsInputField(
                value = password,
                onValueChange = { password = it },
                placeholder = "Password",
                isPassword = true,
                keyboardType = KeyboardType.Password,
            )
            Spacer(modifier = Modifier.height(18.dp))
            GttmsInputField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                placeholder = "Confirm Password",
                isPassword = true,
                keyboardType = KeyboardType.Password,
            )
            Spacer(modifier = Modifier.height(18.dp))
            GttmsInputField(
                value = phone,
                onValueChange = { phone = it },
                placeholder = "Phone Number",
                prefix = "+63",
                keyboardType = KeyboardType.Phone,
            )
            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "4-Pin OTP",
                fontFamily = MontserratFont,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                otpDigits.forEachIndexed { idx, digit ->
                    OtpDigitBox(
                        value = digit,
                        onValueChange = { updated ->
                            if (updated.length <= 1 && updated.all(Char::isDigit)) {
                                otpDigits = otpDigits.toMutableList().also { it[idx] = updated }
                            }
                        },
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
            GttmsAuthOutlinedButton(
                text = "SIGN-UP",
                onClick = { onSignUpComplete(username.ifBlank { "ResidentUser" }) },
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Already have an account? Login",
                fontFamily = KarlaFont,
                fontWeight = FontWeight.Medium,
                fontSize = 15.sp,
                color = Color.White,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier.clickable(onClick = onBackToLogin),
            )
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun OtpDigitBox(
    value: String,
    onValueChange: (String) -> Unit,
) {
    Surface(
        modifier = Modifier
            .width(64.dp)
            .height(72.dp),
        shape = RoundedCornerShape(7.dp),
        color = Color.White,
    ) {
        Box(contentAlignment = Alignment.Center) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                cursorBrush = SolidColor(BrandBlue),
                textStyle = TextStyle(
                    fontFamily = MontserratFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                ),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginResidentPreview() {
    GTTMSTheme {
        LoginScreen(
            selectedRole = UserRole.RESIDENT,
            onSelectRole = {},
            onLoginClick = { _, _ -> },
            onContinueAsGuestClick = {},
            onSignUpClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SignUpPreview() {
    GTTMSTheme {
        SignUpScreen(onSignUpComplete = {}, onBackToLogin = {})
    }
}
