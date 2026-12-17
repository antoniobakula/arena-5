package com.example.arena5

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val Zelena = Color(0xFF2FD36B)
val TamnaPozadina = Color(0xFF0F1112)
val SvijetliTekst = Color(0xFFF1F3F2)
val SivaTekst = Color(0xFFD5DAD7)

@Composable
fun WelcomeScreen(
    onPrijavaClick: () -> Unit,
    onRegistracijaClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TamnaPozadina)
    ) {
        Image(
            painter = painterResource(id = R.drawable.hero),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            TamnaPozadina.copy(alpha = 0.5f),
                            TamnaPozadina.copy(alpha = 0.95f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(24.dp)
        ) {
            Text(
                text = buildAnnotatedString {
                    append("ARENA ")
                    withStyle(SpanStyle(color = Zelena)) { append("5") }
                },
                color = SvijetliTekst,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "SPORTSKI CENTAR · OSIJEK",
                color = Zelena,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.5.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Rezerviraj teren u par klikova.",
                color = SvijetliTekst,
                fontSize = 34.sp,
                lineHeight = 40.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Odaberi teren, datum i slobodan termin. Podsjetit ćemo te prije početka utakmice.",
                color = SivaTekst,
                fontSize = 16.sp,
                lineHeight = 24.sp
            )
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onPrijavaClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Zelena,
                    contentColor = TamnaPozadina
                )
            ) {
                Text("Prijava", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedButton(
                onClick = onRegistracijaClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(2.dp, SvijetliTekst),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = SvijetliTekst)
            ) {
                Text("Registracija", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun WelcomeScreenPreview() {
    WelcomeScreen(onPrijavaClick = {}, onRegistracijaClick = {})
}
