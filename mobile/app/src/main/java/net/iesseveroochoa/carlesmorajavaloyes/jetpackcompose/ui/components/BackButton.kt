package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import android.widget.Space
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme

@Composable
fun BackButton(onClick: () -> Unit,
) {
    IconButton(onClick = onClick) {
        Icon(painter = painterResource(R.drawable.arrowback_icon),
            contentDescription = stringResource(R.string.back))
    }

}

@Preview(showBackground = true)
@Composable
fun BackButtonPreview() {
    JetPackComposeTheme {
        BackButton(onClick = {})
    }
}