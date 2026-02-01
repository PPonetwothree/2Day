// Bottom Navigation Component

export function createBottomNav(currentRoute, onNavigate) {
    const nav = document.createElement('nav');
    nav.className = 'bottom-nav';

    const container = document.createElement('div');
    container.className = 'bottom-nav-container';

    const navItems = [
        { route: 'home', icon: '🏠', label: 'Home' },
        { route: 'summary', icon: '📊', label: 'Insights' }
    ];

    navItems.forEach(item => {
        const navItem = document.createElement('button');
        navItem.className = `nav-item ${currentRoute === item.route ? 'active' : ''}`;
        navItem.innerHTML = `
      <span class="nav-icon">${item.icon}</span>
      <span class="nav-label">${item.label}</span>
    `;
        navItem.addEventListener('click', () => onNavigate(item.route));
        container.appendChild(navItem);
    });

    nav.appendChild(container);
    return nav;
}
