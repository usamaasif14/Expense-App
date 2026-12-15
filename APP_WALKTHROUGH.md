# 📱 Expense Tracker - Visual Walkthrough

A step-by-step guide showing how to use every feature of the app.

## 🏠 Screen 1: Home Dashboard

### What You'll See
```
╔══════════════════════════════════════╗
║  Expense Tracker                     ║
╠══════════════════════════════════════╣
║                                      ║
║  ┌────────────────────────────────┐ ║
║  │   [Gradient Background]        │ ║
║  │                                │ ║
║  │     Total Balance              │ ║
║  │       $2,950.00                │ ║
║  │                                │ ║
║  └────────────────────────────────┘ ║
║                                      ║
║  ┌──────────────┐  ┌──────────────┐ ║
║  │ 📈 Income    │  │ 📉 Expense   │ ║
║  │              │  │              │ ║
║  │  $3,000.00   │  │   $50.00     │ ║
║  └──────────────┘  └──────────────┘ ║
║                                      ║
║  Recent Transactions                 ║
║                                      ║
║  🍽️ Food & Dining      -$50.00     ║
║  Groceries              Jan 15, 2024 ║
║                                      ║
║  💼 Salary            +$3,000.00    ║
║  Monthly salary         Jan 1, 2024  ║
║                                      ║
║                                [+]   ║
╠══════════════════════════════════════╣
║  🏠   📋   📊   ⚙️                   ║
╚══════════════════════════════════════╝
```

### Features
- **Balance Card**: Shows current balance with beautiful gradient
- **Summary Cards**: Quick view of income and expenses
- **Recent List**: Last 10 transactions
- **Add Button**: Floating action button (bottom right)
- **Bottom Nav**: Navigate between screens

### User Actions
1. **Tap transaction** → View details
2. **Tap + button** → Add new transaction
3. **Tap bottom nav icons** → Switch screens

---

## ➕ Screen 2: Add Transaction

### What You'll See
```
╔══════════════════════════════════════╗
║  ✕  Add Transaction                  ║
╠══════════════════════════════════════╣
║                                      ║
║  ┌────────────────────────────────┐ ║
║  │  Expense   │   Income          │ ║
║  │  [Selected]│  [Not Selected]   │ ║
║  └────────────────────────────────┘ ║
║                                      ║
║  Amount                              ║
║  ┌────────────────────────────────┐ ║
║  │ $ _____                        │ ║
║  └────────────────────────────────┘ ║
║                                      ║
║  Category               [+ Add New]  ║
║                                      ║
║  ┌─────┐ ┌─────┐ ┌─────┐           ║
║  │ 🍽️  │ │ 🛒  │ │ 🚗  │           ║
║  │Food │ │Shop │ │Car  │           ║
║  └─────┘ └─────┘ └─────┘           ║
║  ┌─────┐ ┌─────┐ ┌─────┐           ║
║  │ 🎬  │ │ 🧾  │ │ 🏥  │           ║
║  │Movie│ │Bills│ │Health│          ║
║  └─────┘ └─────┘ └─────┘           ║
║                                      ║
║  Description (Optional)              ║
║  ┌────────────────────────────────┐ ║
║  │ _________________________      │ ║
║  └────────────────────────────────┘ ║
║                                      ║
║  ┌────────────────────────────────┐ ║
║  │   ✓ Save Transaction           │ ║
║  └────────────────────────────────┘ ║
╚══════════════════════════════════════╝
```

### Step-by-Step Usage

#### Step 1: Select Type
- Tap **"Expense"** for expenses (bills, shopping, etc.)
- Tap **"Income"** for income (salary, business, etc.)
- Selected option is highlighted in color

#### Step 2: Enter Amount
- Tap the amount field
- Type the number (e.g., 50)
- Decimal support (e.g., 49.99)
- Validates input automatically

#### Step 3: Choose Category
- **Use Existing**: Tap any category icon
- **Add New**: Tap "+ Add New" button

