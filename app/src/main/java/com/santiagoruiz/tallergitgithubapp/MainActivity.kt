package com.santiagoruiz.tallergitgithubapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.santiagoruiz.tallergitgithubapp.ui.theme.TallerGitGithubAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ImagenPersonal()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true )
@Composable
fun ImagenPersonal(){
    Column(modifier = Modifier.fillMaxSize().padding(30.dp), horizontalAlignment = Alignment.CenterHorizontally ) {
        val painter = painterResource(id = R.drawable.maluma)
        Image(
            painter = painter,
            contentDescription = "Imagen maluma",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape),
            contentScale = ContentScale.FillBounds,
        )

        Text(
            modifier = Modifier.padding(top = 25.dp, bottom = 5.dp),
            text = "Juan Perez",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            modifier = Modifier.padding(top = 2.dp, bottom = 5.dp),
            fontSize = 18.sp,
            color = Color.Blue,
            text = "Desarrollador Movil Jr."
        )
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 8.dp),
            thickness = 1.dp,
            color = Color.Gray
        )
        Text(
            modifier = Modifier
                .fillMaxWidth(),
            text = "EDAD",
            color = Color.Gray,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start

        )
        Text(
            modifier = Modifier.padding(all = 2.dp)
                .fillMaxWidth(),
            text = "20 años",
            fontSize = 17.sp,
            textAlign = TextAlign.Start
        )
        Text(
            modifier = Modifier.padding(start = 2.dp, top = 2.dp)
                .fillMaxWidth(),
            text = "CORREO",
            color = Color.Gray,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start
        )
        Text(
            modifier = Modifier.padding(all = 2.dp)
                .fillMaxWidth(),
            text = "[sruiz557@unab.edu.co]",
            color = Color.Blue,
            fontSize = 17.sp,
            textAlign = TextAlign.Start
        )
        Text(
            modifier = Modifier.padding(start = 2.dp, top = 2.dp)
                .fillMaxWidth(),
            text = "CIUDAD",
            color = Color.Gray,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start
        )
        Text(
            modifier = Modifier.padding(all = 2.dp)
                .fillMaxWidth(),
            text = "Bucaramanga, Colombia",
            fontSize = 17.sp,
            textAlign = TextAlign.Start
        )
    }

    }


