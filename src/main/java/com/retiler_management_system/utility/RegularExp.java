package com.retiler_management_system.utility;

import java.util.regex.Pattern;

public class RegularExp {
    final static String USER_NAME = "^[\\w#@$]{4,}";
    final static String PASSWORD = "^[\\w#@$]{8,16}$";
    final static String EMAIL = "^[\\w.-]+@[\\w-]+\\.+[a-zA-Z]{2,}$";

    public static boolean validateUsername (String username)
     {
        return Pattern.matches(USER_NAME, username);
     }

    public static boolean validatePassword (String password)
    {
        return Pattern.matches(PASSWORD, password);
    }
    public static boolean validateEmail (String email)
    {
        return Pattern.matches(EMAIL, email);
    }
}
