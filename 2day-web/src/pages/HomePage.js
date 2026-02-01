// Home Page
import { getGreeting, formatDate, getTodayDateString } from '../utils/date.js';
import { taskRepository, moodRepository, foodRepository, workoutRepository, dailyIntentRepository } from '../data/repositories.js';
import { Task, Mood, MoodScore } from '../data/models.js';
import { createQuickLogButton } from '../components/QuickLogButton.js';
import { createTaskItem } from '../components/TaskItem.js';
import { createMoodDialog } from '../components/MoodDialog.js';
import { createAddTaskDialog } from '../components/AddTaskDialog.js';

export async function createHomePage() {
    const page = document.createElement('div');
    page.className = 'page';

    // Header
    const header = document.createElement('div');
    header.style.marginBottom = 'var(--space-6)';

    const greeting = document.createElement('h1');
    greeting.style.cssText = `
    font-size: var(--font-size-3xl);
    font-weight: var(--font-weight-semibold);
    color: var(--color-text);
    margin-bottom: var(--space-1);
  `;
    greeting.textContent = getGreeting();

    const date = document.createElement('p');
    date.style.cssText = `
    font-size: var(--font-size-base);
    color: var(--color-text-secondary);
  `;
    date.textContent = formatDate();

    header.appendChild(greeting);
    header.appendChild(date);

    // Daily Intent
    const intentContainer = document.createElement('div');
    intentContainer.style.marginBottom = 'var(--space-6)';

    const intentInput = document.createElement('input');
    intentInput.className = 'input';
    intentInput.type = 'text';
    intentInput.placeholder = "What's your intention for today?";

    // Load saved intent
    const todayDate = getTodayDateString();
    const savedIntent = await dailyIntentRepository.get(todayDate);
    intentInput.value = savedIntent;

    // Auto-save on change
    let saveTimeout;
    intentInput.addEventListener('input', () => {
        clearTimeout(saveTimeout);
        saveTimeout = setTimeout(async () => {
            await dailyIntentRepository.save(todayDate, intentInput.value);
        }, 500);
    });

    intentContainer.appendChild(intentInput);

    // Quick Log Buttons
    const quickLogContainer = document.createElement('div');
    quickLogContainer.style.cssText = `
    display: flex;
    gap: var(--space-3);
    margin-bottom: var(--space-6);
  `;

    // Load today's data for badges
    const todayMood = await moodRepository.getTodayMood();
    const todayFood = await foodRepository.getDailySummary();
    const todayWorkouts = await workoutRepository.getTodayWorkouts();

    const getMoodColor = (mood) => {
        if (!mood) return 'var(--color-secondary-bg)';
        const colors = {
            5: 'var(--mood-great-bg)',
            4: 'var(--mood-good-bg)',
            3: 'var(--mood-okay-bg)',
            2: 'var(--mood-low-bg)',
            1: 'var(--mood-rough-bg)'
        };
        return colors[mood.score.value] || 'var(--color-secondary-bg)';
    };

    const moodBtn = createQuickLogButton({
        icon: todayMood ? '😊' : '😐',
        label: 'Mood',
        backgroundColor: getMoodColor(todayMood),
        badge: todayMood?.score.emoji,
        onClick: () => showMoodDialog()
    });

    const foodBtn = createQuickLogButton({
        icon: '🍽️',
        label: 'Food',
        backgroundColor: 'var(--color-tertiary-bg)',
        badge: todayFood.totalCalories > 0 ? todayFood.totalCalories.toString() : null,
        onClick: () => window.location.hash = '#/food'
    });

    const workoutBtn = createQuickLogButton({
        icon: '💪',
        label: 'Workout',
        backgroundColor: 'var(--color-primary-bg)',
        badge: todayWorkouts.length > 0 ? todayWorkouts.length.toString() : null,
        onClick: () => window.location.hash = '#/workout'
    });

    const taskBtn = createQuickLogButton({
        icon: '✓',
        label: 'Task',
        backgroundColor: 'var(--color-secondary-bg)',
        onClick: () => showAddTaskDialog()
    });

    quickLogContainer.appendChild(moodBtn);
    quickLogContainer.appendChild(foodBtn);
    quickLogContainer.appendChild(workoutBtn);
    quickLogContainer.appendChild(taskBtn);

    // Tasks Section
    const tasksHeader = document.createElement('div');
    tasksHeader.style.cssText = `
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: var(--space-4);
  `;

    const tasksTitle = document.createElement('h2');
    tasksTitle.style.cssText = `
    font-size: var(--font-size-xl);
    font-weight: var(--font-weight-semibold);
    color: var(--color-text);
  `;
    tasksTitle.textContent = "Today's Tasks";

    const tasksCount = document.createElement('span');
    tasksCount.style.cssText = `
    font-size: var(--font-size-base);
    color: var(--color-text-secondary);
  `;

    tasksHeader.appendChild(tasksTitle);
    tasksHeader.appendChild(tasksCount);

    // Tasks List
    const tasksList = document.createElement('div');
    tasksList.id = 'tasks-list';

    // Load and render tasks
    const renderTasks = async () => {
        const tasks = await taskRepository.getTodayTasks();
        tasksList.innerHTML = '';

        const completedCount = tasks.filter(t => t.completed).length;
        tasksCount.textContent = tasks.length > 0 ? `${completedCount}/${tasks.length}` : '';

        if (tasks.length === 0) {
            const emptyState = document.createElement('div');
            emptyState.className = 'card';
            emptyState.style.cssText = `
        text-align: center;
        padding: var(--space-12) var(--space-6);
        background: var(--color-surface-variant);
      `;
            emptyState.innerHTML = `
        <div style="font-size: 48px; margin-bottom: var(--space-4); opacity: 0.5;">✓</div>
        <div style="font-size: var(--font-size-lg); font-weight: var(--font-weight-medium); color: var(--color-text-secondary); margin-bottom: var(--space-2);">No tasks yet</div>
        <div style="font-size: var(--font-size-sm); color: var(--color-text-tertiary);">Tap the Task button to add one</div>
      `;
            tasksList.appendChild(emptyState);
        } else {
            tasks.forEach(task => {
                const taskItem = createTaskItem(task, async (completed) => {
                    task.completed = completed;
                    task.completedAt = completed ? Date.now() : null;
                    await taskRepository.update(task);
                    renderTasks();
                });
                tasksList.appendChild(taskItem);
            });
        }
    };

    await renderTasks();

    // Dialog handlers
    const showMoodDialog = () => {
        const dialog = createMoodDialog(async (moodScore) => {
            const mood = new Mood({ score: moodScore });
            await moodRepository.create(mood);
            // Refresh page to update mood button
            window.location.reload();
        }, () => {
            dialog.remove();
        });
        document.body.appendChild(dialog);
    };

    const showAddTaskDialog = () => {
        const dialog = createAddTaskDialog(async (taskData) => {
            const task = new Task(taskData);
            await taskRepository.create(task);
            renderTasks();
        }, () => {
            dialog.remove();
        });
        document.body.appendChild(dialog);
    };

    // Assemble page
    page.appendChild(header);
    page.appendChild(intentContainer);
    page.appendChild(quickLogContainer);
    page.appendChild(tasksHeader);
    page.appendChild(tasksList);

    return page;
}
