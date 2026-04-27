package com.example.dolldressupapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dolldressupapp.R
import com.example.dolldressupapp.viewmodel.DollDressUpViewModel

@Composable
fun DollDressUpDisplay(vm: DollDressUpViewModel = viewModel(),
                       modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.size(400.dp)
        ){
        Image(
            painter = painterResource(id = R.drawable.body),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize()
        )

        if (vm.state.showArms) ImagePart(R.drawable.arms)
        if (vm.state.showEars) ImagePart(R.drawable.ears)
        if (vm.state.showEyebrows) ImagePart(R.drawable.eyebrows)
        if (vm.state.showEyes) ImagePart(R.drawable.eyes)
        if (vm.state.showGlasses) ImagePart(R.drawable.glasses)
        if (vm.state.showHat) ImagePart(R.drawable.hat)
        if (vm.state.showMouth) ImagePart(R.drawable.mouth)
        if (vm.state.showMustache) ImagePart(R.drawable.mustache)
        if (vm.state.showNose) ImagePart(R.drawable.nose)
        if (vm.state.showShoes) ImagePart(R.drawable.shoes)
    }
}

@Composable
fun ImagePart(resourceId: Int) {
    Image(
        painter = painterResource(id = resourceId),
        contentDescription = null,
        contentScale = ContentScale.Fit,
        modifier = Modifier.fillMaxSize()
    )
}

@Preview(showBackground = false)
@Composable
private fun DollDressUpDisplayPreview() {
    DollDressUpDisplay()
}