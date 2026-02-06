import java.util.Scanner;
import java.time.LocalDate;

class InputHelper {

    static final Scanner sc = new Scanner(System.in);

    static int getValidPositiveInt(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();

            boolean isNumber = true;
            for (int i = 0; i < input.length(); i++) {
                if (!Character.isDigit(input.charAt(i))) {
                    isNumber = false;
                    break;
                }
            }

            if (!isNumber || input.length() == 0) {
                System.out.println("⚠ Enter a valid number.");
                continue;
            }

            int val = Integer.parseInt(input);
            if (val >= 0) return val;

            System.out.println("⚠ Enter a positive number.");
        }
    }

    static int getValidRating(String msg) {
        while (true) {
            int val = getValidPositiveInt(msg);
            if (val >= 1 && val <= 5) return val;
            System.out.println("⚠ Rating must be between 1 and 5.");
        }
    }

    static boolean getValidYesNo(String msg) {
        while (true) {
            System.out.print(msg + " ");
            String input = sc.nextLine().trim().toLowerCase();
            if (input.equals("yes")) return true;
            if (input.equals("no")) return false;
            System.out.println("⚠ Invalid input. Please enter yes or no.");
        }
    }

    static String getValidText(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();

            boolean hasLetter = false;
            for (int i = 0; i < input.length(); i++) {
                if (Character.isLetter(input.charAt(i))) {
                    hasLetter = true;
                    break;
                }
            }

            if (hasLetter) return input;
            System.out.println("⚠ Invalid input. Please enter valid text.");
        }
    }

    // 🔒 FULL VALIDATION – NO OUTPUT CHANGE
    static LocalDate getValidFutureDate(LocalDate today) {
        while (true) {
            System.out.print("Date (YYYY-MM-DD): ");
            String input = sc.nextLine().trim();

            // Format check
            if (input.length() != 10 || input.charAt(4) != '-' || input.charAt(7) != '-') {
                showDateError();
                continue;
            }

            String yStr = input.substring(0, 4);
            String mStr = input.substring(5, 7);
            String dStr = input.substring(8, 10);

            if (!allDigits(yStr) || !allDigits(mStr) || !allDigits(dStr)) {
                showDateError();
                continue;
            }

            int year = Integer.parseInt(yStr);
            int month = Integer.parseInt(mStr);
            int day = Integer.parseInt(dStr);

            if (month < 1 || month > 12) {
                showDateError();
                continue;
            }

            int[] daysInMonth = {
                    31, 28, 31, 30, 31, 30,
                    31, 31, 30, 31, 30, 31
            };

            boolean leap =
                    (year % 400 == 0) ||
                            (year % 4 == 0 && year % 100 != 0);

            if (leap) daysInMonth[1] = 29;

            if (day < 1 || day > daysInMonth[month - 1]) {
                showDateError();
                continue;
            }

            LocalDate date = LocalDate.of(year, month, day);

            if (!date.isAfter(today)) {
                showDateError();
                continue;
            }

            return date;
        }
    }

    // 🔧 helpers (silent, no output change)
    static boolean allDigits(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) return false;
        }
        return true;
    }

    static void showDateError() {
        System.out.println("⚠ INVALID DATE ENTERED");
        System.out.println("Please enter a valid future date.\n");
    }
}
