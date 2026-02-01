// Food Page
import { foodRepository } from '../data/repositories.js';
import { FoodLog } from '../data/models.js';
import { parseFoodText } from '../utils/food-parser.js';
import { formatTime } from '../utils/date.js';

export async function createFoodPage() {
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
    header.textContent = 'Food Log';

    // Input Section
    const inputCard = document.createElement('div');
    inputCard.className = 'card';
    inputCard.style.marginBottom = 'var(--space-6)';

    const inputLabel = document.createElement('label');
    inputLabel.style.cssText = `
    display: block;
    font-size: var(--font-size-sm);
    font-weight: var(--font-weight-medium);
    color: var(--color-text-secondary);
    margin-bottom: var(--space-2);
  `;
    inputLabel.textContent = 'What did you eat?';

    const foodInput = document.createElement('textarea');
    foodInput.className = 'textarea';
    foodInput.placeholder = 'e.g., 2 eggs, 1 banana, coffee';
    foodInput.style.marginBottom = 'var(--space-3)';

    const parseBtn = document.createElement('button');
    parseBtn.className = 'btn-primary';
    parseBtn.textContent = '🔍 Parse Food';
    parseBtn.style.cssText = 'width: 100%; margin-bottom: var(--space-3);';

    const manualEntry = document.createElement('div');
    manualEntry.className = 'hidden';
    manualEntry.style.cssText = `
    display: flex;
    flex-direction: column;
    gap: var(--space-3);
    padding-top: var(--space-3);
    border-top: 1px solid var(--color-outline);
  `;

    const manualTitle = document.createElement('div');
    manualTitle.style.cssText = `
    font-size: var(--font-size-sm);
    font-weight: var(--font-weight-medium);
    color: var(--color-text-secondary);
  `;
    manualTitle.textContent = 'Manual Entry';

    const macroInputs = document.createElement('div');
    macroInputs.style.cssText = 'display: grid; grid-template-columns: 1fr 1fr; gap: var(--space-3);';

    const caloriesInput = createNumberInput('Calories', 'calories-input');
    const proteinInput = createNumberInput('Protein (g)', 'protein-input');
    const carbsInput = createNumberInput('Carbs (g)', 'carbs-input');
    const fatInput = createNumberInput('Fat (g)', 'fat-input');

    macroInputs.appendChild(caloriesInput);
    macroInputs.appendChild(proteinInput);
    macroInputs.appendChild(carbsInput);
    macroInputs.appendChild(fatInput);

    const saveBtn = document.createElement('button');
    saveBtn.className = 'btn-primary';
    saveBtn.textContent = 'Save Food Log';
    saveBtn.style.width = '100%';

    manualEntry.appendChild(manualTitle);
    manualEntry.appendChild(macroInputs);
    manualEntry.appendChild(saveBtn);

    inputCard.appendChild(inputLabel);
    inputCard.appendChild(foodInput);
    inputCard.appendChild(parseBtn);
    inputCard.appendChild(manualEntry);

    // Parse button handler
    parseBtn.addEventListener('click', () => {
        const text = foodInput.value.trim();
        if (!text) return;

        const parsed = parseFoodText(text);
        if (parsed) {
            // Auto-fill manual inputs
            document.getElementById('calories-input').value = parsed.calories;
            document.getElementById('protein-input').value = parsed.protein;
            document.getElementById('carbs-input').value = parsed.carbs;
            document.getElementById('fat-input').value = parsed.fat;
            manualEntry.classList.remove('hidden');
        } else {
            // Show manual entry
            manualEntry.classList.remove('hidden');
            alert('Could not parse food. Please enter macros manually.');
        }
    });

    // Save button handler
    saveBtn.addEventListener('click', async () => {
        const calories = parseInt(document.getElementById('calories-input').value) || 0;
        const protein = parseInt(document.getElementById('protein-input').value) || 0;
        const carbs = parseInt(document.getElementById('carbs-input').value) || 0;
        const fat = parseInt(document.getElementById('fat-input').value) || 0;

        if (calories === 0) {
            alert('Please enter at least calories');
            return;
        }

        const foodLog = new FoodLog({
            rawText: foodInput.value.trim(),
            calories,
            protein,
            carbs,
            fat
        });

        await foodRepository.create(foodLog);

        // Reset form
        foodInput.value = '';
        document.getElementById('calories-input').value = '';
        document.getElementById('protein-input').value = '';
        document.getElementById('carbs-input').value = '';
        document.getElementById('fat-input').value = '';
        manualEntry.classList.add('hidden');

        // Refresh list
        await renderFoodLogs();
    });

    // Daily Summary
    const summaryCard = document.createElement('div');
    summaryCard.className = 'card card-glass';
    summaryCard.id = 'food-summary';
    summaryCard.style.marginBottom = 'var(--space-6)';

    // Food Logs List
    const logsTitle = document.createElement('h2');
    logsTitle.style.cssText = `
    font-size: var(--font-size-xl);
    font-weight: var(--font-weight-semibold);
    color: var(--color-text);
    margin-bottom: var(--space-4);
  `;
    logsTitle.textContent = "Today's Logs";

    const logsList = document.createElement('div');
    logsList.id = 'food-logs-list';

    // Render function
    const renderFoodLogs = async () => {
        const summary = await foodRepository.getDailySummary();

        // Update summary
        summaryCard.innerHTML = `
      <div style="font-size: var(--font-size-sm); font-weight: var(--font-weight-medium); color: var(--color-text-secondary); margin-bottom: var(--space-4);">Today's Nutrition</div>
      <div style="display: grid; grid-template-columns: 1fr 1fr; gap: var(--space-4);">
        <div>
          <div style="font-size: var(--font-size-2xl); font-weight: var(--font-weight-bold); color: var(--color-text);">${summary.totalCalories}</div>
          <div style="font-size: var(--font-size-xs); color: var(--color-text-tertiary);">Calories</div>
        </div>
        <div>
          <div style="font-size: var(--font-size-2xl); font-weight: var(--font-weight-bold); color: var(--color-text);">${summary.totalProtein}g</div>
          <div style="font-size: var(--font-size-xs); color: var(--color-text-tertiary);">Protein</div>
        </div>
        <div>
          <div style="font-size: var(--font-size-2xl); font-weight: var(--font-weight-bold); color: var(--color-text);">${summary.totalCarbs}g</div>
          <div style="font-size: var(--font-size-xs); color: var(--color-text-tertiary);">Carbs</div>
        </div>
        <div>
          <div style="font-size: var(--font-size-2xl); font-weight: var(--font-weight-bold); color: var(--color-text);">${summary.totalFat}g</div>
          <div style="font-size: var(--font-size-xs); color: var(--color-text-tertiary);">Fat</div>
        </div>
      </div>
    `;

        // Update logs list
        logsList.innerHTML = '';
        if (summary.logs.length === 0) {
            const emptyState = document.createElement('div');
            emptyState.className = 'empty-state';
            emptyState.innerHTML = `
        <div class="empty-icon">🍽️</div>
        <div class="empty-title">No food logged yet</div>
        <div class="empty-description">Start logging your meals above</div>
      `;
            logsList.appendChild(emptyState);
        } else {
            summary.logs.reverse().forEach(log => {
                const logItem = document.createElement('div');
                logItem.className = 'card';
                logItem.style.cssText = 'margin-bottom: var(--space-3);';
                logItem.innerHTML = `
          <div style="display: flex; justify-content: space-between; align-items: start; margin-bottom: var(--space-2);">
            <div style="font-weight: var(--font-weight-medium); color: var(--color-text);">${log.rawText}</div>
            <div style="font-size: var(--font-size-sm); color: var(--color-text-tertiary);">${formatTime(log.timestamp)}</div>
          </div>
          <div style="display: flex; gap: var(--space-4); font-size: var(--font-size-sm); color: var(--color-text-secondary);">
            <span>${log.calories} cal</span>
            <span>${log.protein}g P</span>
            <span>${log.carbs}g C</span>
            <span>${log.fat}g F</span>
          </div>
        `;
                logsList.appendChild(logItem);
            });
        }
    };

    await renderFoodLogs();

    // Assemble page
    page.appendChild(header);
    page.appendChild(inputCard);
    page.appendChild(summaryCard);
    page.appendChild(logsTitle);
    page.appendChild(logsList);

    return page;
}

function createNumberInput(label, id) {
    const container = document.createElement('div');

    const labelEl = document.createElement('label');
    labelEl.style.cssText = `
    display: block;
    font-size: var(--font-size-xs);
    color: var(--color-text-secondary);
    margin-bottom: var(--space-1);
  `;
    labelEl.textContent = label;

    const input = document.createElement('input');
    input.id = id;
    input.className = 'input';
    input.type = 'number';
    input.min = '0';
    input.placeholder = '0';

    container.appendChild(labelEl);
    container.appendChild(input);

    return container;
}
