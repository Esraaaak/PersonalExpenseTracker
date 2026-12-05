
package service;

import model.User;

// Manages the currently logged-in user session.
public final class UserSession {

    // Stores the currently authenticated user.
    private static User currentUser;

    // Prevents creating instances of this utility class.
    private UserSession() {
    }

    // Sets the current user after successful login.
    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    // Returns the currently logged-in user.
    public static User getCurrentUser() {
        return currentUser;
    }

    // Checks whether a user is currently logged in.
    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    // Returns the username for user-specific data storage.
    // Throws an exception if no active session exists.
    public static String getCurrentUsername() {
        if (!isLoggedIn()) {
            throw new IllegalStateException(
                    "No user is currently logged in."
            );
        }

        return currentUser.getUsername();
    }

    // Clears the current session when the user logs out.
    public static void clearSession() {
        currentUser = null;
    }
}

