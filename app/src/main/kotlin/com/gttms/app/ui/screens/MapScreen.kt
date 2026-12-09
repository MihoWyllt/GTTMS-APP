package com.gttms.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gttms.app.R
import com.gttms.app.model.GttmsUiState
import com.gttms.app.model.PickupStop
import com.gttms.app.model.SampleGttmsData
import com.gttms.app.model.UserRole
import com.gttms.app.ui.components.GttmsOutlinedActionButton
import com.gttms.app.ui.components.GttmsPrimaryButton
import com.gttms.app.ui.theme.BorderGrey
import com.gttms.app.ui.theme.BrandBlue
import com.gttms.app.ui.theme.GTTMSTheme
import com.gttms.app.ui.theme.HandleGrey
import com.gttms.app.ui.theme.KarlaFont
import com.gttms.app.ui.theme.MontserratFont
import com.gttms.app.ui.theme.SlateLabel
import com.gttms.app.ui.theme.SpotOrange

@Composable
fun MapScreen(
    state: GttmsUiState,
    onToggleSheet: () -> Unit,
    onStartRoute: () -> Unit,
    onMarkCollected: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showIssueDialog by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize()) {
        // West Bank Road corridor map + SVG route corridor overlay
        Image(
            painter = painterResource(R.drawable.map_bg),
            contentDescription = "West Bank Road Map",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Image(
            painter = painterResource(R.drawable.route_line),
            contentDescription = "Collection Route Overlay",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(start = 52.dp, bottom = 72.dp)
                .size(width = 320.dp, height = 430.dp),
        )

        // Subtle offline/telemetry pill for Driver mode
        if (state.userRole == UserRole.DRIVER && state.isRouteStarted) {
            Surface(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 48.dp),
                shape = RoundedCornerShape(20.dp),
                color = BrandBlue,
                shadowElevation = 4.dp,
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(9.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF4ADE80)),
                    )
                    Text(
                        text = "GPS Broadcast Active (5s)",
                        fontFamily = KarlaFont,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = Color.White,
                    )
                }
            }
        }

        // Bottom pop-up sheet matching Figma ("Truck Details Pop-up" & "Start Route (Driver)")
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 24.dp, vertical = 18.dp),
        ) {
            if (!state.isMapSheetExpanded) {
                CollapsedHandlePill(onClick = onToggleSheet)
            } else if (state.userRole == UserRole.DRIVER) {
                DriverRouteSheet(
                    isRouteStarted = state.isRouteStarted,
                    currentStopIndex = state.currentStopIndex,
                    stops = SampleGttmsData.routeAStops,
                    onToggleCollapse = onToggleSheet,
                    onStartRoute = onStartRoute,
                    onMarkCollected = onMarkCollected,
                    onReportIssue = { showIssueDialog = true },
                )
            } else {
                ResidentTruckDetailsSheet(
                    truckLabel = "Truck 17",
                    etaText = "10 Minutes",
                    distanceText = "1km away",
                    spotLabel = "Pickup Point C",
                    fillPercent = state.truckFillPercent,
                    onToggleCollapse = onToggleSheet,
                )
            }
        }
    }

    if (showIssueDialog) {
        AlertDialog(
            onDismissRequest = { showIssueDialog = false },
            title = { Text("Report Route Issue", fontFamily = MontserratFont, fontWeight = FontWeight.Bold) },
            text = {
                Text(
                    "Log a traffic bottleneck, road obstruction, or vehicle delay on West Bank Road for Barangay San Andres dispatchers.",
                    fontFamily = KarlaFont,
                )
            },
            confirmButton = {
                TextButton(onClick = { showIssueDialog = false }) {
                    Text("Send Report", color = BrandBlue, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showIssueDialog = false }) {
                    Text("Cancel")
                }
            },
        )
    }
}

@Composable
private fun CollapsedHandlePill(onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .width(96.dp)
            .height(34.dp)
            .shadow(4.dp, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(2.dp, BorderGrey),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Box(
                modifier = Modifier
                    .width(58.dp)
                    .height(8.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(HandleGrey)
                    .border(1.dp, BorderGrey, RoundedCornerShape(8.dp)),
            )
        }
    }
}

