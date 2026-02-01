// Add Task Dialog Component
import { Priority } from '../data/models.js';

export function createAddTaskDialog(onAddTask, onDismiss) {
    const backdrop = document.createElement('div');
    backdrop.className = 'modal-backdrop';

    const modal = document.createElement('div');
    modal.className = 'modal';

    // Header
    const header = document.createElement('div');
    header.className = 'modal-header';

    const title = document.createElement('h3');
    title.className = 'modal-title';
    title.textContent = 'Add Task';

    const closeBtn = document.createElement('button');
    closeBtn.className = 'modal-close';
    closeBtn.innerHTML = '✕';
    closeBtn.addEventListener('click', onDismiss);

    header.appendChild(title);
    header.appendChild(closeBtn);

    // Body - Form
    const body = document.createElement('div');
    body.className = 'modal-body';
    body.style.cssText = `
    display: flex;
    flex-direction: column;
    gap: var(--space-4);
  `;

    // Title input
    const titleInput = document.createElement('input');
    titleInput.className = 'input';
    titleInput.type = 'text';
    titleInput.placeholder = 'Task title';
    titleInput.required = true;

    // Description textarea
    const descriptionInput = document.createElement('textarea');
    descriptionInput.className = 'textarea';
    descriptionInput.placeholder = 'Description (optional)';
    descriptionInput.style.minHeight = '80px';

    // Priority selector
    const priorityLabel = document.createElement('label');
    priorityLabel.style.cssText = `
    font-size: var(--font-size-sm);
    font-weight: var(--font-weight-medium);
    color: var(--color-text-secondary);
  `;
    priorityLabel.textContent = 'Priority';

    const priorityContainer = document.createElement('div');
    priorityContainer.style.cssText = `
    display: flex;
    gap: var(--space-2);
  `;

    let selectedPriority = Priority.NORMAL;
    const priorities = [
        { value: Priority.NORMAL, label: 'Normal' },
        { value: Priority.HIGH, label: 'High' },
        { value: Priority.URGENT, label: 'Urgent' }
    ];

    const priorityButtons = priorities.map(p => {
        const btn = document.createElement('button');
        btn.className = 'btn-secondary';
        btn.textContent = p.label;
        btn.style.flex = '1';

        if (p.value === selectedPriority) {
            btn.style.background = 'var(--color-primary)';
            btn.style.color = 'white';
        }

        btn.addEventListener('click', (e) => {
            e.preventDefault();
            selectedPriority = p.value;
            priorityButtons.forEach((b, i) => {
                if (priorities[i].value === selectedPriority) {
                    b.style.background = 'var(--color-primary)';
                    b.style.color = 'white';
                } else {
                    b.style.background = 'var(--color-surface-variant)';
                    b.style.color = 'var(--color-text)';
                }
            });
        });

        return btn;
    });

    priorityButtons.forEach(btn => priorityContainer.appendChild(btn));

    body.appendChild(titleInput);
    body.appendChild(descriptionInput);
    body.appendChild(priorityLabel);
    body.appendChild(priorityContainer);

    // Footer
    const footer = document.createElement('div');
    footer.className = 'modal-footer';

    const cancelBtn = document.createElement('button');
    cancelBtn.className = 'btn-secondary';
    cancelBtn.textContent = 'Cancel';
    cancelBtn.addEventListener('click', onDismiss);

    const saveBtn = document.createElement('button');
    saveBtn.className = 'btn-primary';
    saveBtn.textContent = 'Add Task';
    saveBtn.addEventListener('click', () => {
        const taskTitle = titleInput.value.trim();
        if (taskTitle) {
            onAddTask({
                title: taskTitle,
                description: descriptionInput.value.trim(),
                priority: selectedPriority
            });
            onDismiss();
        }
    });

    footer.appendChild(cancelBtn);
    footer.appendChild(saveBtn);

    modal.appendChild(header);
    modal.appendChild(body);
    modal.appendChild(footer);
    backdrop.appendChild(modal);

    backdrop.addEventListener('click', (e) => {
        if (e.target === backdrop) {
            onDismiss();
        }
    });

    // Focus title input
    setTimeout(() => titleInput.focus(), 100);

    // Handle Enter key
    titleInput.addEventListener('keypress', (e) => {
        if (e.key === 'Enter') {
            saveBtn.click();
        }
    });

    return backdrop;
}
