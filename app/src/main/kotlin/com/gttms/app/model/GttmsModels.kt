package com.gttms.app.model

enum class UserRole {
    GUEST,
    RESIDENT,
    DRIVER,
}

enum class AuthScreenRoute {
    LOGIN,
    SIGN_UP,
    MAIN,
}

enum class MainTab(val label: String) {
    MAP("Map"),
    SCHEDULE("Schedule"),
    SETTINGS("Settings"),
}

data class ScheduleDay(
    val dayNumber: Int,
    val shortDay: String,
    val wasteOrRouteTitle: String,
    val driverRouteTitle: String,
    val timeWindow: String,
    val truckLabel: String,
    val isCurrent: Boolean = false,
)

data class PickupStop(
    val code: String,
    val name: String,
)

data class GttmsUiState(
    val authRoute: AuthScreenRoute = AuthScreenRoute.LOGIN,
    val userRole: UserRole = UserRole.GUEST,
    val activeTab: MainTab = MainTab.MAP,
    val loginRoleSelection: UserRole = UserRole.RESIDENT,
    val displayName: String = "Guest67",
    val subtitle: String = "Login to edit profile",
    val avatarTag: String = ":3",
    val selectedDayIndex: Int = 0,
    // Map sheet state
    val isMapSheetExpanded: Boolean = true,
    val isRouteStarted: Boolean = false,
    val currentStopIndex: Int = 2, // Spot C ("2 of 5 stops collected", 40%)
    val truckFillPercent: Int = 50,
    // Settings state
    val smsNotificationsEnabled: Boolean = false,
    val alertLeadOption: String = "1 Pick-up Point Early",
    val shareLocationDuringCollection: Boolean = true,
    val keepScreenOnDuringCollection: Boolean = true,
    val ttsPromptOnNextStop: Boolean = false,
    val scheduleChangesAlert: Boolean = true,
    val darkModeEnabled: Boolean = false,
)

object SampleGttmsData {
    val weekSchedule = listOf(
        ScheduleDay(1, "SUN", "GENERAL WASTE", "Route A", "8:00PM - -:--", "TRUCK 3", isCurrent = true),
        ScheduleDay(2, "MON", "NABUBULOK", "Route A", "8:00PM - -:--", "TRUCK 3"),
        ScheduleDay(3, "TUE", "NABUBULOK", "Route A", "8:00PM - -:--", "TRUCK 3"),
        ScheduleDay(4, "WED", "DI-NABUBULOK", "Route A", "8:00PM - -:--", "TRUCK 3"),
        ScheduleDay(5, "THU", "GENERAL WASTE", "Route A", "8:00PM - -:--", "TRUCK 3"),
        ScheduleDay(6, "FRI", "NABUBULOK", "Route A", "8:00PM - -:--", "TRUCK 3"),
        ScheduleDay(7, "SAT", "GENERAL WASTE", "Route A", "8:00PM - -:--", "TRUCK 3"),
    )

    val routeAStops = listOf(
        PickupStop("A", "Floodway Bridge Entry, West Bank Rd."),
        PickupStop("B", "San Andres Gate 2, West Bank Rd."),
        PickupStop("C", "Cup Street West Bank Rd."),
        PickupStop("D", "Creamer St. West Bank Rd."),
        PickupStop("E", "Sitio Victoria Turnaround, Cainta"),
    )

    val alertLeadOptions = listOf(
        "1 Pick-up Point Early",
        "2 Pick-up Points Early",
        "10 Minutes Before Arrival",
    )
}
