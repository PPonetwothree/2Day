// Task Item Component

export function createTaskItem(task, onToggle) {
    const item = document.createElement('div');
    item.className = 'card';
    item.style.cssText = `
    display: flex;
    align-items: flex-start;
    gap: var(--space-3);
    padding: var(--space-4);
    margin-bottom: var(--space-3);
    cursor: pointer;
    transition: all var(--transition-fast);
  `;

    // Checkbox
    const checkbox = document.createElement('div');
    checkbox.className = `checkbox ${task.completed ? 'checked' : ''}`;
    checkbox.addEventListener('click', (e) => {
        e.stopPropagation();
        onToggle(!task.completed);
    });

    // Content
    const content = document.createElement('div');
    content.style.cssText = 'flex: 1;';

    const title = document.createElement('div');
    title.style.cssText = `
    font-size: var(--font-size-base);
    font-weight: var(--font-weight-medium);
    color: var(--color-text);
    margin-bottom: var(--space-1);
    ${task.completed ? 'text-decoration: line-through; opacity: 0.6;' : ''}
  `;
    title.textContent = task.title;

    content.appendChild(title);

    if (task.description) {
        const description = document.createElement('div');
        description.style.cssText = `
      font-size: var(--font-size-sm);
      color: var(--color-text-secondary);
      ${task.completed ? 'opacity: 0.6;' : ''}
    `;
        description.textContent = task.description;
        content.appendChild(description);
    }

    // Priority indicator
    if (task.priority > 0) {
        const priority = document.createElement('div');
        priority.style.cssText = `
      display: inline-block;
      padding: var(--space-1) var(--space-2);
      border-radius: var(--radius-sm);
      font-size: var(--font-size-xs);
      font-weight: var(--font-weight-medium);
      margin-top: var(--space-2);
      ${task.priority === 2 ? 'background: var(--mood-rough-bg); color: var(--mood-rough);' : ''}
      ${task.priority === 1 ? 'background: var(--mood-okay-bg); color: var(--mood-okay);' : ''}
    `;
        priority.textContent = task.priority === 2 ? 'Urgent' : 'High';
        content.appendChild(priority);
    }

    item.appendChild(checkbox);
    item.appendChild(content);

    return item;
}
