
package service;

// @author Shaima

import model.Budget;
import java.io.IOException;
import java.util.List;

public class BudgetStorageService {

    private static final String FILE_NAME = "budgets.dat";

    public static void saveBudgets(List<Budget> budgets)
            throws IOException {

        FileStorageService.saveList(FILE_NAME, budgets);
    }

    public static List<Budget> loadBudgets() {

        try {
            return FileStorageService.loadList(
                    FILE_NAME, Budget.class);

        } catch (IOException | ClassNotFoundException e) {

            throw new IllegalStateException(
                    "Unable to load budgets.", e);
        }
    }
}
