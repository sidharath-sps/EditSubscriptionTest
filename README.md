# Subscription Management App

A modern Android application built with Jetpack Compose for managing and editing subscription services. This app provides an intuitive interface for users to view, modify, and manage their subscription details including app selection, pricing, categories, and billing cycles.

## Features

- **Modern UI**: Built entirely with Jetpack Compose for a native Android experience
- **MVVM Architecture**: Clean separation of concerns with ViewModel and UI State
- **Interactive Bottom Sheets**: Modal dialogs for app selection, amount input, category selection, and frequency settings
- **Smart Amount Input**: Custom numeric keypad with backspace functionality and decimal formatting
- **App Selection**: Browse and select from popular subscription services (Netflix, Spotify, Hulu, etc.)
- **Category Management**: Organize subscriptions by categories (Entertainment, News, Utilities, etc.)
- **Date Picker Integration**: Set subscription start dates
- **Frequency Selection**: Choose billing cycles (Weekly, Monthly, Yearly)
- **Reminder Settings**: Configure notification preferences
- **Delete Functionality**: Remove subscriptions with confirmation
- **Theme Support**: Material 3 design system with custom color palette

## Screenshots

The app includes:
- Subscription overview card with app logo and pricing
- Comprehensive form for editing subscription details
- Interactive bottom sheets for data selection
- Custom numeric keypad for amount input
- Animated toggle switches for subscription status
- Delete confirmation functionality

## Technical Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **State Management**: Compose State with StateFlow
- **Theme**: Material 3 Design System
- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 35 (Android 15)
- **Compile SDK**: API 36

## Setup Instructions

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 11 or later
- Android SDK with API 24+ installed

### Installation

