import java.time.LocalDate;

class Report {

    static void showActivities(Activity[] acts) {
        System.out.println("\n========= ACTIVITY TABLE =========");
        System.out.println("| Activity | Hours | Rating | Time |");
        System.out.println("-----------------------------------");
        for (int i = 0; i < acts.length; i++) {
            System.out.println("| " + acts[i].name + " | " + acts[i].hours +
                    " | " + acts[i].rating + " | " + acts[i].time + " |");
        }
    }

    static void showExpenses(Expense[] exps, LocalDate today) {
        System.out.println("\n========= EXPENSE TABLE =========");
        System.out.println("| Expense | Amount | Date | Time |");
        System.out.println("-----------------------------------");
        for (int i = 0; i < exps.length; i++) {
            System.out.println("| " + exps[i].name + " | ₹" + exps[i].amount +
                    " | " + today + " | " + exps[i].time + " |");
        }
    }

    // Overloaded method (not used)
    static void showSummary(UserProfile user) {
    }

    // Actual method used
    static void showSummary(UserProfile user, Activity[] acts, Expense[] exps) {
        int totalExpense = 0;
        int ratingSum = 0;

        for (int i = 0; i < exps.length; i++) totalExpense += exps[i].amount;
        for (int i = 0; i < acts.length; i++) ratingSum += acts[i].rating;

        int avgRating = ratingSum / acts.length;
        int saved = user.dailyLimit - totalExpense;

        System.out.println("\n========= SUMMARY =========");
        System.out.println("Total Expense Today : ₹" + totalExpense);
        System.out.println("Daily Limit         : ₹" + user.dailyLimit);
        System.out.println("Average Productivity: " + avgRating + "/5");

        if (totalExpense <= user.dailyLimit)
            System.out.println("✔ Expense under control.");
        else
            System.out.println("❌ Expense exceeded limit.");

        System.out.println("\n========= SAVING STATUS =========");
        System.out.println("Daily Saving Goal : ₹" + user.savingGoal);
        System.out.println("Amount Saved Today: ₹" + saved);

        if (saved >= user.savingGoal)
            System.out.println("🎯 Goal Achieved!");
        else
            System.out.println("⚠ Saving goal not achieved.");
    }

    static void showReminder(Reminder r, LocalDate today) {
        if (r == null) return;

        if (r.date.equals(today.plusDays(1))) {
            System.out.println("\n========= IMPORTANT REMINDER =========");
            System.out.println("➡ " + r.task);
        } else {
            System.out.println("\nℹ Reminder saved for future date.");
        }
    }
}
