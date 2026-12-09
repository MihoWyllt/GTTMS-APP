package com.gttms.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gttms.app.R
import com.gttms.app.model.MainTab
import com.gttms.app.model.ScheduleDay
import com.gttms.app.ui.theme.BorderGrey
import com.gttms.app.ui.theme.BrandBlue
import com.gttms.app.ui.theme.HandleGrey
import com.gttms.app.ui.theme.KarlaFont
import com.gttms.app.ui.theme.MontserratFont
import com.gttms.app.ui.theme.SwitchThumbBorder
import com.gttms.app.ui.theme.ToggleOnTrack

@Composable
fun GttmsInputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    prefix: String? = null,
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (prefix != null) {
                Text(
                    text = prefix,
                    fontFamily = KarlaFont,
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp,
                    color = Color.Black,
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                if (value.isEmpty()) {
                    Text(
                        text = placeholder,
                        fontFamily = KarlaFont,
                        fontWeight = FontWeight.Light,
                        fontSize = 14.sp,
                        color = Color.Black.copy(alpha = 0.6f),
                    )
                }
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    singleLine = true,
                    textStyle = TextStyle(
                        fontFamily = KarlaFont,
                        fontWeight = FontWeight.Normal,
                        fontSize = 15.sp,
                        color = Color.Black,
                    ),
                    cursorBrush = SolidColor(BrandBlue),
                    visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
                    keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
fun GttmsAuthOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(2.dp, Color.White),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = BrandBlue,
            contentColor = Color.White,
        ),
    ) {
        Text(
            text = text,
            fontFamily = MontserratFont,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color = Color.White,
        )
    }
}

@Composable
fun GttmsPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    heightDp: Int = 46,
    trailingIconRes: Int? = null,
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(heightDp.dp),
        shape = RoundedCornerShape(7.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = BrandBlue,
            contentColor = Color.White,
        ),
        contentPadding = PaddingValues(horizontal = 16.dp),
    ) {
        if (trailingIconRes != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = text,
                    fontFamily = KarlaFont,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    color = Color.White,
                )
                Icon(
                    painter = painterResource(trailingIconRes),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(16.dp),
                )
            }
        } else {
            Text(
                text = text,
                fontFamily = KarlaFont,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = Color.White,
            )
        }
    }
}

@Composable
fun GttmsOutlinedActionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    heightDp: Int = 46,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(heightDp.dp),
        shape = RoundedCornerShape(7.dp),
        border = BorderStroke(1.dp, BrandBlue),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = BrandBlue,
        ),
        contentPadding = PaddingValues(horizontal = 14.dp),
    ) {
        Text(
            text = text,
            fontFamily = KarlaFont,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            color = BrandBlue,
        )
    }
}

@Composable
fun GttmsToggleSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val trackColor = if (checked) ToggleOnTrack else HandleGrey
    Box(
        modifier = modifier
            .width(75.dp)
            .height(35.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(trackColor)
            .clickable(enabled = enabled) { onCheckedChange(!checked) }
            .padding(horizontal = 5.dp, vertical = 3.dp),
    ) {
        Box(
            modifier = Modifier
                .align(if (checked) Alignment.CenterEnd else Alignment.CenterStart)
                .width(31.dp)
                .fillMaxHeight()
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White)
                .border(1.dp, SwitchThumbBorder, RoundedCornerShape(8.dp)),
        )
    }
}

@Composable
fun GttmsBottomNavBar(
    activeTab: MainTab,
    onTabSelected: (MainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val surface = MaterialTheme.colorScheme.surface
    val textColor = MaterialTheme.colorScheme.onSurface
    val tabs = listOf(
        Triple(MainTab.MAP, R.drawable.ic_nav_map, "Map"),
        Triple(MainTab.SCHEDULE, R.drawable.ic_nav_schedule, "Schedule"),
        Triple(MainTab.SETTINGS, R.drawable.ic_nav_settings, "Settings"),
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(surface)
            .navigationBarsPadding(),
    ) {
        // Full-width subtle top divider + blue indicator segment under active tab
        Box(modifier = Modifier.fillMaxWidth().height(3.dp)) {
            HorizontalDivider(
                thickness = 1.dp,
                color = BorderGrey.copy(alpha = 0.5f),
                modifier = Modifier.align(Alignment.BottomCenter),
            )
            Row(modifier = Modifier.fillMaxWidth()) {
                tabs.forEach { (tab, _, _) ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(3.dp)
                            .background(if (tab == activeTab) BrandBlue else Color.Transparent),
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(82.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            tabs.forEach { (tab, iconRes, label) ->
                val isSelected = tab == activeTab
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable { onTabSelected(tab) }
                        .alpha(if (isSelected) 1f else 0.35f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Icon(
                        painter = painterResource(iconRes),
                        contentDescription = label,
                        tint = textColor,
                        modifier = Modifier.size(34.dp),
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = label,
                        fontFamily = KarlaFont,
                        fontWeight = FontWeight.Normal,
                        fontSize = 14.sp,
                        color = textColor,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }
}

@Composable
fun GttmsDayGrid(
    days: List<ScheduleDay>,
    selectedIndex: Int,
    onSelectDay: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            days.take(4).forEachIndexed { idx, day ->
                DaySquareCard(day = day, selected = idx == selectedIndex, onClick = { onSelectDay(idx) })
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(28.dp),
        ) {
            days.drop(4).forEachIndexed { offset, day ->
                val idx = offset + 4
                DaySquareCard(day = day, selected = idx == selectedIndex, onClick = { onSelectDay(idx) })
            }
        }
    }
}

@Composable
private fun DaySquareCard(
    day: ScheduleDay,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val bgColor = if (selected) BrandBlue else MaterialTheme.colorScheme.surface
    val fgColor = if (selected) Color.White else BrandBlue
    Surface(
        modifier = Modifier
            .size(64.dp)
            .shadow(
                elevation = 4.dp,
                shape = RoundedCornerShape(7.dp),
                ambientColor = BrandBlue.copy(alpha = 0.25f),
                spotColor = BrandBlue.copy(alpha = 0.25f),
            )
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(7.dp),
        color = bgColor,
        border = BorderStroke(2.dp, BrandBlue),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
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
    }
}