#### Step 4 (Optional): Add Description
- Tap description field
- Type notes (e.g., "Weekly groceries")
- Maximum 3 lines

#### Step 5: Save
- Tap "Save Transaction" button
- Returns to home screen
- Balance updates automatically

---

## 🆕 Add Custom Category Dialog

### What You'll See
```
╔══════════════════════════════════════╗
║  Add Custom Category                 ║
╠══════════════════════════════════════╣
║                                      ║
║  Category Name                       ║
║  ┌────────────────────────────────┐ ║
║  │ Coffee                         │ ║
║  └────────────────────────────────┘ ║
║                                      ║
║  Select Icon                         ║
║                                      ║
║  📂  🍽️  🛒  🚗  🎬               ║
║  🧾  🏥  🎓  ✈️  👤               ║
║  💼  🏢  📈  💻  🎁               ║
║  🏠  📱  ⚽  🐾  🔧               ║
║                                      ║
║            [Cancel]  [Add]           ║
║                                      ║
╚══════════════════════════════════════╝
```

### How to Add Category

1. **Enter Name**
   - Type category name (e.g., "Coffee", "Netflix")
   - Name is required

2. **Pick Icon**
   - Tap any icon from the grid
   - Selected icon is highlighted
   - 20 icons to choose from

3. **Save Category**
   - Tap "Add" button
   - Category saved immediately
   - Now appears in category grid
   - Can be used right away

### Icon Options Available
📂 Category, 🍽️ Restaurant, 🛒 Shopping, 🚗 Car, 🎬 Movie, 🧾 Receipt, 🏥 Hospital, 🎓 School, ✈️ Flight, 👤 Face, 💼 Work, 🏢 Business, 📈 TrendingUp, 💻 Laptop, 🎁 Gift, 🏠 Home, 📱 Phone, ⚽ Sports, 🐾 Pets, 🔧 Build

---

## 📋 Screen 3: Transactions List

### What You'll See
```
╔══════════════════════════════════════╗
║  Transactions                        ║
╠══════════════════════════════════════╣
║                                      ║
║  [All] [Income] [Expense]            ║
║                                      ║
║  January 2024                        ║
║                                      ║
║  🍽️ Food & Dining      -$50.00  🗑️ ║
║  Groceries              Jan 15, 2024 ║
║                                      ║
║  🛒 Shopping           -$100.00  🗑️ ║
║  New clothes            Jan 10, 2024 ║
║                                      ║
║  💼 Salary           +$3,000.00  🗑️ ║
║  Monthly salary         Jan 1, 2024  ║
║                                      ║
║  December 2023                       ║
║                                      ║
║  ✈️ Travel             -$500.00  🗑️ ║
║  Vacation               Dec 20, 2023 ║
║                                      ║
╠══════════════════════════════════════╣
║  🏠   📋   📊   ⚙️                   ║
╚══════════════════════════════════════╝
```

### Features

#### Filter Chips (Top)
- **All**: Shows all transactions
- **Income**: Only income transactions (green)
- **Expense**: Only expense transactions (red)

#### Grouped Display
- Transactions grouped by month
- Newest transactions at top
- Clear month headers

#### Transaction Cards
- Category icon with colored background
- Category name
- Description or date
- Amount (+ for income, - for expense)
- Delete button (🗑️)

### User Actions

1. **Filter Transactions**
   - Tap "All" → See everything
   - Tap "Income" → See only income
   - Tap "Expense" → See only expenses

2. **View Details**
   - Tap transaction card
   - See full information

3. **Delete Transaction**
   - Tap delete icon (🗑️)
   - Confirmation dialog appears
   - Tap "Delete" to confirm
   - Or "Cancel" to keep

---

## 📊 Screen 4: Statistics

