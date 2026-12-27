package net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.R
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.JetPackComposeTheme
import net.iesseveroochoa.carlesmorajavaloyes.jetpackcompose.ui.theme.Typography

@Composable
fun UbicacionCard(
    modifier: Modifier = Modifier
){
    Row(

        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .padding(15.dp)
            .clip(RoundedCornerShape(25.dp))
            //.size(50.dp)
            .background(Color.White)
            .clickable(onClick = {})
    ) {
        //Icon
        Icon(
            painter = painterResource(R.drawable.location_icon),
            contentDescription = null,
            //modifier = modifier.size(10.dp)

        )
        //Text(Ciudad)
        Spacer(modifier = modifier.width(5.dp))
        Text(
            text = stringResource(R.string.name_ciudad,"Elche"),
            style = Typography.labelLarge,

        )
        //Text(País)
        Text(
            text = stringResource(R.string.name_pais,",España "),
            style = Typography.labelLarge,

        )

    }


}



@Preview(showBackground = true)
@Composable
fun UbicacionCardPreview(){


    JetPackComposeTheme {
        UbicacionCard()


    }
}