package controller;

// @author Shaima

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import model.Budget;
import model.Expense;
import service.BudgetStorageService;
import service.ExpenseStorageService;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javafx.scene.control.ProgressBar;

public class BudgetController {

    @FXML private TextField budgetField;
    @FXML private Label totalSpentLabel;
    @FXML private Label remainingLabel;
    @FXML private Label percentageLabel;
    @FXML private Label statusLabel;
    @FXML private Button saveButton;

    @FXML private ProgressBar budgetProgressBar;
    
    private List<Budget> budgets;
    private int currentMonth;
    private int currentYear;

    @FXML
    public void initialize() {
        currentMonth = LocalDate.now().getMonthValue();
        currentYear = LocalDate.now().getYear();

        budgets = new ArrayList<>(BudgetStorageService.loadBudgets());

        loadCurrentBudget();
        refreshBudgetSummary();
    }

    private void loadCurrentBudget() {
        for (Budget budget : budgets) {
            if (budget.getMonth() == currentMonth
                    && budget.getYear() == currentYear) {
                budgetField.setText(String.valueOf(budget.getAmount()));
                return;
            }
        }
    }

    @FXML
    private void handleSaveBudget() {
        try {
            double amount = Double.parseDouble(budgetField.getText().trim());

            if (!Double.isFinite(amount) || amount <= 0) {
                showAlert("Invalid Budget",
                        "Budget must be a valid number greater than zero.");
                return;
            }

            budgets.removeIf(budget ->
                    budget.getMonth() == currentMonth
                    && budget.getYear() == currentYear);

            budgets.add(new Budget(currentMonth, currentYear, amount));

            BudgetStorageService.saveBudgets(budgets);

            statusLabel.setText("Budget saved successfully.");
            refreshBudgetSummary();

        } catch (NumberFormatException e) {
            showAlert("Invalid Input",
                    "Please enter a valid budget amount.");
        } catch (IOException e) {
            showAlert("Save Error",
                    "Unable to save the budget.");
        }
    }

    private void refreshBudgetSummary() {
        double totalSpent = 0;
        double budgetAmount = 0;

        for (Expense expense : ExpenseStorageService.loadExpenses()) {
            if (expense.getDate() != null
                    && expense.getDate().getMonthValue() == currentMonth
                    && expense.getDate().getYear() == currentYear) {
                totalSpent += expense.getAmount();
            }
        }

        for (Budget budget : budgets) {
            if (budget.getMonth() == currentMonth
                    && budget.getYear() == currentYear) {
                budgetAmount = budget.getAmount();
                break;
            }
        }

        double remaining = budgetAmount - totalSpent;
        double percentage = budgetAmount > 0
                ? (totalSpent / budgetAmount) * 100 : 0;

        totalSpentLabel.setText(String.format("%.2f", totalSpent));
        remainingLabel.setText(String.format("%.2f", remaining));
        percentageLabel.setText(String.format("%.1f%%", percentage));

         double progress = Math.min(percentage / 100.0, 1.0);
        budgetProgressBar.setProgress(progress);

        if (budgetAmount == 0) {
            statusLabel.setText("Set a budget to track your spending.");
        } else if (remaining < 0) {
            statusLabel.setText("Warning: You exceeded your budget!");
        } else {
            statusLabel.setText("You are within your budget.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
