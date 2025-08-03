package com.example.gamesnight.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.InternalResourceApi
import org.jetbrains.compose.resources.ResourceItem
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(InternalResourceApi::class)
@Composable
fun HomeScreen(paddings: PaddingValues) {
    Column(
        modifier = Modifier.fillMaxSize().background(White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Home Screen", modifier = Modifier.padding(paddings))
        Image(
            painter = painterResource(
                resource = DrawableResource(
                    "drawable.osg_logo",
                    items = setOf(
                        ResourceItem(
                            qualifiers = setOf(),
                            path = "android:drawable/osg_logo",
                            offset = 0L,
                            size = 0L
                        )
                    )
                )
            ),
            contentDescription = "Logo",
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Button(
            onClick = {  },
            modifier = Modifier.padding(top = 16.dp),
            content = { Text(text = "Start Game") }
        )
    }
}
@Composable
@Preview()
fun HomeScreenPreview() {
    HomeScreen(
        paddings = PaddingValues(
            start = 16.dp,
            top = 16.dp,
            end = 16.dp,
            bottom = 16.dp
        )
    )
}