// Workout Page
import { workoutRepository } from '../data/repositories.js';
import { Workout, WorkoutType } from '../data/models.js';
import { formatTime } from '../utils/date.js';

export async function createWorkoutPage() {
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
    header.textContent = 'Workout Log';

    // Input Section
    const inputCard = document.createElement('div');
    inputCard.className = 'card';
    inputCard.style.marginBottom = 'var(--space-6)';

    // Workout Type Selector
    const typeLabel = document.createElement('label');
    typeLabel.style.cssText = `
    display: block;
    font-size: var(--font-size-sm);
    font-weight: var(--font-weight-medium);
    color: var(--color-text-secondary);
    margin-bottom: var(--space-2);
  `;
    typeLabel.textContent = 'Workout Type';

    const typeContainer = document.createElement('div');
    typeContainer.style.cssText = `
    display: flex;
    gap: var(--space-2);
    margin-bottom: var(--space-4);
  `;

    let selectedType = WorkoutType.STRENGTH;

    const strengthBtn = document.createElement('button');
    strengthBtn.className = 'btn-primary';
    strengthBtn.style.flex = '1';
    strengthBtn.innerHTML = `${WorkoutType.STRENGTH.emoji} ${WorkoutType.STRENGTH.displayName}`;

    const cardioBtn = document.createElement('button');
    cardioBtn.className = 'btn-secondary';
    cardioBtn.style.flex = '1';
    cardioBtn.innerHTML = `${WorkoutType.CARDIO.emoji} ${WorkoutType.CARDIO.displayName}`;

    const updateTypeButtons = () => {
        if (selectedType === WorkoutType.STRENGTH) {
            strengthBtn.className = 'btn-primary';
            cardioBtn.className = 'btn-secondary';
            strengthFields.classList.remove('hidden');
            cardioFields.classList.add('hidden');
        } else {
            strengthBtn.className = 'btn-secondary';
            cardioBtn.className = 'btn-primary';
            strengthFields.classList.add('hidden');
            cardioFields.classList.remove('hidden');
        }
    };

    strengthBtn.addEventListener('click', (e) => {
        e.preventDefault();
        selectedType = WorkoutType.STRENGTH;
        updateTypeButtons();
    });

    cardioBtn.addEventListener('click', (e) => {
        e.preventDefault();
        selectedType = WorkoutType.CARDIO;
        updateTypeButtons();
    });

    typeContainer.appendChild(strengthBtn);
    typeContainer.appendChild(cardioBtn);

    // Name Input
    const nameInput = document.createElement('input');
    nameInput.className = 'input';
    nameInput.type = 'text';
    nameInput.placeholder = 'Workout name (optional)';
    nameInput.style.marginBottom = 'var(--space-3)';

    // Strength Fields
    const strengthFields = document.createElement('div');
    strengthFields.style.cssText = `
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: var(--space-3);
    margin-bottom: var(--space-3);
  `;

    const setsInput = createNumberInput('Sets', 'sets-input');
    const repsInput = createNumberInput('Reps', 'reps-input');
    strengthFields.appendChild(setsInput);
    strengthFields.appendChild(repsInput);

    // Cardio Fields
    const cardioFields = document.createElement('div');
    cardioFields.className = 'hidden';
    cardioFields.style.marginBottom = 'var(--space-3)';

    const durationInput = createNumberInput('Duration (minutes)', 'duration-input');
    cardioFields.appendChild(durationInput);

    // Notes
    const notesInput = document.createElement('textarea');
    notesInput.className = 'textarea';
    notesInput.placeholder = 'Notes (optional)';
    notesInput.style.cssText = 'min-height: 80px; margin-bottom: var(--space-3);';

    // Save Button
    const saveBtn = document.createElement('button');
    saveBtn.className = 'btn-primary';
    saveBtn.textContent = 'Log Workout';
    saveBtn.style.width = '100%';

    saveBtn.addEventListener('click', async () => {
        const workoutData = {
            type: selectedType,
            name: nameInput.value.trim()
        };

        if (selectedType === WorkoutType.STRENGTH) {
            const sets = parseInt(document.getElementById('sets-input').value);
            const reps = parseInt(document.getElementById('reps-input').value);
            if (!sets || !reps) {
                alert('Please enter sets and reps');
                return;
            }
            workoutData.sets = sets;
            workoutData.reps = reps;
        } else {
            const duration = parseInt(document.getElementById('duration-input').value);
            if (!duration) {
                alert('Please enter duration');
                return;
            }
            workoutData.durationMinutes = duration;
        }

        workoutData.notes = notesInput.value.trim();

        const workout = new Workout(workoutData);
        await workoutRepository.create(workout);

        // Reset form
        nameInput.value = '';
        document.getElementById('sets-input').value = '';
        document.getElementById('reps-input').value = '';
        document.getElementById('duration-input').value = '';
        notesInput.value = '';

        // Refresh list
        await renderWorkouts();
    });

    inputCard.appendChild(typeLabel);
    inputCard.appendChild(typeContainer);
    inputCard.appendChild(nameInput);
    inputCard.appendChild(strengthFields);
    inputCard.appendChild(cardioFields);
    inputCard.appendChild(notesInput);
    inputCard.appendChild(saveBtn);

    // Workouts List
    const logsTitle = document.createElement('h2');
    logsTitle.style.cssText = `
    font-size: var(--font-size-xl);
    font-weight: var(--font-weight-semibold);
    color: var(--color-text);
    margin-bottom: var(--space-4);
  `;
    logsTitle.textContent = "Today's Workouts";

    const workoutsList = document.createElement('div');
    workoutsList.id = 'workouts-list';

    // Render function
    const renderWorkouts = async () => {
        const workouts = await workoutRepository.getTodayWorkouts();

        workoutsList.innerHTML = '';
        if (workouts.length === 0) {
            const emptyState = document.createElement('div');
            emptyState.className = 'empty-state';
            emptyState.innerHTML = `
        <div class="empty-icon">💪</div>
        <div class="empty-title">No workouts yet</div>
        <div class="empty-description">Log your first workout above</div>
      `;
            workoutsList.appendChild(emptyState);
        } else {
            workouts.reverse().forEach(workout => {
                const workoutItem = document.createElement('div');
                workoutItem.className = 'card';
                workoutItem.style.cssText = 'margin-bottom: var(--space-3);';

                const details = [];
                if (workout.type === WorkoutType.STRENGTH) {
                    details.push(`${workout.sets} sets × ${workout.reps} reps`);
                } else {
                    details.push(`${workout.durationMinutes} minutes`);
                }

                workoutItem.innerHTML = `
          <div style="display: flex; justify-content: space-between; align-items: start; margin-bottom: var(--space-2);">
            <div>
              <div style="font-weight: var(--font-weight-medium); color: var(--color-text); margin-bottom: var(--space-1);">
                ${workout.type.emoji} ${workout.name || workout.type.displayName}
              </div>
              <div style="font-size: var(--font-size-sm); color: var(--color-text-secondary);">
                ${details.join(' • ')}
              </div>
            </div>
            <div style="font-size: var(--font-size-sm); color: var(--color-text-tertiary);">${formatTime(workout.timestamp)}</div>
          </div>
          ${workout.notes ? `<div style="font-size: var(--font-size-sm); color: var(--color-text-secondary); padding-top: var(--space-2); border-top: 1px solid var(--color-outline);">${workout.notes}</div>` : ''}
        `;
                workoutsList.appendChild(workoutItem);
            });
        }
    };

    await renderWorkouts();

    // Assemble page
    page.appendChild(header);
    page.appendChild(inputCard);
    page.appendChild(logsTitle);
    page.appendChild(workoutsList);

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