### What You'll See
```
╔══════════════════════════════════════╗
║  Statistics                          ║
╠══════════════════════════════════════╣
║                                      ║
║  ┌──────────────┐  ┌──────────────┐ ║
║  │ 📈 Total     │  │ 📉 Total     │ ║
║  │   Income     │  │   Expense    │ ║
║  │              │  │              │ ║
║  │  $3,000.00   │  │   $650.00    │ ║
║  └──────────────┘  └──────────────┘ ║
║                                      ║
║  [Income by Category] [Expense ...]  ║
║                                      ║
║  ┌────────────────────────────────┐ ║
║  │ 🍽️ Food & Dining              │ ║
║  │                                │ ║
║  │ 7.7%                  $50.00   │ ║
║  │ ████░░░░░░░░░░░░░░░░░░░░░░    │ ║
║  └────────────────────────────────┘ ║
║                                      ║
║  ┌────────────────────────────────┐ ║
║  │ 🛒 Shopping                    │ ║
║  │                                │ ║
║  │ 15.4%                $100.00   │ ║
║  │ ████████░░░░░░░░░░░░░░░░░░░   │ ║
║  └────────────────────────────────┘ ║
║                                      ║
║  ┌────────────────────────────────┐ ║
║  │ ✈️ Travel                      │ ║
║  │                                │ ║
║  │ 76.9%                $500.00   │ ║
║  │ ████████████████████████████  │ ║
║  └────────────────────────────────┘ ║
║                                      ║
╠══════════════════════════════════════╣
║  🏠   📋   📊   ⚙️                   ║
╚══════════════════════════════════════╝
```

### Features

#### Summary Cards
- Total income (green card)
- Total expense (red card)
- Updated in real-time

#### Tab Selector
- **Income by Category**: See income sources
- **Expense by Category**: See spending breakdown

#### Category Cards
Each card shows:
- **Icon**: Category icon with colored background
- **Name**: Category name
- **Percentage**: % of total income/expense
- **Amount**: Dollar amount
- **Progress Bar**: Visual representation

### Insights You Get

1. **Which categories** you spend most on
2. **Percentage breakdown** of spending
3. **Total amounts** per category
4. **Visual comparison** via progress bars
5. **Sorted by amount** (highest first)

### How to Use

1. **View Expenses**
   - Tap "Expense by Category"
   - See where your money goes
   - Identify high-spending categories

2. **View Income**
   - Tap "Income by Category"
   - See income sources
   - Track income diversity

3. **Analyze Patterns**
   - Look for large percentages
   - Find areas to reduce spending
   - Track income stability

---

## ⚙️ Screen 5: Settings

### What You'll See
```
╔══════════════════════════════════════╗
║  Settings                            ║
╠══════════════════════════════════════╣
║                                      ║
║  Settings                            ║
║                                      ║
║  ┌────────────────────────────────┐ ║
║  │ Manage Custom Categories       │ ║
║  │                                │ ║
║  │ View and manage your custom    │ ║
║  │ categories                     │ ║
║  └────────────────────────────────┘ ║
║                                      ║
║  [Income Categories] [Expense ...]   ║
║                                      ║
║  ☕ Coffee                      🗑️   ║
║  Expense Category                    ║
║                                      ║
║  📱 Subscriptions               🗑️   ║
║  Expense Category                    ║
║                                      ║
║  🎸 Hobby Income                🗑️   ║
║  Income Category                     ║
║                                      ║
╠══════════════════════════════════════╣
║  🏠   📋   📊   ⚙️                   ║
╚══════════════════════════════════════╝
```

### Features

#### Category Management
- View all custom categories
- Separated by Income/Expense tabs
- Delete categories you don't need
- Each category shows:
  - Icon
  - Name
  - Type (Income/Expense)
  - Delete button

### User Actions

1. **View Categories**
   - Tap "Income Categories" tab
   - Or "Expense Categories" tab
   - See all your custom categories

2. **Delete Category**
   - Tap delete icon (🗑️)
   - Confirmation dialog appears:
     ```
     Delete Category?
     
     Are you sure you want to delete 'Coffee'?
     This action cannot be undone.
     
     [Cancel]  [Delete]
     ```
   - Tap "Delete" to remove
   - Or "Cancel" to keep

