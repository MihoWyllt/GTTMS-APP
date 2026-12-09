package com.gttms.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gttms.app.R
import com.gttms.app.model.GttmsUiState
import com.gttms.app.model.SampleGttmsData
import com.gttms.app.model.UserRole
import com.gttms.app.ui.components.GttmsToggleSwitch
import com.gttms.app.ui.theme.BorderGrey
import com.gttms.app.ui.theme.BrandBlue
import com.gttms.app.ui.theme.GTTMSTheme
import com.gttms.app.ui.theme.HandleGrey
import com.gttms.app.ui.theme.InactiveGrey
import com.gttms.app.ui.theme.KarlaFont
import com.gttms.app.ui.theme.LogoutRed
import com.gttms.app.ui.theme.MontserratFont
import com.gttms.app.ui.theme.SlateLabel

@Composable
fun SettingsScreen(
    state: GttmsUiState,
    onEditName: (String) -> Unit,
    onToggleSms: (Boolean) -> Unit,
    onSelectAlertLead: (String) -> Unit,
    onToggleShareLocation: (Boolean) -> Unit,
    onToggleKeepScreenOn: (Boolean) -> Unit,
    onToggleTts: (Boolean) -> Unit,
    onToggleScheduleChanges: (Boolean) -> Unit,
    onToggleDarkMode: (Boolean) -> Unit,
    onSignUpFromGuest: () -> Unit,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showEditDialog by remember { mutableStateOf(false) }
    var showAlertMenu by remember { mutableStateOf(false) }
    val isGuest = state.userRole == UserRole.GUEST
    val isDriver = state.userRole == UserRole.DRIVER
    val onBg = MaterialTheme.colorScheme.onBackground

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Settings",
            fontFamily = MontserratFont,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            color = onBg,
            modifier = Modifier.padding(horizontal = 16.dp),
        )
        Spacer(modifier = Modifier.height(20.dp))

        // Profile Card
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp)
                .shadow(4.dp, RoundedCornerShape(14.dp), ambientColor = BrandBlue.copy(alpha = 0.25f)),
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(2.dp, BrandBlue),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 22.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .background(BrandBlue, RoundedCornerShape(7.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = state.avatarTag,
                        fontFamily = MontserratFont,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = Color.White,
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = state.displayName,
                        fontFamily = MontserratFont,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = onBg,
                    )
                    Text(
                        text = state.subtitle,
                        fontFamily = KarlaFont,
                        fontSize = 15.sp,
                        color = onBg.copy(alpha = 0.45f),
                    )
                }
                Button(
                    onClick = { if (!isGuest) showEditDialog = true },
                    enabled = !isGuest,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrandBlue,
                        disabledContainerColor = InactiveGrey,
                        contentColor = Color.White,
                        disabledContentColor = Color.White,
                    ),
                    modifier = Modifier
                        .width(75.dp)
                        .height(35.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
                ) {
                    Text(
                        text = "Edit",
                        fontFamily = MontserratFont,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(26.dp))

        if (isDriver) {
            SectionLabel("LOCATION SHARING")
            Spacer(modifier = Modifier.height(8.dp))
            SettingsSectionCard {
                SettingsToggleRow(
                    title = "Share Location During Collection",
                    checked = state.shareLocationDuringCollection,
                    onCheckedChange = onToggleShareLocation,
                )
                HorizontalDivider(color = BrandBlue.copy(alpha = 0.4f), thickness = 1.dp)
                SettingsToggleRow(
                    title = "Keep Screen on During Collection",
                    checked = state.keepScreenOnDuringCollection,
                    onCheckedChange = onToggleKeepScreenOn,
                )
            }

            Spacer(modifier = Modifier.height(18.dp))
            SectionLabel("NAVIGATION AND ALERTS")
            Spacer(modifier = Modifier.height(8.dp))
            SettingsSectionCard {
                SettingsToggleRow(
                    title = "TTS Prompt on Next Stop",
                    checked = state.ttsPromptOnNextStop,
                    onCheckedChange = onToggleTts,
                )
                HorizontalDivider(color = BrandBlue.copy(alpha = 0.4f), thickness = 1.dp)
                SettingsToggleRow(
                    title = "Schedule Changes",
                    checked = state.scheduleChangesAlert,
                    onCheckedChange = onToggleScheduleChanges,
                )
            }
        } else {
            SectionLabel("NOTIFICATIONS")
            Spacer(modifier = Modifier.height(8.dp))
            Box(modifier = Modifier.fillMaxWidth()) {
                SettingsSectionCard {
                    SettingsToggleRow(
                        title = "SMS Notifications",
                        checked = state.smsNotificationsEnabled,
                        onCheckedChange = onToggleSms,
                        enabled = !isGuest,
                    )
                    HorizontalDivider(color = BrandBlue.copy(alpha = 0.4f), thickness = 1.dp)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(62.dp)
                            .clickable(enabled = !isGuest) { showAlertMenu = true }
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = "When to Alert?",
                            fontFamily = KarlaFont,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = onBg,
                        )
                        Box {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = state.alertLeadOption,
                                    fontFamily = KarlaFont,
                                    fontSize = 15.sp,
                                    color = onBg.copy(alpha = 0.5f),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    painter = painterResource(R.drawable.ic_dropdown),
                                    contentDescription = "Select alert lead time",
                                    tint = HandleGrey,
                                    modifier = Modifier
                                        .size(14.dp)
                                        .rotate(180f),
                                )
                            }
                            DropdownMenu(
                                expanded = showAlertMenu,
                                onDismissRequest = { showAlertMenu = false },
                            ) {
                                SampleGttmsData.alertLeadOptions.forEach { option ->
                                    DropdownMenuItem(
                                        text = { Text(option, fontFamily = KarlaFont) },
                                        onClick = {
                                            onSelectAlertLead(option)
                                            showAlertMenu = false
                                        },
                                    )
                                }
                            }
                        }
                    }
                }

                // Translucent Figma overlay when browsing as Guest
                if (isGuest) {
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(BrandBlue.copy(alpha = 0.55f), RoundedCornerShape(7.dp)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Login to Access",
                                fontFamily = KarlaFont,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = Color.White,
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Text(
                                    text = "Don’t Have an Account?",
                                    fontFamily = KarlaFont,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = Color.White,
                                )
                                Surface(
                                    modifier = Modifier.clickable(onClick = onSignUpFromGuest),
                                    shape = RoundedCornerShape(8.dp),
                                    color = BrandBlue,
                                ) {
                                    Text(
                                        text = "Sign-Up",
                                        fontFamily = MontserratFont,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))
        SectionLabel("PREFERENCES")
        Spacer(modifier = Modifier.height(8.dp))
        SettingsSectionCard {
            SettingsToggleRow(
                title = "Dark Mode",
                checked = state.darkModeEnabled,
                onCheckedChange = onToggleDarkMode,
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Log Out Card matching Figma
        val logoutColor = if (isGuest) BorderGrey else LogoutRed
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(38.dp)
                .shadow(4.dp, RoundedCornerShape(7.dp), ambientColor = BrandBlue.copy(alpha = 0.25f))
                .clickable(onClick = onLogoutClick),
            shape = RoundedCornerShape(7.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(2.dp, BrandBlue),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = if (isGuest) "Log Out / Exit Guest" else "Log Out",
                    fontFamily = KarlaFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = logoutColor,
                    textAlign = TextAlign.Start,
                )
                Icon(
                    painter = painterResource(R.drawable.ic_logout),
                    contentDescription = "Log Out",
                    tint = logoutColor,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
        Spacer(modifier = Modifier.height(28.dp))
    }

    if (showEditDialog) {
        var editedName by remember { mutableStateOf(state.displayName) }
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Edit Profile Name", fontFamily = MontserratFont, fontWeight = FontWeight.Bold) },
            text = {
                OutlinedTextField(
                    value = editedName,
                    onValueChange = { editedName = it },
                    singleLine = true,
                    label = { Text("Display Name") },
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (editedName.isNotBlank()) onEditName(editedName.trim())
                        showEditDialog = false
                    },
                ) {
                    Text("Save", color = BrandBlue, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("Cancel")
                }
            },
        )
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        fontFamily = KarlaFont,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        color = SlateLabel,
        modifier = Modifier.padding(horizontal = 4.dp),
    )
}

@Composable
private fun SettingsSectionCard(content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(7.dp), ambientColor = BrandBlue.copy(alpha = 0.25f)),
        shape = RoundedCornerShape(7.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(2.dp, BrandBlue),
    ) {
        Column(content = content)
    }
}

@Composable
private fun SettingsToggleRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    enabled: Boolean = true,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(62.dp)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = title,
            fontFamily = KarlaFont,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f),
        )
        Spacer(modifier = Modifier.width(10.dp))
        GttmsToggleSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            enabled = enabled,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun GuestSettingsPreview() {
    GTTMSTheme {
        SettingsScreen(
            state = GttmsUiState(userRole = UserRole.GUEST),
            onEditName = {},
            onToggleSms = {},
            onSelectAlertLead = {},
            onToggleShareLocation = {},
            onToggleKeepScreenOn = {},
            onToggleTts = {},
            onToggleScheduleChanges = {},
            onToggleDarkMode = {},
            onSignUpFromGuest = {},
            onLogoutClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun DriverSettingsPreview() {
    GTTMSTheme {
        SettingsScreen(
            state = GttmsUiState(
                userRole = UserRole.DRIVER,
                displayName = "Dog Driver",
                subtitle = "Driver 1 | Truck 3",
                avatarTag = "DD",
            ),
            onEditName = {},
            onToggleSms = {},
            onSelectAlertLead = {},
            onToggleShareLocation = {},
            onToggleKeepScreenOn = {},
            onToggleTts = {},
            onToggleScheduleChanges = {},
            onToggleDarkMode = {},
            onSignUpFromGuest = {},
            onLogoutClick = {},
        )
    }
}
