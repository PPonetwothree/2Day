# 2Day - Daily Life Assistant

A modern, privacy-focused web application for tracking your daily tasks, mood, food, and workouts. Built with vanilla JavaScript and designed for simplicity and speed.

![2Day App Icon](./public/icon-192.png)

## Features

### 🏠 Home Dashboard
- Personalized greeting based on time of day
- Daily intention tracker with auto-save
- Quick access buttons for all features
- Today's task list with completion tracking
- Real-time badge updates showing activity counts

### 😊 Mood Tracking
- 5-level mood scoring system (Rough → Great)
- Optional notes for each mood entry
- Visual mood history in weekly insights
- Color-coded mood indicators

### 🍽️ Food Logging
- AI-assisted food parsing (e.g., "2 eggs, 1 banana")
- Manual macro entry fallback
- Comprehensive food database with 50+ common items
- Daily nutrition summary (calories, protein, carbs, fat)
- Complete food log history

### 💪 Workout Tracking
- Support for Strength and Cardio workouts
- Conditional fields (sets/reps for strength, duration for cardio)
- Optional workout names and notes
- Today's workout history

### 📊 Weekly Insights
- Tasks completed this week
- Total workouts logged
- Average mood score with emoji
- Average daily calories
- Mood trend visualization
- Personalized reflection messages

## Technology Stack

- **Framework**: Vite + Vanilla JavaScript
- **Styling**: Custom CSS with design tokens
- **Data Storage**: IndexedDB (offline-first, privacy-focused)
- **Deployment**: Netlify-ready
- **PWA**: Installable as a standalone app

## Getting Started

### Prerequisites
- Node.js 18 or higher
- npm

### Installation

1. Clone the repository:
```bash
cd 2day-web
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm run dev
```

4. Open http://localhost:5173 in your browser

### Build for Production

```bash
npm run build
```

The built files will be in the `dist/` directory.

### Preview Production Build

```bash
npm run preview
```

## Deployment to Netlify

### Option 1: Netlify CLI

1. Install Netlify CLI:
```bash
npm install -g netlify-cli
```

2. Build and deploy:
```bash
npm run build
netlify deploy --prod
```

### Option 2: Netlify UI

1. Push your code to GitHub
2. Go to [Netlify](https://netlify.com)
3. Click "Add new site" → "Import an existing project"
4. Connect your GitHub repository
5. Build settings are already configured in `netlify.toml`
6. Click "Deploy site"

Your app will be live at `https://your-site-name.netlify.app`

## Data Privacy

- **100% Local Storage**: All data is stored in your browser's IndexedDB
- **No Backend**: No servers, no cloud sync, no data collection
- **Privacy First**: Your data never leaves your device
- **Offline Capable**: Works completely offline once loaded

⚠️ **Note**: Clearing browser data will delete all your logs. Consider exporting data periodically if needed.

## Browser Support

- Chrome/Edge 90+
- Firefox 88+
- Safari 14+
- Any modern browser with IndexedDB support

## Project Structure

```
2day-web/
├── src/
│   ├── components/       # Reusable UI components
│   ├── data/            # Database and repositories
│   ├── pages/           # Main application pages
│   ├── styles/          # CSS files
│   ├── utils/           # Helper functions
│   ├── main.js          # App entry point
│   └── router.js        # Hash-based routing
├── public/              # Static assets
├── index.html           # HTML template
├── netlify.toml         # Netlify configuration
└── package.json         # Dependencies
```

## Food Parser

The food parser supports 50+ common foods with automatic quantity detection:

**Examples:**
- "2 eggs, 1 banana, coffee" → Parsed automatically
- "chicken breast, rice, broccoli" → Parsed automatically
- "3 almonds, greek yogurt" → Parsed automatically

If parsing fails, you can enter macros manually.

## Contributing

This is a personal project, but suggestions and feedback are welcome!

## License

MIT License - feel free to use this for your own projects.

## Acknowledgments

- Inspired by the Android 2Day app
- Built with modern web technologies
- Designed for simplicity and privacy

---

**Made with ❤️ for daily productivity**
