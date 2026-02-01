// Quick Log Button Component

export function createQuickLogButton({ icon, label, backgroundColor, onClick, badge = null }) {
    const button = document.createElement('button');
    button.style.cssText = `
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: var(--space-2);
    padding: var(--space-4);
    border-radius: var(--radius-xl);
    background: ${backgroundColor};
    border: none;
    cursor: pointer;
    transition: all var(--transition-fast);
    flex: 1;
    min-width: 70px;
    position: relative;
  `;

    const iconEl = document.createElement('div');
    iconEl.style.cssText = `
    font-size: 28px;
  `;
    iconEl.textContent = icon;

    const labelEl = document.createElement('div');
    labelEl.style.cssText = `
    font-size: var(--font-size-sm);
    font-weight: var(--font-weight-medium);
    color: var(--color-text);
  `;
    labelEl.textContent = label;

    button.appendChild(iconEl);
    button.appendChild(labelEl);

    if (badge) {
        const badgeEl = document.createElement('div');
        badgeEl.className = 'badge';
        badgeEl.style.cssText = `
      position: absolute;
      top: var(--space-2);
      right: var(--space-2);
    `;
        badgeEl.textContent = badge;
        button.appendChild(badgeEl);
    }

    button.addEventListener('click', onClick);

    button.addEventListener('mouseenter', () => {
        button.style.transform = 'translateY(-2px)';
        button.style.boxShadow = 'var(--shadow-md)';
    });

    button.addEventListener('mouseleave', () => {
        button.style.transform = 'translateY(0)';
        button.style.boxShadow = 'none';
    });

    return button;
}
