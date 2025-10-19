package com.kaiburr.taskapi.util;

import java.util.regex.Pattern;

public class CommandValidator {
    // pattern to detect shell metacharacters or typical dangerous commands
    private static final Pattern DANGEROUS = Pattern.compile(
        "[;&|<>`$()\\\\]|\\b(chmod|chown|rm|curl|wget|nc|ncat|ssh|scp|python|perl|dd|mkfs|mount|ftp|telnet)\\b",
        Pattern.CASE_INSENSITIVE
    );

    // maximum allowed command length
    private static final int MAX_LENGTH = 300;

    public static boolean isValid(String command) {
        if (command == null) return false;
        String trimmed = command.trim();
        if (trimmed.isEmpty()) return false;
        if (trimmed.length() > MAX_LENGTH) return false;
        if (DANGEROUS.matcher(trimmed).find()) return false;
        return true;
    }

    public static String rejectionReason(String command) {
        if (command == null || command.trim().isEmpty()) return "command empty";
        if (command.length() > MAX_LENGTH) return "command length exceeds " + MAX_LENGTH;
        if (DANGEROUS.matcher(command).find()) return "command contains forbidden tokens or executables";
        return null;
    }
}
