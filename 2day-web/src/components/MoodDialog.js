// Mood Dialog Component
import { MoodScore } from '../data/models.js';

export function createMoodDialog(onMoodSelected, onDismiss) {
    const backdrop = document.createElement('div');
    backdrop.className = 'modal-backdrop';

    const modal = document.createElement('div');
    modal.className = 'modal';

    // Header
    const header = document.createElement('div');
    header.className = 'modal-header';

    const title = document.createElement('h3');
    title.className = 'modal-title';
    title.textContent = 'How are you feeling?';

    const closeBtn = document.createElement('button');
    closeBtn.className = 'modal-close';
    closeBtn.innerHTML = '✕';
    closeBtn.addEventListener('click', onDismiss);

    header.appendChild(title);
    header.appendChild(closeBtn);

    // Body - Mood options
    const body = document.createElement('div');
    body.className = 'modal-body';
    body.style.cssText = `
    display: flex;
    flex-direction: column;
    gap: var(--space-3);
  `;

    const moods = MoodScore.getAll();
    moods.reverse().forEach(mood => {
        const moodBtn = document.createElement('button');
        moodBtn.style.cssText = `
      display: flex;
      align-items: center;
      gap: var(--space-4);
      padding: var(--space-4);
      border: 2px solid var(--color-outline);
      border-radius: var(--radius-lg);
      background: var(--color-surface);
      cursor: pointer;
      transition: all var(--transition-fast);
    `;

        const emoji = document.createElement('span');
        emoji.style.fontSize = '32px';
        emoji.textContent = mood.emoji;

        const label = document.createElement('span');
        label.style.cssText = `
      font-size: var(--font-size-lg);
      font-weight: var(--font-weight-medium);
      color: var(--color-text);
    `;
        label.textContent = mood.label;

        moodBtn.appendChild(emoji);
        moodBtn.appendChild(label);

        moodBtn.addEventListener('mouseenter', () => {
            moodBtn.style.borderColor = 'var(--color-primary)';
            moodBtn.style.background = 'var(--color-primary-bg)';
        });

        moodBtn.addEventListener('mouseleave', () => {
            moodBtn.style.borderColor = 'var(--color-outline)';
            moodBtn.style.background = 'var(--color-surface)';
        });

        moodBtn.addEventListener('click', () => {
            onMoodSelected(mood);
            onDismiss();
        });

        body.appendChild(moodBtn);
    });

    modal.appendChild(header);
    modal.appendChild(body);
    backdrop.appendChild(modal);

    backdrop.addEventListener('click', (e) => {
        if (e.target === backdrop) {
            onDismiss();
        }
    });

    return backdrop;
}
