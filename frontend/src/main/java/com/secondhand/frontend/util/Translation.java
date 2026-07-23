package com.secondhand.frontend.util;

import com.secondhand.frontend.enums.ProductCondition;

public class Translation {
    public static String getConditionLabel(ProductCondition condition) {
        if (condition == null) return "نامشخص";
        return switch (condition) {
            case NEW -> "نو";
            case LIKE_NEW -> "در حد نو";
            case GOOD -> "خوب";
            case FAIR -> "کارکرده";
            case POOR -> "خراب / نیازمند تعمیر";
            default -> condition.name();
        };
    }
}
