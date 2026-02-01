// Main application entry point
import './styles/index.css';
import './styles/components.css';
import { db } from './data/db.js';
import { router } from './router.js';

async function initApp() {
  try {
    // Initialize database
    await db.init();
    console.log('Database initialized');

    // Initialize router
    router.init();
    console.log('Router initialized');

    // Remove loading state if any
    const loader = document.getElementById('loader');
    if (loader) {
      loader.remove();
    }
  } catch (error) {
    console.error('Failed to initialize app:', error);

    // Show error message
    const app = document.getElementById('app');
    app.innerHTML = `
      <div style="
        display: flex;
        flex-direction: column;
        align-items: center;
        justify-content: center;
        min-height: 100vh;
        padding: var(--space-6);
        text-align: center;
      ">
        <div style="font-size: 48px; margin-bottom: var(--space-4);">⚠️</div>
        <h1 style="font-size: var(--font-size-2xl); margin-bottom: var(--space-2);">Oops!</h1>
        <p style="color: var(--color-text-secondary); margin-bottom: var(--space-4);">
          Failed to initialize the app. Please refresh the page.
        </p>
        <button class="btn-primary" onclick="window.location.reload()">
          Refresh
        </button>
      </div>
    `;
  }
}

// Start app when DOM is ready
if (document.readyState === 'loading') {
  document.addEventListener('DOMContentLoaded', initApp);
} else {
  initApp();
}
