package fr.m2.pokequiz.ui
 
 import androidx.compose.foundation.clickable
 import androidx.compose.foundation.layout.Arrangement
 import androidx.compose.foundation.layout.Column
 import androidx.compose.material3.Switch
 import androidx.compose.material3.Text
 import androidx.compose.material3.TextButton
 import androidx.compose.runtime.Composable
 import fr.m2.pokequiz.resources.home_question_count
 import fr.m2.pokequizz.domain.UserPrefsRepository.Companion.QUESTION_COUNT_OPTIONS
 import androidx.compose.material3.FilterChip
 import androidx.compose.ui.Alignment
 import androidx.compose.ui.Modifier

 fun HomeScreen(
             style = MaterialTheme.typography.displayMedium,
             color = MaterialTheme.colorScheme.primary,
             modifier = Modifier.semantics { heading() },
         )
         Text(
            fun HomeScreen(
             Text(stringResource(Res.string.home_quiz))
         }
         
          Row(
             modifier = Modifier
                 .widthIn(min = 240.dp)
               .toggleable(
                    value = silhouette,
                    onValueChange = onSilhouetteChange,
                    role = Role.Switch,
                )
                .padding(vertical = 4.dp)
                 .testTag("home_silhouette"),
             verticalAlignment = Alignment.CenterVertically,
             horizontalArrangement = Arrangement.spacedBy(12.dp),
         ) {
            Switch(
               checked = silhouette,
                onCheckedChange = null,
            )
             Text(stringResource(Res.string.home_silhouette))
         }
        fun HomeScreen(
             Text(stringResource(Res.string.home_pokedex))
         }
        TextButton(onClick = onLeaderboard, modifier = Modifier.widthIn(min = 240.dp)) {
            Text(stringResource(Res.string.home_leaderboard))
        }
     }
 }