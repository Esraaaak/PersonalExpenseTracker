
package service;

// @author Shaima

import model.Budget;
import java.io.IOException;
import java.util.List;

public class BudgetStorageService {

    private static final String FILE_NAME = "budgets.dat";

    // Save budgets for the current user.
    public static void saveBudgets(List<Budget> budgets)
            throws IOException {

        FileStorageService.saveList(
                UserDataPath.getFilePath(FILE_NAME),
                budgets);
    }

    // Load budgets for the current user.
    public static List<Budget> loadBudgets() {

        try {
            return FileStorageService.loadList(
                    UserDataPath.getFilePath(FILE_NAME),
                    Budget.class);

        } catch (IOException | ClassNotFoundException e) {

            throw new IllegalStateException(
                    "Unable to load budgets.", e);
        }
    }
}
