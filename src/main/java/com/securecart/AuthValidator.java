package com.securecart;

public class AuthValidator {

    public static boolean isValid(String username, String password,
                                  String validUser, String validPassword) {
        return username != null && password != null
                && validUser != null && validPassword != null
                && validUser.equals(username)
                && validPassword.equals(password);
    }
}
