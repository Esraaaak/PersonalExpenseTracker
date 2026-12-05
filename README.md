# Personal Expense Tracker

JavaFX + Maven group project.

## Run

Open the project in NetBeans and click **Run**.

## Run with the Demo Accounts

1. Open the project in NetBeans and run it from the project folder.
2. At the Login screen, use either demo account:

| Account | Username | Password | Included sample data |
|---|---|---|---|
| Account 1 | `testuser1` | `Test1234` | A few expenses, categories, and a saved budget |
| Account 2 | `testuser2` | `Test1234` | The fuller expense and category dataset |

3. Sign out and switch accounts to compare their Categories, Expenses, Dashboard, Reports, and Budget screens. Changes are stored under the signed-in user's folder. The two accounts were tested to confirm that their data remains separate.

These credentials are for the project demonstration only.

## Included Data Files

- `users.dat` at the project root contains the demo user accounts.
- `data/dGVzdHVzZXIx/categories.dat` and `expenses.dat` contain the first account's categories and smaller expense sample. Its `budgets.dat` contains its saved budget.
- `data/dGVzdHVzZXIy/categories.dat` and `expenses.dat` contain the second account's categories and fuller expense sample. A per-user `budgets.dat` is created for this account after a budget is saved.

The folder names are URL-safe Base64 encodings of the usernames. `UserSession` identifies the active account, and `UserDataPath` selects its data folder. The current app reads category, expense, and budget data from these per-user folders; root-level `categories.dat`, `expenses.dat`, and `budgets.dat` files are legacy files from the earlier shared-data version.

## Packages

- `model` - User, Category, Expense, Budget
- `controller` - FXML controllers
- `service` - shared storage and navigation
- `src/main/resources/view` - FXML files
- `src/main/resources/style.css` - shared styles

## Important

Do not rename shared methods without telling the group:

- FileStorageService.saveList(...)
- FileStorageService.loadList(...)
- ExpenseStorageService.loadExpenses()
- ExpenseStorageService.saveExpenses(...)
- NavigationService.goTo(...)
- Expense.getCategory()

Member 1 owns:

- User.java
- Category.java
- Login.fxml
- LoginController.java
- Categories.fxml
- CategoryController.java


## Member 3 - Add Expense & Data Persistence

### Files Created

- `controller/AddExpenseController.java`
- `service/ExpenseStorageService.java`
- `src/main/resources/view/AddExpense.fxml`

### Files Modified

- `service/FileStorageService.java`
- `style.css`

### Implemented Features

- Designed the Add Expense screen using JavaFX and FXML.
- Implemented expense name, amount, category, date, and notes fields.
- Added a CheckBox for recurring expenses.
- Loaded categories dynamically from the shared storage service.
- Implemented Save and Cancel actions using lambda expressions.
- Added property listeners for input fields.
- Used Stream API, map, sorted, and Collectors to process categories.
- Implemented required field and numeric amount validation.
- Added alerts and exception handling.
- Implemented permanent expense storage using Java Serialization.
- Handled missing and corrupted data files.
- Extended the shared CSS without replacing existing styles.
- Added English comments for code readability and team integration.

### Shared Storage Methods

General storage:

```java
FileStorageService.saveList(fileName, list);
FileStorageService.loadList(fileName, type);
```

Expense storage:

```java
ExpenseStorageService.loadExpenses();
ExpenseStorageService.saveExpenses(expenses);
```

### Storage Implementation

`UserSession` identifies the signed-in user. `UserDataPath` resolves that user's data folder, and the shared `FileStorageService` serializes and restores lists of objects.

### Testing Results

| Test | Result |
|---|---|
| Project compilation | PASS |
| Add Expense screen loading | PASS |
| Required fields validation | PASS |
| Loading saved categories | PASS |
| Saving expenses | PASS |
| Loading expenses after restart | PASS |
| Saving recurring expense status | PASS |
| Preserving previously saved expenses | PASS |
| Missing file handling | PASS |
| Corrupted file handling | PASS |
| Cancel without saving | PASS |
| Invalid and decimal amount verification | Pending confirmation |

### Integration Notes

- Member 1 can use FileStorageService to save and load users and categories.
- Member 2 can use ExpenseStorageService to load, update, and save expenses.
- Member 4 can use saved expenses for calculations and reports.
- NavigationService is integrated with the screen controllers to switch between views.
- User-specific data separation was tested with the two demo accounts listed above.
- Temporary test classes are excluded; the two demo accounts and their sample data files are included.

