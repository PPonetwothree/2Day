import { db } from './db.js';
import { getStartOfDay, getStartOfWeek } from '../utils/date.js';

// Task Repository
export class TaskRepository {
    async create(task) {
        const id = await db.add('tasks', task);
        return { ...task, id };
    }

    async getById(id) {
        return await db.get('tasks', id);
    }

    async getAll() {
        return await db.getAll('tasks');
    }

    async getTodayTasks() {
        const startOfDay = getStartOfDay();
        const tasks = await db.getAll('tasks');
        return tasks.filter(task => task.createdAt >= startOfDay);
    }

    async update(task) {
        await db.update('tasks', task);
        return task;
    }

    async delete(id) {
        await db.delete('tasks', id);
    }

    async getCompletedCount(startTime, endTime) {
        const tasks = await db.getAll('tasks');
        return tasks.filter(task =>
            task.completed &&
            task.completedAt >= startTime &&
            task.completedAt <= endTime
        ).length;
    }
}

// Mood Repository
export class MoodRepository {
    async create(mood) {
        const id = await db.add('moods', mood);
        return { ...mood, id };
    }

    async getById(id) {
        return await db.get('moods', id);
    }

    async getAll() {
        return await db.getAll('moods');
    }

    async getTodayMood() {
        const startOfDay = getStartOfDay();
        const endOfDay = startOfDay + 86400000; // 24 hours
        const moods = await db.queryRange('moods', 'timestamp', startOfDay, endOfDay);
        return moods.length > 0 ? moods[moods.length - 1] : null;
    }

    async getWeeklyMoods() {
        const startOfWeek = getStartOfWeek();
        const now = Date.now();
        return await db.queryRange('moods', 'timestamp', startOfWeek, now);
    }

    async update(mood) {
        await db.update('moods', mood);
        return mood;
    }

    async delete(id) {
        await db.delete('moods', id);
    }
}

// Food Repository
export class FoodRepository {
    async create(foodLog) {
        const id = await db.add('foodLogs', foodLog);
        return { ...foodLog, id };
    }

    async getById(id) {
        return await db.get('foodLogs', id);
    }

    async getAll() {
        return await db.getAll('foodLogs');
    }

    async getTodayLogs() {
        const startOfDay = getStartOfDay();
        const endOfDay = startOfDay + 86400000;
        return await db.queryRange('foodLogs', 'timestamp', startOfDay, endOfDay);
    }

    async getDailySummary() {
        const logs = await this.getTodayLogs();
        return logs.reduce((summary, log) => ({
            totalCalories: summary.totalCalories + log.calories,
            totalProtein: summary.totalProtein + log.protein,
            totalCarbs: summary.totalCarbs + log.carbs,
            totalFat: summary.totalFat + log.fat,
            logs: [...summary.logs, log]
        }), {
            totalCalories: 0,
            totalProtein: 0,
            totalCarbs: 0,
            totalFat: 0,
            logs: []
        });
    }

    async getWeeklyAverage() {
        const startOfWeek = getStartOfWeek();
        const now = Date.now();
        const logs = await db.queryRange('foodLogs', 'timestamp', startOfWeek, now);

        if (logs.length === 0) return 0;

        const totalCalories = logs.reduce((sum, log) => sum + log.calories, 0);
        const days = Math.ceil((now - startOfWeek) / 86400000);
        return totalCalories / days;
    }

    async update(foodLog) {
        await db.update('foodLogs', foodLog);
        return foodLog;
    }

    async delete(id) {
        await db.delete('foodLogs', id);
    }
}

// Workout Repository
export class WorkoutRepository {
    async create(workout) {
        const id = await db.add('workouts', workout);
        return { ...workout, id };
    }

    async getById(id) {
        return await db.get('workouts', id);
    }

    async getAll() {
        return await db.getAll('workouts');
    }

    async getTodayWorkouts() {
        const startOfDay = getStartOfDay();
        const endOfDay = startOfDay + 86400000;
        return await db.queryRange('workouts', 'timestamp', startOfDay, endOfDay);
    }

    async getWeeklyCount() {
        const startOfWeek = getStartOfWeek();
        const now = Date.now();
        const workouts = await db.queryRange('workouts', 'timestamp', startOfWeek, now);
        return workouts.length;
    }

    async update(workout) {
        await db.update('workouts', workout);
        return workout;
    }

    async delete(id) {
        await db.delete('workouts', id);
    }
}

// Daily Intent Repository
export class DailyIntentRepository {
    async save(date, intent) {
        await db.update('dailyIntents', { date, intent });
    }

    async get(date) {
        const result = await db.get('dailyIntents', date);
        return result?.intent || '';
    }
}

// Export singleton instances
export const taskRepository = new TaskRepository();
export const moodRepository = new MoodRepository();
export const foodRepository = new FoodRepository();
export const workoutRepository = new WorkoutRepository();
export const dailyIntentRepository = new DailyIntentRepository();
