// Stat Card Component

export function createStatCard({ title, value, subtitle = null, icon }) {
    const card = document.createElement('div');
    card.className = 'card card-glass';
    card.style.cssText = `
    display: flex;
    flex-direction: column;
    gap: var(--space-2);
    padding: var(--space-5);
  `;

    const header = document.createElement('div');
    header.style.cssText = `
    display: flex;
    align-items: center;
    justify-content: space-between;
  `;

    const titleEl = document.createElement('div');
    titleEl.style.cssText = `
    font-size: var(--font-size-sm);
    color: var(--color-text-secondary);
    font-weight: var(--font-weight-medium);
  `;
    titleEl.textContent = title;

    const iconEl = document.createElement('div');
    iconEl.style.cssText = `
    font-size: 20px;
    opacity: 0.6;
  `;
    iconEl.textContent = icon;

    header.appendChild(titleEl);
    header.appendChild(iconEl);

    const valueEl = document.createElement('div');
    valueEl.style.cssText = `
    font-size: var(--font-size-3xl);
    font-weight: var(--font-weight-bold);
    color: var(--color-text);
  `;
    valueEl.textContent = value;

    card.appendChild(header);
    card.appendChild(valueEl);

    if (subtitle) {
        const subtitleEl = document.createElement('div');
        subtitleEl.style.cssText = `
      font-size: var(--font-size-xs);
      color: var(--color-text-tertiary);
    `;
        subtitleEl.textContent = subtitle;
        card.appendChild(subtitleEl);
    }

    return card;
}
