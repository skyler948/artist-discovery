package input;

import manager.QuestionManager;

import java.util.Locale;

public class Validation {

    public static final byte INVALID = -1;

    public static final byte YES = 1;
    public static final byte NO = 0;

    private static final byte
            MONDAY = 0,
            TUESDAY = 1,
            WEDNESDAY = 2,
            THURSDAY = 3,
            FRIDAY = 4,
            SATURDAY = 5,
            SUNDAY = 6;

    /**
     * Checks if a value is between zero (inclusive) and a maximum
     * @param input the input string to be converted to a numerical value
     * @param maxValue the maximum value (exclusive)
     * @return the input value as a byte if input is valid and -1 if the input is invalid
     */
    public static byte validateInput(String input, byte maxValue) {
        byte value;

        try {
            value = Byte.parseByte(input);
        } catch (NumberFormatException e) {
            return INVALID;
        }

        if (value <= 0 || value > maxValue) return INVALID;

        return value;
    }

    /**
     * Checks if a value is between zero (exclusive) and a maximum, has special accommodations for y/n and days of the week
     * @param input the input string to be converted to a numerical value
     * @param maxValue the maximum value (exclusive). If maxValue = 1, y/n can be used for input
     * @param question the question to check if y/n or days of the week can be used. If question = 1, days of the week can be used for input
     * @return the input value as a byte if input is valid and -1 if the input is invalid
     */
    public static byte validateInput(String input, byte maxValue, byte question) {
        byte value;

        try {
            value = Byte.parseByte(input);
        } catch (NumberFormatException e) {
            if (question == QuestionManager.DAY_QUESTION) {
                return convertDays(input);
            }

            if (input.equals("n") && (maxValue == 1)) {
                return NO;
            } else if (input.equals("y") && (maxValue == 1)) {
                return YES;
            }

            return INVALID;
        }

        if (value < 0 || value > maxValue) return INVALID;

        return value;
    }

    /**
     * Returns a numerical value from a day of the week (case-insensitive)
     * @param day the day as a String
     * @return a byte value if day is valid (ex: m, mon, monday = 0; su, sun, sunday = 6). Will return -1 if the input is invalid
     */
    private static byte convertDays(String day) {
        return switch (day.toLowerCase(Locale.ROOT).trim()) {
            case "monday",
                 "mon",
                 "m" -> MONDAY;
            case "tuesday",
                 "tues", "tue",
                 "tu" -> TUESDAY;
            case "wednesday",
                 "wed",
                 "w" -> WEDNESDAY;
            case "thursday",
                 "thurs", "thu",
                 "th" -> THURSDAY;
            case "friday",
                 "fri",
                 "f" -> FRIDAY;
            case "saturday",
                 "sat",
                 "sa" -> SATURDAY;
            case "sunday",
                 "sun",
                 "su" -> SUNDAY;
            default -> Validation.INVALID;
        };
    }

}
