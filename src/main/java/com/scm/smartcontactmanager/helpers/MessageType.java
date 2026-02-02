package com.scm.smartcontactmanager.helpers;

public enum MessageType {

    blue("text-blue-800 bg-blue-50 border border-blue-300 dark:bg-blue-800 dark:text-blue-400 dark:border-blue-800"),
    red("text-red-800 bg-red-50 border border-red-300 dark:bg-red-800 dark:text-red-400 dark:border-red-800"),
    green("text-green-800 bg-green-50 border border-green-300 dark:bg-green-800 dark:text-green-400 dark:border-green-800"),
    yellow("text-yellow-800 bg-yellow-50 border border-yellow-300 dark:bg-yellow-800 dark:text-yellow-400 dark:border-yellow-800");

    private final String classes;

    MessageType(String classes) {
        this.classes = classes;
    }

    public String getClasses() {
        return classes;
    }
}
