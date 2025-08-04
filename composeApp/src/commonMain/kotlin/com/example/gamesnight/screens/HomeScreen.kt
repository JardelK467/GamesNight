package com.example.gamesnight.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import gamesnight.composeapp.generated.resources.Res
import gamesnight.composeapp.generated.resources.hr_background_full
import gamesnight.composeapp.generated.resources.hr_logo
import gamesnight.composeapp.generated.resources.hr_title
import gamesnight.composeapp.generated.resources.join_game
import gamesnight.composeapp.generated.resources.start_game
import org.jetbrains.compose.resources.InternalResourceApi
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(InternalResourceApi::class)
@Composable
fun HomeScreen(paddings: PaddingValues) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddings)
            .paint(
                painterResource(Res.drawable.hr_background_full),
                contentScale = ContentScale.Crop,
                alignment = Alignment.Center
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(Res.drawable.hr_title), // Replace with your title image resource
                contentDescription = "HiddenRole Game Title",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                contentScale = ContentScale.FillWidth
            )

            Spacer(modifier = Modifier.height(16.dp))

            Image(
                painter = painterResource(Res.drawable.hr_logo),
                contentDescription = "Game Logo",
                modifier = Modifier.size(80.dp) // Adjust size as needed
            )

            Spacer(modifier = Modifier.height(48.dp))

            ButtonContainer()
        }
    }
}

@Composable
fun ButtonContainer() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth(0.65f)
        ) {
            Text(
                text = stringResource(Res.string.start_game),
                style = MaterialTheme.typography.labelLarge
            )
        }

        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth(0.65f)
        ) {
            Text(
                text = stringResource(Res.string.join_game),
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

@Composable
@Preview
fun HomeScreenPreview() {
    HomeScreen(
        paddings = PaddingValues(16.dp)
    )
}