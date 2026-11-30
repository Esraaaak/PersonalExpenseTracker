
package controller;

// @author Shaima

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import service.NavigationService;

public class NavigationController {

    @FXML
    private void goToDashboard(ActionEvent event) {
        NavigationService.goTo(event, "/view/Dashboard.fxml", "Dashboard");
    }
}
