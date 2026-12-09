package com.gttms.app.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.gttms.app.model.AuthScreenRoute
import com.gttms.app.model.GttmsUiState
import com.gttms.app.model.MainTab
import com.gttms.app.model.SampleGttmsData
import com.gttms.app.model.UserRole
import com.gttms.app.ui.components.GttmsBottomNavBar
import com.gttms.app.ui.screens.LoginScreen
import com.gttms.app.ui.screens.MapScreen
import com.gttms.app.ui.screens.ScheduleScreen
import com.gttms.app.ui.screens.SettingsScreen
import com.gttms.app.ui.screens.SignUpScreen
import com.gttms.app.ui.theme.GTTMSTheme

@Composable
fun GttmsApp() {
    var uiState by remember { mutableStateOf(GttmsUiState()) }

    GTTMSTheme(darkTheme = uiState.darkModeEnabled) {
        when (uiState.authRoute) {
            AuthScreenRoute.LOGIN -> {
                LoginScreen(
                    selectedRole = uiState.loginRoleSelection,
                    onSelectRole = { role -> uiState = uiState.copy(loginRoleSelection = role) },
                    onLoginClick = { username, role ->
                        uiState = if (role == UserRole.DRIVER) {
                            uiState.copy(
                                authRoute = AuthScreenRoute.MAIN,
                                userRole = UserRole.DRIVER,
                                activeTab = MainTab.MAP,
                                displayName = username.ifBlank { "Dog Driver" },
                                subtitle = "Driver 1 | Truck 3",
                                avatarTag = "DD",
                                isRouteStarted = false,
                                isMapSheetExpanded = true,
                            )
                        } else {
                            val cleanName = username.ifBlank { "ResidentUser" }
                            uiState.copy(
                                authRoute = AuthScreenRoute.MAIN,
                                userRole = UserRole.RESIDENT,
                                activeTab = MainTab.MAP,
                                displayName = cleanName,
                                subtitle = "Verified Resident",
                                avatarTag = cleanName.take(2).uppercase(),
                                isMapSheetExpanded = true,
                            )
                        }
                    },
                    onContinueAsGuestClick = {
                        uiState = uiState.copy(
                            authRoute = AuthScreenRoute.MAIN,
                            userRole = UserRole.GUEST,
                            activeTab = MainTab.MAP,
                            displayName = "Guest67",
                            subtitle = "Login to edit profile",
                            avatarTag = ":3",
                            isMapSheetExpanded = true,
                        )
                    },
                    onSignUpClick = {
                        uiState = uiState.copy(authRoute = AuthScreenRoute.SIGN_UP)
                    },
                )
            }

            AuthScreenRoute.SIGN_UP -> {
                SignUpScreen(
                    onSignUpComplete = { username ->
                        uiState = uiState.copy(
                            authRoute = AuthScreenRoute.MAIN,
                            userRole = UserRole.RESIDENT,
                            activeTab = MainTab.MAP,
                            displayName = username,
                            subtitle = "Verified Resident",
                            avatarTag = username.take(2).uppercase(),
                            isMapSheetExpanded = true,
                        )
                    },
                    onBackToLogin = {
                        uiState = uiState.copy(authRoute = AuthScreenRoute.LOGIN)
                    },
                )
            }

            AuthScreenRoute.MAIN -> {
                Column(modifier = Modifier.fillMaxSize()) {
                    Box(modifier = Modifier.weight(1f)) {
                        when (uiState.activeTab) {
                            MainTab.MAP -> MapScreen(
                                state = uiState,
                                onToggleSheet = {
                                    uiState = uiState.copy(isMapSheetExpanded = !uiState.isMapSheetExpanded)
                                },
                                onStartRoute = {
                                    uiState = uiState.copy(isRouteStarted = true)
                                },
                                onMarkCollected = {
                                    val nextIdx = (uiState.currentStopIndex + 1) % SampleGttmsData.routeAStops.size
                                    val resetRoute = nextIdx == 0
                                    uiState = uiState.copy(
                                        currentStopIndex = if (resetRoute) 2 else nextIdx,
                                        isRouteStarted = !resetRoute,
                                    )
                                },
                            )

                            MainTab.SCHEDULE -> ScheduleScreen(
                                role = uiState.userRole,
                                selectedDayIndex = uiState.selectedDayIndex,
                                onSelectDay = { dayIdx -> uiState = uiState.copy(selectedDayIndex = dayIdx) },
                                onViewRouteClick = {
                                    uiState = uiState.copy(
                                        activeTab = MainTab.MAP,
                                        isMapSheetExpanded = true,
                                    )
                                },
                            )

                            MainTab.SETTINGS -> SettingsScreen(
                                state = uiState,
                                onEditName = { newName ->
                                    uiState = uiState.copy(
                                        displayName = newName,
                                        avatarTag = newName.take(2).uppercase(),
                                    )
                                },
                                onToggleSms = { enabled -> uiState = uiState.copy(smsNotificationsEnabled = enabled) },
                                onSelectAlertLead = { lead -> uiState = uiState.copy(alertLeadOption = lead) },
                                onToggleShareLocation = { enabled -> uiState = uiState.copy(shareLocationDuringCollection = enabled) },
                                onToggleKeepScreenOn = { enabled -> uiState = uiState.copy(keepScreenOnDuringCollection = enabled) },
                                onToggleTts = { enabled -> uiState = uiState.copy(ttsPromptOnNextStop = enabled) },
                                onToggleScheduleChanges = { enabled -> uiState = uiState.copy(scheduleChangesAlert = enabled) },
                                onToggleDarkMode = { enabled -> uiState = uiState.copy(darkModeEnabled = enabled) },
                                onSignUpFromGuest = { uiState = uiState.copy(authRoute = AuthScreenRoute.SIGN_UP) },
                                onLogoutClick = { uiState = GttmsUiState(darkModeEnabled = uiState.darkModeEnabled) },
                            )
                        }
                    }

                    GttmsBottomNavBar(
                        activeTab = uiState.activeTab,
                        onTabSelected = { tab -> uiState = uiState.copy(activeTab = tab) },
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun GttmsAppPreview() {
    GttmsApp()
}
