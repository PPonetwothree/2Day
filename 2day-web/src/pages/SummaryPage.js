// Summary/Insights Page
import { taskRepository, moodRepository, foodRepository, workoutRepository } from '../data/repositories.js';
import { getStartOfWeek } from '../utils/date.js';
import { MoodScore } from '../data/models.js';
import { createStatCard } from '../components/StatCard.js';

export async function createSummaryPage() {
    const page = document.createElement('div');
    page.className = 'page';

    // Header
    const header = document.createElement('h1');
    header.style.cssText = `
    font-size: var(--font-size-3xl);
    font-weight: var(--font-weight-semibold);
    color: var(--color-text);
    margin-bottom: var(--space-6);
  `;
    header.textContent = 'Weekly Insights';

    // Calculate weekly stats
    const startOfWeek = getStartOfWeek();
    const now = Date.now();

    const tasksCompleted = await taskRepository.getCompletedCount(startOfWeek, now);
    const workoutCount = await workoutRepository.getWeeklyCount();
    const weeklyMoods = await moodRepository.getWeeklyMoods();
    const averageCalories = await foodRepository.getWeeklyAverage();

    const averageMood = weeklyMoods.length > 0
        ? weeklyMoods.reduce((sum, m) => sum + m.score.value, 0) / weeklyMoods.length
        : null;

    // Stats Grid
    const statsGrid = document.createElement('div');
    statsGrid.style.cssText = `
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: var(--space-3);
    margin-bottom: var(--space-6);
  `;

    const tasksCard = createStatCard({
        title: 'Tasks Done',
        value: tasksCompleted.toString(),
        icon: '✓'
    });

    const workoutsCard = createStatCard({
        title: 'Workouts',
        value: workoutCount.toString(),
        icon: '💪'
    });

    const moodCard = createStatCard({
        title: 'Avg Mood',
        value: averageMood ? MoodScore.fromValue(Math.round(averageMood)).emoji : '—',
        subtitle: averageMood ? `${averageMood.toFixed(1)} / 5` : null,
        icon: '😊'
    });

    const caloriesCard = createStatCard({
        title: 'Avg Calories',
        value: averageCalories > 0 ? Math.round(averageCalories).toString() : '—',
        subtitle: averageCalories > 0 ? 'per day' : null,
        icon: '🔥'
    });

    statsGrid.appendChild(tasksCard);
    statsGrid.appendChild(workoutsCard);
    statsGrid.appendChild(moodCard);
    statsGrid.appendChild(caloriesCard);

    // Mood Trend
    if (weeklyMoods.length > 0) {
        const moodCard = document.createElement('div');
        moodCard.className = 'card';
        moodCard.style.marginBottom = 'var(--space-6)';

        const moodTitle = document.createElement('h3');
        moodTitle.style.cssText = `
      font-size: var(--font-size-lg);
      font-weight: var(--font-weight-semibold);
      color: var(--color-text);
      margin-bottom: var(--space-4);
    `;
        moodTitle.textContent = 'Mood This Week';

        const moodDots = document.createElement('div');
        moodDots.style.cssText = `
      display: flex;
      gap: var(--space-3);
      overflow-x: auto;
      padding-bottom: var(--space-2);
    `;

        weeklyMoods.reverse().forEach(mood => {
            const dot = document.createElement('div');
            dot.style.cssText = `
        display: flex;
        flex-direction: column;
        align-items: center;
        gap: var(--space-2);
      `;

            const getMoodColor = (score) => {
                const colors = {
                    5: 'var(--mood-great-bg)',
                    4: 'var(--mood-good-bg)',
                    3: 'var(--mood-okay-bg)',
                    2: 'var(--mood-low-bg)',
                    1: 'var(--mood-rough-bg)'
                };
                return colors[score] || 'var(--color-surface-variant)';
            };

            const circle = document.createElement('div');
            circle.style.cssText = `
        width: 48px;
        height: 48px;
        border-radius: 50%;
        background: ${getMoodColor(mood.score.value)};
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 24px;
      `;
            circle.textContent = mood.score.emoji;

            dot.appendChild(circle);
            moodDots.appendChild(dot);
        });

        moodCard.appendChild(moodTitle);
        moodCard.appendChild(moodDots);
        page.appendChild(header);
        page.appendChild(statsGrid);
        page.appendChild(moodCard);
    } else {
        page.appendChild(header);
        page.appendChild(statsGrid);
    }

    // Reflection Card
    const reflectionCard = document.createElement('div');
    reflectionCard.className = 'card';
    reflectionCard.style.cssText = `
    background: var(--color-secondary-bg);
    border: 1px solid var(--color-secondary);
  `;

    const reflectionHeader = document.createElement('div');
    reflectionHeader.style.cssText = `
    display: flex;
    align-items: center;
    gap: var(--space-2);
    margin-bottom: var(--space-3);
  `;

    const reflectionIcon = document.createElement('span');
    reflectionIcon.textContent = '✨';
    reflectionIcon.style.fontSize = '20px';

    const reflectionTitle = document.createElement('h3');
    reflectionTitle.style.cssText = `
    font-size: var(--font-size-lg);
    font-weight: var(--font-weight-semibold);
    color: var(--color-text);
  `;
    reflectionTitle.textContent = 'Reflection';

    reflectionHeader.appendChild(reflectionIcon);
    reflectionHeader.appendChild(reflectionTitle);

    const reflectionText = document.createElement('p');
    reflectionText.style.cssText = `
    font-size: var(--font-size-base);
    color: var(--color-text);
    line-height: var(--line-height-relaxed);
  `;

    // Generate reflection based on stats
    let reflection = '';
    if (tasksCompleted > 0 && workoutCount > 0) {
        reflection = `Great week! You completed ${tasksCompleted} task${tasksCompleted > 1 ? 's' : ''} and logged ${workoutCount} workout${workoutCount > 1 ? 's' : ''}. Keep up the momentum! 🎉`;
    } else if (tasksCompleted > 0) {
        reflection = `You completed ${tasksCompleted} task${tasksCompleted > 1 ? 's' : ''} this week. Consider adding some workouts to your routine for a balanced lifestyle. 💪`;
    } else if (workoutCount > 0) {
        reflection = `You logged ${workoutCount} workout${workoutCount > 1 ? 's' : ''} this week! Don't forget to track your daily tasks too. ✓`;
    } else {
        reflection = "It's a fresh start! Begin tracking your tasks, mood, food, and workouts to see your progress over time. 🌟";
    }

    reflectionText.textContent = reflection;

    reflectionCard.appendChild(reflectionHeader);
    reflectionCard.appendChild(reflectionText);
    page.appendChild(reflectionCard);

    return page;
}
