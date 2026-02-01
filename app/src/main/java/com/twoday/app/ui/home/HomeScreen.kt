package com.twoday.app.ui.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.twoday.app.domain.model.MoodScore
import com.twoday.app.ui.components.*
import com.twoday.app.ui.theme.*

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(factory = HomeViewModel.Factory),
    onNavigateToFood: () -> Unit,
    onNavigateToWorkout: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    
    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            item {
                Column {
                    Text(
                        text = uiState.greeting,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = uiState.dateString,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            // Daily Intent
            item {
                OutlinedTextField(
                    value = uiState.dailyIntent,
                    onValueChange = viewModel::onDailyIntentChanged,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text(
                            "What's your intention for today?",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    )
                )
            }
            
            // Quick Log Buttons
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    QuickLogButton(
                        icon = if (uiState.todayMood != null) Icons.Filled.Mood else Icons.Outlined.Mood,
                        label = "Mood",
                        backgroundColor = when (uiState.todayMood?.score) {
                            MoodScore.GREAT -> MoodGreat
                            MoodScore.GOOD -> MoodGood
                            MoodScore.OKAY -> MoodOkay
                            MoodScore.LOW -> MoodLow
                            MoodScore.ROUGH -> MoodRough
                            null -> SecondaryLight
                        },
                        onClick = viewModel::showMoodDialog,
                        badge = uiState.todayMood?.score?.emoji
                    )
                    
                    QuickLogButton(
                        icon = Icons.Outlined.Restaurant,
                        label = "Food",
                        backgroundColor = TertiaryLight,
                        onClick = onNavigateToFood,
                        badge = if (uiState.caloriesToday > 0) "${uiState.caloriesToday}" else null
                    )
                    
                    QuickLogButton(
                        icon = Icons.Outlined.FitnessCenter,
                        label = "Workout",
                        backgroundColor = PrimaryLight,
                        onClick = onNavigateToWorkout,
                        badge = if (uiState.workoutsToday > 0) "${uiState.workoutsToday}" else null
                    )
                    
                    QuickLogButton(
                        icon = Icons.Outlined.AddTask,
                        label = "Task",
                        backgroundColor = SecondaryLight,
                        onClick = viewModel::showAddTaskDialog
                    )
                }
            }
            
            // Today's Tasks Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Today's Tasks",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    
                    if (uiState.tasks.isNotEmpty()) {
                        Text(
                            text = "${uiState.tasks.count { it.completed }}/${uiState.tasks.size}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            
            // Tasks
            if (uiState.tasks.isEmpty() && !uiState.isLoading) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(48.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "No tasks yet",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "Tap the Task button to add one",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(uiState.tasks, key = { it.id }) { task ->
                    TaskItem(
                        task = task,
                        onCheckedChange = { checked ->
                            if (checked) {
                                viewModel.onTaskCompleted(task.id)
                            } else {
                                viewModel.onTaskUncompleted(task.id)
                            }
                        }
                    )
                }
            }
            
            // Bottom spacing for navigation bar
            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
        
        // Loading indicator
        AnimatedVisibility(
            visible = uiState.isLoading,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.align(Alignment.Center)
        ) {
            CircularProgressIndicator()
        }
    }
    
    // Mood Dialog
    if (uiState.showMoodDialog) {
        MoodDialog(
            onMoodSelected = viewModel::onMoodSelected,
            onDismiss = viewModel::hideMoodDialog
        )
    }
    
    // Add Task Dialog
    if (uiState.showAddTaskDialog) {
        AddTaskDialog(
            onAddTask = viewModel::onAddTask,
            onDismiss = viewModel::hideAddTaskDialog
        )
    }
}
