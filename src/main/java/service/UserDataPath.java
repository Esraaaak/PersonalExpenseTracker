/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author duhanasir
 */

package service;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;

public final class UserDataPath {

    // Root directory for user-specific data.
    private static final Path DATA_DIRECTORY = Paths.get("data");

    // Prevents creating instances of this utility class.
    private UserDataPath() {
    }

    // Returns a safe and unique folder name for the current user.
    private static String getUserFolderName() {

        String username = UserSession.getCurrentUsername();

        // Encode the stored username to avoid unsafe path characters.
        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(
                        username.getBytes(StandardCharsets.UTF_8)
                );
    }

    // Returns the storage directory of the authenticated user.
    public static Path getUserDirectory() {
        return DATA_DIRECTORY.resolve(getUserFolderName());
    }

    // Returns the path of a supported user-specific data file.
    public static String getFilePath(String fileName) {

        // Restrict access to supported user data files.
        if (!"expenses.dat".equals(fileName)
                && !"categories.dat".equals(fileName)
                && !"budgets.dat".equals(fileName)) {
            throw new IllegalArgumentException(
                    "Unsupported user data file."
            );
        }

        return getUserDirectory()
                .resolve(fileName)
                .toString();
    }
}
