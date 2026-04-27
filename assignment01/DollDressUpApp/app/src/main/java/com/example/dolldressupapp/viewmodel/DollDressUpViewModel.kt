package com.example.dolldressupapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.dolldressupapp.data.model.DollDressUpState

class DollDressUpViewModel : ViewModel() {
    var state by mutableStateOf(DollDressUpState())
        private set

    fun onPartToggle(part: String, isVisible: Boolean) {
        state = when (part) {
            "arms" -> state.copy(showArms = isVisible)
            "ears" -> state.copy(showEars = isVisible)
            "eyebrows" -> state.copy(showEyebrows = isVisible)
            "eyes" -> state.copy(showEyes = isVisible)
            "glasses" -> state.copy(showGlasses = isVisible)
            "hat" -> state.copy(showHat = isVisible)
            "mouth" -> state.copy(showMouth = isVisible)
            "mustache" -> state.copy(showMustache = isVisible)
            "nose" -> state.copy(showNose = isVisible)
            "shoes" -> state.copy(showShoes = isVisible)
            else -> state
        }
    }
}