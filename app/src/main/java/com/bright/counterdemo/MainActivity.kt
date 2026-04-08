package com.bright.counterdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bright.counterdemo.ui.theme.CounterDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CounterDemoTheme {
                CounterScreen()
            }
        }
    }
}

@Composable
fun CounterScreen(
    modifier: Modifier = Modifier,
    counterScreenViewModel: CounterScreenViewModel = viewModel()
) {
    Scaffold(modifier = modifier) { innerPadding ->
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val countState: State<CounterUIState> = counterScreenViewModel.counter.collectAsState()

            when {
                countState.value.isLoading -> {
                    Text(
                        text = "Loading..."
                    )
                }
                countState.value.errorMessage != null -> {
                    Text(
                        text = "${countState.value.errorMessage}"
                    )
                }
                else -> {
                    Text(
                        text = "${countState.value.counter}",
                        style = MaterialTheme.typography.displayLarge
                    )
                }
            }

            Row(
                horizontalArrangement = Arrangement.SpaceAround,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Button(
                    onClick = {
                        counterScreenViewModel.decrement()
                    },
                ) {
                    Text(text = "Decrement")
                }
                Button(
                    onClick = {
                        counterScreenViewModel.increment()
                    }
                ) {
                    Text(text = "Increment")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CounterDemoTheme {
        CounterScreen()
    }
}
