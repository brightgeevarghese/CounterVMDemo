package com.bright.counterdemo

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CounterScreenViewModel: ViewModel() {
    private var _counter: MutableStateFlow<CounterUIState> = MutableStateFlow(CounterUIState(isLoading = false))
    val counter: StateFlow<CounterUIState> = _counter.asStateFlow()

    var increment = {
        _counter.value = _counter.value.copy(
            counter = _counter.value.counter + 1,
            errorMessage = null
        )
    }

    var decrement = {
        if (_counter.value.counter == 0) {
            _counter.value = _counter.value.copy(
                errorMessage = "Counter cannot be less than 0"
            )
        } else {
            _counter.value = _counter.value.copy(
                counter = _counter.value.counter - 1
            )
        }
    }
}