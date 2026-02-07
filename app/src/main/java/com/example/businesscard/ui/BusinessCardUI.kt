package com.example.businesscard.ui

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.R

@Composable
fun BusinessCardUI() {
    val configuration = LocalConfiguration.current
    val isLandscape =
        configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = colorResource(R.color.card_background)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(dimensionResource(R.dimen.padding_standard))
        ) {
            if (!isLandscape) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.weight(1f))
                    MainHeader()
                    Spacer(modifier = Modifier.weight(1f))
                    ContactSection(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentWidth(Alignment.CenterHorizontally)
                    )
                }
            }
            else {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    MainHeader()
                    ContactSection()
                }
            }
        }
    }
}



@Composable
fun MainHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Image(
            painter = painterResource(R.drawable.android_logo),
            contentDescription = "Logo",
            modifier = Modifier
                .size(dimensionResource(R.dimen.avatar_size))
                .padding(8.dp)
                .clip(RoundedCornerShape(16.dp))
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.full_name),
            fontSize = dimensionResource(R.dimen.font_name).value.sp,
            fontWeight = FontWeight.ExtraBold,
            color = colorResource(R.color.primary_text),
            letterSpacing = 1.sp
        )
        Text(
            text = stringResource(R.string.group_name),
            fontSize = dimensionResource(R.dimen.font_group).value.sp,
            color = colorResource(R.color.icon_tint),
            fontWeight = FontWeight.Light
        )
    }
}


@Composable
fun ContactSection(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.width(IntrinsicSize.Max),
        verticalArrangement = Arrangement.spacedBy(
            dimensionResource(R.dimen.spacer_small)
        )
    ) {
        ContactRow(iconId = R.drawable.ic_phone, textId = R.string.phone_label)
        ContactRow(iconId = R.drawable.ic_email, textId = R.string.email_label)
        ContactRow(iconId = R.drawable.ic_tg, textId = R.string.telegram_label)
    }
}


@Composable
fun ContactRow(iconId: Int, textId: Int) {
    Row(
        modifier = Modifier
            .padding(vertical = dimensionResource(R.dimen.padding_small)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(iconId),
            contentDescription = null,
            modifier = Modifier.size(dimensionResource(R.dimen.icon_size)),
            tint = colorResource(R.color.icon_tint)
        )

        Spacer(modifier = Modifier.width(dimensionResource(R.dimen.spacer_medium)))

        Text(
            text = stringResource(textId),
            fontSize = dimensionResource(R.dimen.font_contact).value.sp,
            color = colorResource(R.color.secondary_text),
            maxLines = 1,
            softWrap = false
        )
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BusinessCardPreview() {
    BusinessCardUI()
}
