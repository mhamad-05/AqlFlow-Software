// Tracks the authenticated user within the desktop client.
package org.example.frontend.util;

import org.example.frontend.model.UserModel;

// Maintains simple session state for controllers.
public final class SessionManager {

    private static UserModel currentUser;

    private SessionManager() {
    }

    // Stores the signed-in user details.
    public static void startSession(UserModel user) {
        currentUser = user;
    }

    // Provides access to the active user model.
    public static UserModel getCurrentUser() {
        return currentUser;
    }

    // Retrieves the token if one has been issued.
    public static String getAuthToken() {
        return currentUser != null ? currentUser.getToken() : null;
    }

    // Indicates whether a user is currently authenticated.
    public static boolean isAuthenticated() {
        return currentUser != null && currentUser.getToken() != null;
    }

    // Clears all stored session information.
    public static void clearSession() {
        currentUser = null;
    }
}
