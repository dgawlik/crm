package com.dgawlik.crm.common;

import java.math.BigDecimal;
import java.util.regex.Pattern;

public final class CrmInput {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

    private CrmInput() {
    }

    public static String requiredText(String value, String field, int maximumLength) {
        if (value == null || value.isBlank()) {
            throw CrmException.validation(field + " is required.");
        }
        String normalized = value.trim();
        if (normalized.length() > maximumLength) {
            throw CrmException.validation(field + " must not exceed " + maximumLength + " characters.");
        }
        return normalized;
    }

    public static String email(String value) {
        String normalized = requiredText(value, "email", 320).toLowerCase(java.util.Locale.ROOT);
        if (!EMAIL_PATTERN.matcher(normalized).matches()) {
            throw CrmException.validation("email must be a valid email address.");
        }
        return normalized;
    }

    public static BigDecimal positiveAmount(BigDecimal value, String field) {
        if (value == null || value.signum() <= 0) {
            throw CrmException.validation(field + " must be greater than zero.");
        }
        if (value.scale() > 2) {
            throw CrmException.validation(field + " must use no more than two decimal places.");
        }
        if (value.precision() > 19) {
            throw CrmException.validation(field + " must not exceed 19 digits.");
        }
        return value;
    }
}

