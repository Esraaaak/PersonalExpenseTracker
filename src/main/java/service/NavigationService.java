package service;

// @author Shaima

import com.mycompany.personalexpensetrackerr.App;
import java.io.IOException;
import javafx.event.ActionEvent;

public class NavigationService {

    public static void goTo(ActionEvent event, String fxmlPath, String title) {
        try {
            App.setRoot(fxmlPath, title);
        } catch (IOException e) {
            System.err.println("Unable to navigate to: " + fxmlPath);
            e.printStackTrace();
        }
    }

    public static void navigateTo(String fxmlPath) {
        try {
            App.setRoot(fxmlPath);
        } catch (IOException e) {
            System.err.println("Unable to navigate to: " + fxmlPath);
            e.printStackTrace();
        }
    }
}
