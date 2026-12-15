# ⚡ Quick Start Guide

Get your Expense Tracker app running in 5 minutes!

## 🚀 Fast Track Installation

### Option 1: Using Android Studio (Easiest)

1. **Open Android Studio**
2. **Click "Open"** → Select this project folder
3. **Wait** for Gradle sync (~2 minutes first time)
4. **Connect** your Android phone via USB
   - Enable USB Debugging in Developer Options
5. **Click the green ▶ button** at the top
6. **Done!** App installs and launches automatically

### Option 2: Build APK and Install Manually

1. **Open terminal** in this folder
2. **Run build command**:
   ```bash
   # Windows
   gradlew.bat assembleDebug
   
   # Mac/Linux
   ./gradlew assembleDebug
   ```
3. **Find APK** at: `app/build/outputs/apk/debug/app-debug.apk`
4. **Transfer** APK to your phone
5. **Tap to install** (enable "Install from Unknown Sources" if asked)

## 📱 First Time Setup

### After Installation:

1. **Launch** the app
2. **Home Screen** shows:
   - Your balance (starts at $0.00)
   - Income and Expense totals
   - Recent transactions list

3. **Add Your First Transaction**:
   - Tap the **"Add Transaction"** floating button
   - Choose **Expense** or **Income**
   - Enter an **amount** (e.g., 50)
   - Select a **category** (e.g., Food & Dining)
   - Tap **"Save Transaction"**
   - ✅ Done! Transaction saved

4. **Create a Custom Category**:
   - While adding a transaction
   - Tap **"Add New"** next to Category
   - Enter name (e.g., "Coffee")
   - Select an icon
   - Tap **"Add"**
   - ✅ Your category is ready to use!

## 🎯 App Navigation

### Four Main Tabs (Bottom of Screen):

1. **🏠 Home**
   - See balance overview
   - View recent transactions
   - Quick access to add transaction

2. **📋 Transactions**
   - Full transaction history
   - Filter by Income/Expense/All
   - Delete transactions

3. **📊 Statistics**
   - View spending by category
   - See income breakdown
   - Visual progress bars

4. **⚙️ Settings**
   - Manage custom categories
   - Delete categories you created

## ⚡ Common Tasks

### Add an Expense
```
Home → + Button → Select "Expense" 
→ Enter Amount → Choose Category → Save
```

### Add Income
```
Home → + Button → Select "Income" 
→ Enter Amount → Choose Category → Save
```

### Delete Transaction
```
Transactions Tab → Find Transaction 
→ Tap Delete Icon → Confirm
```

### Create Custom Category
```
Add Transaction → "Add New" 
→ Enter Name → Pick Icon → Add
```

### View Statistics
```
Statistics Tab → Toggle Income/Expense
→ See Category Breakdown
```

## 🛠️ Troubleshooting

### App Won't Install
- Check Android version (need 7.0 or higher)
- Enable "Install from Unknown Sources"
- Try reinstalling

### Can't Add Transaction
- Make sure amount is a valid number
- Select a category before saving
- Check that all required fields are filled

### Categories Not Showing
- Try closing and reopening the Add Transaction screen
- Check Settings tab to verify category was created

### App Crashes
- Clear app data: Settings → Apps → Expense Tracker → Clear Data
- Restart your phone
- Reinstall the app

## 📝 Sample Data to Try

Try adding these transactions to test the app:

**Expenses:**
- $50 - Food & Dining - "Grocery shopping"
- $30 - Transportation - "Gas"
- $100 - Shopping - "New clothes"
- $20 - Entertainment - "Movie tickets"

**Income:**
- $3000 - Salary - "Monthly salary"
- $500 - Freelance - "Website project"

Then check Statistics to see the breakdown!

## 💡 Tips

✅ **Add descriptions** to remember transaction details

✅ **Create custom categories** for your specific needs (Coffee, Subscriptions, etc.)

✅ **Check Statistics** regularly to track spending patterns

✅ **Use Transactions tab** to review and manage all entries

✅ **Swipe to delete** unwanted transactions quickly

## 🎯 Next Steps

After getting familiar with basics:

1. ✨ Create categories that match your spending habits
2. 📊 Track expenses for a week to see patterns
3. 💰 Set mental budgets based on category totals
4. 🔄 Review Statistics weekly to stay on track

## 📚 Need More Help?

- **Full Documentation**: See `README.md`
- **Build Guide**: See `BUILD.md`
- **Feature List**: See `FEATURES.md`

## ⭐ You're All Set!

Start tracking your expenses and take control of your finances! 💪

---

**Made with ❤️ using Jetpack Compose**
