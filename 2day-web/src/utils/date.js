// Date utility functions

export function getGreeting() {
    const hour = new Date().getHours();

    if (hour < 12) return 'Good morning';
    if (hour < 17) return 'Good afternoon';
    return 'Good evening';
}

export function formatDate(timestamp = Date.now()) {
    const date = new Date(timestamp);
    const options = { weekday: 'long', month: 'long', day: 'numeric' };
    return date.toLocaleDateString('en-US', options);
}

export function formatTime(timestamp) {
    const date = new Date(timestamp);
    return date.toLocaleTimeString('en-US', { hour: 'numeric', minute: '2-digit' });
}

export function getStartOfDay(timestamp = Date.now()) {
    const date = new Date(timestamp);
    date.setHours(0, 0, 0, 0);
    return date.getTime();
}

export function getStartOfWeek(timestamp = Date.now()) {
    const date = new Date(timestamp);
    const day = date.getDay();
    const diff = date.getDate() - day; // Sunday as start of week
    date.setDate(diff);
    date.setHours(0, 0, 0, 0);
    return date.getTime();
}

export function getTodayDateString() {
    const date = new Date();
    return date.toISOString().split('T')[0]; // YYYY-MM-DD
}

export function isToday(timestamp) {
    const today = getStartOfDay();
    const tomorrow = today + 86400000;
    return timestamp >= today && timestamp < tomorrow;
}

export function getDaysDifference(timestamp1, timestamp2) {
    const diff = Math.abs(timestamp1 - timestamp2);
    return Math.floor(diff / 86400000);
}