@Composable
private fun ResidentTruckDetailsSheet(
    truckLabel: String,
    etaText: String,
    distanceText: String,
    spotLabel: String,
    fillPercent: Int,
    onToggleCollapse: () -> Unit,
) {
    val cardBg = MaterialTheme.colorScheme.surface
    val onCard = MaterialTheme.colorScheme.onSurface

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        color = cardBg,
        border = BorderStroke(2.dp, BorderGrey),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            SheetGrabHandle(onClick = onToggleCollapse)
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = truckLabel,
                fontFamily = MontserratFont,
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
                color = BrandBlue,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Estimated Time of Arrival:",
                fontFamily = MontserratFont,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = SlateLabel,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = etaText,
                fontFamily = MontserratFont,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = onCard,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = distanceText,
                    fontFamily = KarlaFont,
                    fontWeight = FontWeight.Medium,
                    fontSize = 15.sp,
                    color = onCard,
                )
                Box(
                    modifier = Modifier
                        .width(1.5.dp)
                        .height(18.dp)
                        .background(BorderGrey),
                )
                Text(
                    text = buildAnnotatedString {
                        append("Currently at ")
                        withStyle(SpanStyle(color = SpotOrange, fontWeight = FontWeight.Bold)) {
                            append(spotLabel)
                        }
                    },
                    fontFamily = KarlaFont,
                    fontSize = 15.sp,
                    color = onCard,
                )
            }
            Spacer(modifier = Modifier.height(14.dp))

            // 50% fill progress bar matching Figma ("Truck Is 50% Full")
            val progressFraction = (fillPercent.coerceIn(0, 100)) / 100f
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(38.dp)
                    .border(1.5.dp, Color.Black),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progressFraction)
                        .fillMaxHeight()
                        .background(BrandBlue),
                )
                Text(
                    text = "Truck Is $fillPercent% Full",
                    fontFamily = KarlaFont,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    color = if (progressFraction >= 0.45f) Color.White else onCard,
                    modifier = Modifier.align(Alignment.Center),
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun DriverRouteSheet(
    isRouteStarted: Boolean,
    currentStopIndex: Int,
    stops: List<PickupStop>,
    onToggleCollapse: () -> Unit,
    onStartRoute: () -> Unit,
    onMarkCollected: () -> Unit,
    onReportIssue: () -> Unit,
) {
    val cardBg = MaterialTheme.colorScheme.surface
    val onCard = MaterialTheme.colorScheme.onSurface

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        color = cardBg,
        border = BorderStroke(2.dp, BorderGrey),
    ) {
        if (!isRouteStarted) {
            Column(
                modifier = Modifier.padding(horizontal = 22.dp, vertical = 14.dp),
            ) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    SheetGrabHandle(onClick = onToggleCollapse)
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Route A",
                    fontFamily = MontserratFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 32.sp,
                    color = BrandBlue,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "West Bank Road San Andres Cainta, Rizal",
                    fontFamily = KarlaFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = onCard,
                    lineHeight = 26.sp,
                )
                Spacer(modifier = Modifier.height(16.dp))
                GttmsPrimaryButton(
                    text = "Start Route",
                    onClick = onStartRoute,
                    heightDp = 42,
                    trailingIconRes = R.drawable.ic_play_arrow,
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(modifier = Modifier.height(6.dp))
            }
        } else {
            val safeIdx = currentStopIndex.coerceIn(0, stops.lastIndex)
            val currentStop = stops[safeIdx]
            val nextStop = stops.getOrNull(safeIdx + 1)
            val percent = ((safeIdx * 100) / stops.size).coerceIn(0, 100)

            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp),
            ) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    SheetGrabHandle(onClick = onToggleCollapse)
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = buildAnnotatedString {
                        append("Current Pick-Up Spot - ")
                        withStyle(SpanStyle(color = SpotOrange)) { append(currentStop.code) }
                    },
                    fontFamily = MontserratFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = SlateLabel,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = currentStop.name,
                    fontFamily = KarlaFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = onCard,
                    lineHeight = 28.sp,
                )
                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(color = BorderGrey, thickness = 1.dp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (nextStop != null) {
                        "Next: Spot ${nextStop.code} | ${nextStop.name}"
                    } else {
                        "Next: Final Turnaround & Dumpsite Unload"
                    },
                    fontFamily = KarlaFont,
                    fontSize = 15.sp,
                    color = onCard,
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = "$safeIdx of ${stops.size} stops collected",
                        fontFamily = MontserratFont,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = BrandBlue,
                    )
                    Text(
                        text = "$percent%",
                        fontFamily = MontserratFont,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = BrandBlue,
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = { percent / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = BrandBlue,
                    trackColor = HandleGrey,
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    GttmsPrimaryButton(
                        text = "Mark As Collected",
                        onClick = onMarkCollected,
                        modifier = Modifier.weight(1.15f),
                    )
                    GttmsOutlinedActionButton(
                        text = "Report Issue",
                        onClick = onReportIssue,
                        modifier = Modifier.weight(1f),
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Confirm only after pickup is complete",
                    fontFamily = KarlaFont,
                    fontSize = 12.sp,
                    color = onCard.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
private fun SheetGrabHandle(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .width(64.dp)
            .height(8.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(HandleGrey)
            .border(1.dp, BorderGrey, RoundedCornerShape(8.dp))
            .clickable(onClick = onClick),
    )
}

@Preview(showBackground = true)
@Composable
private fun ResidentMapPreview() {
    GTTMSTheme {
        MapScreen(
            state = GttmsUiState(userRole = UserRole.RESIDENT),
            onToggleSheet = {},
            onStartRoute = {},
            onMarkCollected = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun DriverRouteStartedPreview() {
    GTTMSTheme {
        MapScreen(
            state = GttmsUiState(userRole = UserRole.DRIVER, isRouteStarted = true),
            onToggleSheet = {},
            onStartRoute = {},
            onMarkCollected = {},
        )
    }
}
