package com.secondhand.frontend.session;

public class SessionManager {

    private static String username;
    private static String token;
    private static Long id;

    //getter and setter method

    public static Long getId() {
        return id;
    }

    public static void setId(Long id) {
        SessionManager.id = id;
    }

    public static String getToken() {
        return token;
    }

    public static void setToken(String token) {
        SessionManager.token = token;
    }

    public static String getUsername() {
        return username;
    }

    public static void setUsername(String username) {
        SessionManager.username = username;
    }

    public static void clearSession() {
        id = null;
        username = null;
        token = null;
    }
}