1. **Clone or download the project**
   ```bash
   git clone <repository-url>
   cd EditSubscriptionTest
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an existing project"
   - Navigate to the project directory and select it

3. **Sync Project**
   - Android Studio will automatically sync the project
   - Wait for the Gradle sync to complete
   - Ensure all dependencies are downloaded

4. **Run the App**
   - Connect an Android device or start an emulator
   - Click the "Run" button (green play icon) or press `Shift + F10`
   - The app will build and install on your device/emulator

### Project Structure

```
app/
├── src/main/java/com/editsubscriptiontest/
│   ├── MainActivity.kt                    # Main activity with Compose setup
│   ├── ui/
│   │   ├── components/                    # Reusable UI components
│   │   │   ├── AmountInputBottomSheet.kt  # Custom numeric keypad with backspace
│   │   │   ├── AppSelectionBottomSheet.kt # App selection modal
│   │   │   ├── CategorySelectionBottomSheet.kt # Category selection modal
│   │   │   ├── DeleteButton.kt            # Delete subscription button
│   │   │   ├── FrequencySelectionBottomSheet.kt # Billing frequency selection
│   │   │   ├── SubscriptionCard.kt        # Subscription overview card
│   │   │   └── SubscriptionFormCard.kt    # Main form with toggle switches
│   │   ├── screens/                       # Screen composables
│   │   │   └── EditSubscriptionScreen.kt  # Main subscription editing screen
│   │   ├── theme/                         # Theme and styling
│   │   │   ├── Color.kt                   # Custom color palette
│   │   │   ├── Theme.kt                   # Material 3 theme setup
│   │   │   └── Type.kt                    # Typography definitions
│   │   └── viewmodel/                     # ViewModels and state
│   │       └── EditSubscriptionViewModel.kt # Main ViewModel with UI state
│   └── res/                               # Resources (icons, strings, etc.)
│       ├── drawable/                      # App icons and images
│       └── values/                        # String resources
└── build.gradle                           # App-level build configuration
```

## Key Components

### 1. MainActivity
- Sets up the Compose UI with edge-to-edge display
- Manages toast notifications for user feedback
- Integrates ViewModel with lifecycle-aware state collection

### 2. EditSubscriptionScreen
- Main screen composable with scrollable content
- Integrates all form components and bottom sheets
- Handles navigation between different input modes

### 3. ViewModel (MVVM Pattern)
- `EditSubscriptionViewModel` manages complete UI state
- Handles form data, bottom sheet visibility, and user interactions
- Provides methods for updating all subscription fields
- Manages loading states and toast notifications

### 4. UI Components

#### SubscriptionCard
- Displays subscription overview with app logo, name, and amount
- Clean, card-based design for quick reference

#### SubscriptionFormCard
- Comprehensive form with all subscription fields
- Custom animated toggle switches for subscription status
- Clickable fields that open appropriate bottom sheets

#### AmountInputBottomSheet
- Custom numeric keypad with backspace functionality
- Decimal formatting (always shows 2 decimal places)
- Smart input handling (1 → 1.00, 12 → 12.00, etc.)

#### AppSelectionBottomSheet
- Browse popular subscription services
- Search functionality for finding specific apps
- Visual app icons and names

#### CategorySelectionBottomSheet
- Organize subscriptions by categories
- Visual category icons and descriptions

#### FrequencySelectionBottomSheet
- Select billing cycles (Weekly, Monthly, Yearly)
- Clean list-based selection interface

#### DeleteButton
- subscription deletion
- Styled for destructive actions

### 5. Theme System
- Material 3 design system implementation
- Custom color palette optimized for subscription management
- Typography system with proper font weights and sizes
- Support for light and dark themes

## Usage

1. **View Subscription**: See current subscription details in the overview card
2. **Edit App**: Tap to select from popular subscription services
3. **Modify Amount**: Use the custom keypad to input precise pricing
4. **Change Category**: Organize subscriptions by type (Entertainment, News, etc.)
5. **Set Start Date**: Choose when the subscription begins
6. **Select Frequency**: Choose billing cycle (Weekly, Monthly, Yearly)
7. **Configure Reminders**: Set notification preferences
8. **Save Changes**: Update subscription with loading feedback
9. **Delete Subscription**: Remove subscription with confirmation

## Key Features

### Interactive Bottom Sheets
- Modal dialogs for data selection
- Search functionality in app selection
- Visual icons and clear labeling
- Smooth animations and transitions

### Animated Toggle Switches
- Custom toggle switches with smooth animations
- Visual feedback for subscription status
- 200ms animation duration for responsive feel

### Form Management
- Complete state management for all fields
- Real-time updates and validation
- Loading states and user feedback
- Toast notifications for actions

## Mock Functionality

- **Save Button**: Shows loading state and displays success toast
- **Form Fields**: All inputs are bound to state and persist data
- **Bottom Sheets**: Interactive selection with visual feedback
- **Toggle Switches**: Animated state changes
- **Delete Button**: Confirmation-based deletion with feedback

## Accessibility Features

- All interactive elements have `contentDescription` attributes
- Proper semantic structure for screen readers
- High contrast colors for better visibility
- Touch targets meet minimum size requirements
- Keyboard navigation support

## Customization

### Colors
Edit `ui/theme/Color.kt` to customize the app's color scheme:
- Primary colors for buttons and accents
- Success, warning, and error colors
- Background and surface colors
- Custom subscription management palette

### Typography
Modify `ui/theme/Type.kt` to adjust font styles and sizes.

### Components
Each component is modular and can be easily customized or extended in the `ui/components/` directory.

### App Icons
Add new subscription service icons in `res/drawable/` and update the app selection list.

## Building for Production

1. **Generate Signed APK**:
   - Build → Generate Signed Bundle/APK
   - Create a new keystore or use existing
   - Select release build variant

2. **ProGuard Configuration**:
   - ProGuard rules are included in `proguard-rules.pro`
   - Compose-specific rules are automatically applied

## Dependencies

The app uses the following key dependencies:
- Jetpack Compose BOM (latest)
- Material 3 Design System
- Activity Compose
- Lifecycle ViewModel Compose
- Lifecycle Compose
- Core KTX
- AppCompat
- Material Components

## Troubleshooting

### Common Issues

1. **Build Errors**: Ensure all dependencies are properly synced
2. **Emulator Issues**: Use API 24+ emulator for testing
3. **Theme Issues**: Check if Material 3 dependencies are properly included
4. **Animation Issues**: Verify Compose animation dependencies are included



**Note**: This is a demonstration app showcasing modern Android development practices with Jetpack Compose, MVVM architecture, and Material 3 design principles.