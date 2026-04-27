package com.example.dolldressupapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dolldressupapp.ui.theme.DarkBlue
import com.example.dolldressupapp.ui.theme.DullBlue
import com.example.dolldressupapp.ui.theme.White
import com.example.dolldressupapp.viewmodel.DollDressUpViewModel

@Composable
fun CheckboxesList(
    vm: DollDressUpViewModel = viewModel(),
    modifier: Modifier = Modifier
){
    val labels = listOf("arms", "ears", "eyebrows", "eyes", "glasses", "hat", "mouth", "mustache", "nose", "shoes")

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.fillMaxWidth()
            .padding(30.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items(labels) { label ->
            val isChecked = when(label) {
                "arms" -> vm.state.showArms
                "ears" -> vm.state.showEars
                "eyebrows" -> vm.state.showEyebrows
                "eyes" -> vm.state.showEyes
                "glasses" -> vm.state.showGlasses
                "hat" -> vm.state.showHat
                "mouth" -> vm.state.showMouth
                "mustache" -> vm.state.showMustache
                "nose" -> vm.state.showNose
                "shoes" -> vm.state.showShoes
                else -> false
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .background(
                        color = DullBlue,
                        shape = RoundedCornerShape(
                            topStart = 10.dp,
                            topEnd = 10.dp,
                            bottomEnd = 10.dp,
                            bottomStart = 10.dp
                        )
                    )
            ) {
                Checkbox(
                    checked = isChecked,
                    onCheckedChange = { vm.onPartToggle(label, it) },
                    colors = CheckboxDefaults.colors(
                        checkedColor = DullBlue,
                        uncheckedColor = DarkBlue,
                        checkmarkColor = White
                    )
                )
                Text(text = label,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = White)
            }
        }
    }
}

@Preview(showBackground = false)
@Composable
private fun CheckboxesListPreview() {
    CheckboxesList()
}