**Note**: Built-in categories (Food, Salary, etc.) cannot be deleted

---

## 🎯 Complete Usage Scenarios

### Scenario 1: Track Daily Coffee Expense

1. **Go to Home**
2. **Tap + button**
3. **Select "Expense"**
4. **Enter amount**: 5.50
5. **Tap "+ Add New"**
6. **Name**: Coffee
7. **Select** ☕ icon
8. **Tap "Add"**
9. **Select Coffee category**
10. **Description**: Morning coffee
11. **Tap "Save Transaction"**
12. ✅ **Done!** Coffee category created and transaction saved

### Scenario 2: Record Monthly Salary

1. **Tap + button**
2. **Select "Income"**
3. **Enter amount**: 3000
4. **Select "Salary"** category
5. **Description**: January salary
6. **Tap "Save Transaction"**
7. ✅ **Balance updates** to show +$3000

### Scenario 3: Review Monthly Spending

1. **Go to Statistics tab**
2. **Tap "Expense by Category"**
3. **View breakdown**:
   - See Food: $200 (40%)
   - See Transport: $150 (30%)
   - See Entertainment: $150 (30%)
4. **Identify high spending**
5. **Plan to reduce** in those areas

### Scenario 4: Delete Wrong Transaction

1. **Go to Transactions tab**
2. **Find the transaction**
3. **Tap delete icon (🗑️)**
4. **Confirmation dialog** appears
5. **Tap "Delete"**
6. ✅ **Transaction removed**, balance updated

### Scenario 5: Filter Income Only

1. **Go to Transactions tab**
2. **Tap "Income" chip**
3. **View only income** transactions
4. **See all salary**, business, freelance entries
5. **Verify amounts**

---

## 💡 Tips & Tricks

### Efficiency Tips
1. **Create categories first** for things you spend on regularly
2. **Use descriptions** to remember specific purchases
3. **Check Statistics** weekly to stay aware
4. **Delete mistakes** immediately
5. **Review Transactions** monthly

### Category Naming Ideas
**Expenses:**
- Subscriptions (Netflix, Spotify)
- Pet Care
- Gym
- Coffee
- Parking
- Tolls
- Gifts

**Income:**
- Freelance
- Side Business
- Dividends
- Rental Income
- Cashback

### Best Practices
✅ Enter transactions immediately after spending
✅ Use clear, descriptive category names
✅ Add descriptions for large transactions
✅ Review statistics monthly
✅ Delete test transactions to keep data clean

### Common Mistakes
❌ Forgetting to select category before saving
❌ Entering text in amount field (numbers only!)
❌ Creating duplicate categories
❌ Not adding descriptions for unusual expenses

---

## 🎨 Visual Elements Guide

### Color Coding
- **Green**: Income transactions and totals
- **Red**: Expense transactions and totals
- **Blue**: Balance display
- **Purple**: Primary UI elements
- **Gray**: Inactive/disabled states

### Icon Meanings
- **+**: Add new transaction
- **✕**: Close/Cancel
- **🗑️**: Delete
- **✓**: Save/Confirm
- **📈**: Income/Growth
- **📉**: Expense/Decline
- **📊**: Statistics
- **⚙️**: Settings

### Card Types
- **Gradient Card**: Main balance display
- **Colored Cards**: Income/Expense summaries
- **White Cards**: Transaction items
- **Gray Cards**: Category items

---

## 🏁 Conclusion

This app provides everything you need to track your finances effectively:

✅ **Easy to add** transactions in seconds
✅ **Flexible categories** - use defaults or create your own
✅ **Clear overview** of your financial situation
✅ **Detailed statistics** to understand spending
✅ **Simple management** of all your data

**Start using it today** and take control of your finances! 💪💰

---

**Need help?** Check other documentation:
- `QUICK_START.md` - Get started in 5 minutes
- `FEATURES.md` - Complete feature list
- `README.md` - App overview
- `BUILD.md` - Build and install guide
