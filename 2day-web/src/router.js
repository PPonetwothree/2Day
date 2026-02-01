// Router for hash-based navigation

import { createHomePage } from './pages/HomePage.js';
import { createFoodPage } from './pages/FoodPage.js';
import { createWorkoutPage } from './pages/WorkoutPage.js';
import { createSummaryPage } from './pages/SummaryPage.js';
import { createBottomNav } from './components/BottomNav.js';

const routes = {
    '/': createHomePage,
    '/home': createHomePage,
    '/food': createFoodPage,
    '/workout': createWorkoutPage,
    '/summary': createSummaryPage
};

class Router {
    constructor() {
        this.currentRoute = null;
        this.appContainer = document.getElementById('app');
        this.navContainer = null;
    }

    init() {
        // Listen for hash changes
        window.addEventListener('hashchange', () => this.handleRoute());

        // Handle initial route
        this.handleRoute();
    }

    async handleRoute() {
        const hash = window.location.hash.slice(1) || '/';
        const route = routes[hash] || routes['/'];

        // Clear app container
        this.appContainer.innerHTML = '';

        // Render page
        const page = await route();
        this.appContainer.appendChild(page);

        // Render navigation
        this.renderNav(hash);

        this.currentRoute = hash;
    }

    renderNav(currentRoute) {
        // Remove existing nav
        const existingNav = document.querySelector('.bottom-nav');
        if (existingNav) {
            existingNav.remove();
        }

        // Determine which nav item is active
        let activeRoute = 'home';
        if (currentRoute === '/summary') {
            activeRoute = 'summary';
        }

        // Create and append new nav
        const nav = createBottomNav(activeRoute, (route) => {
            window.location.hash = `#/${route}`;
        });
        document.body.appendChild(nav);
    }

    navigate(path) {
        window.location.hash = `#${path}`;
    }
}

export const router = new Router();
