package com.example.tpfinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Challenge(
    val title: String,
    val category: String,
    val location: String,
    val notes: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppalachiaDailyHelperApp()
        }
    }
}

@Composable
fun AppalachiaDailyHelperApp() {
    val challenges = listOf(
        Challenge(
            title = "Kill a Deathclaw",
            category = "Daily",
            location = "Deathclaw Island",
            notes = "Fast travel nearby and check the island. Server hop if needed."
        ),
        Challenge(
            title = "Collect Brain Fungus",
            category = "Daily",
            location = "Wendigo Cave",
            notes = "Good spot for Brain Fungus. Bring a light source."
        ),
        Challenge(
            title = "Find a Bobblehead",
            category = "Weekly",
            location = "Various marked locations",
            notes = "Use a Mappalachia screenshot showing bobblehead spawn points."
        )
    )

    var selectedChallenge by remember { mutableStateOf<Challenge?>(null) }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize()
        ) {
            if (selectedChallenge == null) {
                ChallengeList(
                    challenges = challenges,
                    onChallengeClick = { selectedChallenge = it }
                )
            } else {
                ChallengeDetail(
                    challenge = selectedChallenge!!,
                    onBackClick = { selectedChallenge = null }
                )
            }
        }
    }
}

@Composable
fun ChallengeList(
    challenges: List<Challenge>,
    onChallengeClick: (Challenge) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Appalachia Daily Helper",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(challenges) { challenge ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    onClick = { onChallengeClick(challenge) }
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = challenge.title,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = "${challenge.category} • ${challenge.location}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ChallengeDetail(
    challenge: Challenge,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Button(onClick = onBackClick) {
            Text("Back")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = challenge.title,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Category: ${challenge.category}",
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = "Location: ${challenge.location}",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Notes:",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = challenge.notes,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}