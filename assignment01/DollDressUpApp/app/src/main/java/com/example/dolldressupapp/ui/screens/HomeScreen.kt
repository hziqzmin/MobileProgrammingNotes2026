package com.example.dolldressupapp.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.dolldressupapp.ui.components.CheckboxesList
import com.example.dolldressupapp.ui.components.DollDressUpDisplay
import com.example.dolldressupapp.ui.components.NameStudentNumTitle
import com.example.dolldressupapp.ui.theme.PaleBlue


@Composable
fun HomeScreen(modifier: Modifier = Modifier){

    val orientation = LocalConfiguration.current.orientation
    Column(
        modifier = modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .background(color = PaleBlue),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        NameStudentNumTitle()
        if (orientation == Configuration.ORIENTATION_PORTRAIT) {
            Spacer(modifier = Modifier.height(20.dp))
            DollDressUpDisplay(
                modifier = Modifier
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(20.dp))
            CheckboxesList()
        } else {
            Row(modifier = Modifier.fillMaxSize()){
                DollDressUpDisplay()
                CheckboxesList()
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    HomeScreen()
}