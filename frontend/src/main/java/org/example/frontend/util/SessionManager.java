package org.example.frontend.util;

import org.example.frontend.model.UserModel;

public final class SessionManager {

    private static UserModel currentUser;

    private SessionManager() {
    }

    public static void startSession(UserModel user) {
        currentUser = user;
    }

    public static UserModel getCurrentUser() {
        return currentUser;
    }

    public static String getAuthToken() {
        return currentUser != null ? currentUser.getToken() : null;
    }

    public static boolean isAuthenticated() {
        return currentUser != null && currentUser.getToken() != null;
    }

    public static void clearSession() {
        currentUser = null;
    }
}
