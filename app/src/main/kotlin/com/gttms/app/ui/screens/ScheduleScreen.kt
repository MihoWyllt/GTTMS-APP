package com.gttms.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gttms.app.model.SampleGttmsData
import com.gttms.app.model.ScheduleDay
import com.gttms.app.model.UserRole
import com.gttms.app.ui.components.GttmsDayGrid
import com.gttms.app.ui.theme.BrandBlue
import com.gttms.app.ui.theme.GTTMSTheme
import com.gttms.app.ui.theme.KarlaFont
import com.gttms.app.ui.theme.MontserratFont
import com.gttms.app.ui.theme.SlateLabel

@Composable
fun ScheduleScreen(
    role: UserRole,
    selectedDayIndex: Int,
    onSelectDay: (Int) -> Unit,
    onViewRouteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val days = SampleGttmsData.weekSchedule
    val currentDay = days[selectedDayIndex.coerceIn(days.indices)]
    val comingUpDays = days.filterIndexed { idx, _ -> idx != selectedDayIndex }
    val isDriver = role == UserRole.DRIVER

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
    ) {
        Spacer(modifier = Modifier.height(26.dp))
        Text(
            text = if (isDriver) "Schedule/Routes" else "Schedule",
            fontFamily = MontserratFont,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = 16.dp),
        )
        Spacer(modifier = Modifier.height(22.dp))

        GttmsDayGrid(
            days = days,
            selectedIndex = selectedDayIndex,
            onSelectDay = onSelectDay,
        )

        Spacer(modifier = Modifier.height(26.dp))
        Text(
            text = "CURRENT",
            fontFamily = KarlaFont,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            color = SlateLabel,
            modifier = Modifier.padding(horizontal = 4.dp),
        )
        Spacer(modifier = Modifier.height(8.dp))
        ScheduleRowCard(
            day = currentDay,
            isDriver = isDriver,
            highlighted = true,
            onActionClick = onViewRouteClick,
        )

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "COMING UP",
            fontFamily = KarlaFont,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            color = SlateLabel,
            modifier = Modifier.padding(horizontal = 4.dp),
        )
        Spacer(modifier = Modifier.height(8.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            comingUpDays.forEach { day ->
                ScheduleRowCard(
                    day = day,
                    isDriver = isDriver,
                    highlighted = false,
                    onActionClick = onViewRouteClick,
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun ScheduleRowCard(
    day: ScheduleDay,
    isDriver: Boolean,
    highlighted: Boolean,
    onActionClick: () -> Unit,
) {
    val bgColor = if (highlighted) BrandBlue else MaterialTheme.colorScheme.surface
    val fgColor = if (highlighted) Color.White else BrandBlue

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(66.dp),
        shape = RoundedCornerShape(7.dp),
        color = bgColor,
        border = BorderStroke(2.dp, BrandBlue),
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier.width(44.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = day.dayNumber.toString(),
                    fontFamily = KarlaFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = fgColor,
                )
                Text(
                    text = day.shortDay,
                    fontFamily = KarlaFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = fgColor,
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = if (isDriver) day.driverRouteTitle else day.wasteOrRouteTitle,
                    fontFamily = KarlaFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = fgColor,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = day.timeWindow,
                    fontFamily = KarlaFont,
                    fontWeight = FontWeight.Normal,
                    fontSize = 15.sp,
                    color = fgColor,
                    textAlign = TextAlign.Center,
                )
            }

            Text(
                text = if (isDriver) "View\nRoute" else day.truckLabel.replace(" ", "\n"),
                fontFamily = KarlaFont,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = fgColor,
                textAlign = TextAlign.Center,
                textDecoration = if (isDriver) TextDecoration.Underline else TextDecoration.None,
                modifier = Modifier
                    .width(56.dp)
                    .clickable(enabled = isDriver, onClick = onActionClick),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ResidentSchedulePreview() {
    GTTMSTheme {
        ScheduleScreen(
            role = UserRole.RESIDENT,
            selectedDayIndex = 0,
            onSelectDay = {},
            onViewRouteClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun DriverRouteSchedulePreview() {
    GTTMSTheme {
        ScheduleScreen(
            role = UserRole.DRIVER,
            selectedDayIndex = 0,
            onSelectDay = {},
            onViewRouteClick = {},
        )
    }
}
