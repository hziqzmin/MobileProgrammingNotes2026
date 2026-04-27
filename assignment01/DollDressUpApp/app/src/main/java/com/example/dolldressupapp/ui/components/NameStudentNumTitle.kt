package com.example.dolldressupapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dolldressupapp.ui.theme.DullBlue
import com.example.dolldressupapp.ui.theme.White

@Composable
fun NameStudentNumTitle(modifier: Modifier = Modifier){
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = DullBlue,
                shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)
            ),
        horizontalArrangement = Arrangement.Center
    ) {
        Text(modifier = modifier.padding(start= 0.dp, top = 30.dp, end= 0.dp, bottom= 20.dp),
            text = "👨‍💻 하지크 (202414525)",
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Serif,
            color = White
        )
    }
}

@Preview(showBackground = false)
@Composable
private fun NameStudentNumTitlePreview() {
    NameStudentNumTitle()
}
