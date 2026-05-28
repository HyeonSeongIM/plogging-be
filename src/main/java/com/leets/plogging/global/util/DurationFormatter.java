package com.leets.plogging.global.util;

import org.springframework.stereotype.Component;

@Component
public class DurationFormatter {

    public String format(Integer totalSeconds) {
        if (totalSeconds == null) return "00:00:00";
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    public double parseLowerBound(String trashAmountValue) {
        if (trashAmountValue == null) return 0.0;
        String trimmed = trashAmountValue.trim();
        if (trimmed.contains("-")) {
            try {
                return Double.parseDouble(trimmed.split("-")[0].trim());
            } catch (NumberFormatException e) {
                return 0.0;
            }
        }
        try {
            return Double.parseDouble(trimmed);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
