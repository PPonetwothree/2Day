// Data models and enums

export const Priority = {
    NORMAL: 0,
    HIGH: 1,
    URGENT: 2,

    fromValue(value) {
        return Object.values(this).find(v => v === value) ?? this.NORMAL;
    },

    getLabel(value) {
        const labels = { 0: 'Normal', 1: 'High', 2: 'Urgent' };
        return labels[value] || 'Normal';
    }
};

export const MoodScore = {
    ROUGH: { value: 1, emoji: '😔', label: 'Rough' },
    LOW: { value: 2, emoji: '😕', label: 'Low' },
    OKAY: { value: 3, emoji: '😐', label: 'Okay' },
    GOOD: { value: 4, emoji: '🙂', label: 'Good' },
    GREAT: { value: 5, emoji: '😊', label: 'Great' },

    fromValue(value) {
        return Object.values(this).find(m => m.value === value) ?? this.OKAY;
    },

    getAll() {
        return [this.ROUGH, this.LOW, this.OKAY, this.GOOD, this.GREAT];
    }
};

export const WorkoutType = {
    STRENGTH: { name: 'STRENGTH', displayName: 'Strength', emoji: '💪' },
    CARDIO: { name: 'CARDIO', displayName: 'Cardio', emoji: '🏃' },

    fromString(value) {
        return Object.values(this).find(t => t.name === value) ?? this.STRENGTH;
    },

    getAll() {
        return [this.STRENGTH, this.CARDIO];
    }
};

export class Task {
    constructor({
        id = null,
        title = '',
        description = '',
        priority = Priority.NORMAL,
        completed = false,
        completedAt = null,
        createdAt = Date.now()
    } = {}) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.completed = completed;
        this.completedAt = completedAt;
        this.createdAt = createdAt;
    }
}

export class Mood {
    constructor({
        id = null,
        score = MoodScore.OKAY,
        note = null,
        timestamp = Date.now()
    } = {}) {
        this.id = id;
        this.score = score;
        this.note = note;
        this.timestamp = timestamp;
    }
}

export class FoodLog {
    constructor({
        id = null,
        rawText = '',
        calories = 0,
        protein = 0,
        carbs = 0,
        fat = 0,
        timestamp = Date.now()
    } = {}) {
        this.id = id;
        this.rawText = rawText;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.timestamp = timestamp;
    }
}

export class Workout {
    constructor({
        id = null,
        type = WorkoutType.STRENGTH,
        name = '',
        durationMinutes = null,
        sets = null,
        reps = null,
        notes = '',
        timestamp = Date.now()
    } = {}) {
        this.id = id;
        this.type = type;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.sets = sets;
        this.reps = reps;
        this.notes = notes;
        this.timestamp = timestamp;
    }
}

export class DailyIntent {
    constructor({
        date = '',
        intent = ''
    } = {}) {
        this.date = date;
        this.intent = intent;
    }
}
