
package controller;

// @author Shaima

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import model.Expense;
import service.ExpenseStorageService;
import service.NavigationService;
import service.UserSession;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class DashboardController {

    @FXML private Label totalExpensesLabel;
    @FXML private Label monthlyExpensesLabel;
    @FXML private Label expenseCountLabel;
    @FXML private ListView<String> recentExpensesListView;

    @FXML
    public void initialize() {
        refreshDashboard();
    }

    public void refreshDashboard() {
        List<Expense> expenses = ExpenseStorageService.loadExpenses();

        double totalExpenses = 0;
        double monthlyExpenses = 0;

        LocalDate today = LocalDate.now();

        for (Expense expense : expenses) {
            totalExpenses += expense.getAmount();

            if (expense.getDate() != null
                    && expense.getDate().getMonthValue() == today.getMonthValue()
                    && expense.getDate().getYear() == today.getYear()) {
                monthlyExpenses += expense.getAmount();
            }
        }

        totalExpensesLabel.setText(String.format("%.2f", totalExpenses));
        monthlyExpensesLabel.setText(String.format("%.2f", monthlyExpenses));
        expenseCountLabel.setText(String.valueOf(expenses.size()));

        List<String> recentExpenses = expenses.stream()
                .sorted(Comparator.comparing(
                        Expense::getDate,
                        Comparator.nullsLast(Comparator.reverseOrder())))
                .limit(5)
                .map(expense -> expense.getName()
                        + " | " + String.format("%.2f", expense.getAmount())
                        + " | " + expense.getDate())
                .collect(Collectors.toList());

        recentExpensesListView.setItems(
                FXCollections.observableArrayList(recentExpenses));
    }

    @FXML
    private void openExpenses(ActionEvent event) {
        NavigationService.goTo(event, "/view/Expenses.fxml", "Expenses");
    }

    @FXML
    private void openAddExpense(ActionEvent event) {
        NavigationService.goTo(event, "/view/AddExpense.fxml", "Add Expense");
    }

    @FXML
    private void openCategories(ActionEvent event) {
        NavigationService.goTo(event, "/view/Categories.fxml", "Categories");
    }

    @FXML
    private void openBudget(ActionEvent event) {
        NavigationService.goTo(event, "/view/Budget.fxml", "Budget");
    }

    @FXML
    private void openCategoriesBudget(ActionEvent event) {
        NavigationService.goTo(
                event,
                "/view/CategoriesBudget.fxml",
                "Categories & Budget"
        );
    }

    @FXML
    private void openReports(ActionEvent event) {
        NavigationService.goTo(event, "/view/Reports.fxml", "Reports");
    }

    @FXML
    private void handleLogout(ActionEvent event) {

        // Clear the centralized user session on logout.
        UserSession.clearSession();

        NavigationService.goTo(event, "/view/Login.fxml", "Login");
    }
}
