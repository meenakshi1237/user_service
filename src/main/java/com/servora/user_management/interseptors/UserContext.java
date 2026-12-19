package com.servora.user_management.interseptors;

import org.springframework.stereotype.Component;

@Component
public class UserContext {

    private static final ThreadLocal<LoggedInUser> USER =
            new ThreadLocal<>();

    public static void set(LoggedInUser user) {
        USER.set(user);
    }

    public static LoggedInUser get() {
        return USER.get();
    }

    public static Long getUserId() {
        return USER.get() != null
                ? USER.get().getUserId()
                : null;
    }

    public static void clear() {
        USER.remove();
    }
}