import java.time.LocalDate;
import java.time.DayOfWeek;

public class DailyExpenseProductivityTracker {

    public static void main(String[] args) {

        LocalDate today = LocalDate.now();
        DayOfWeek day = today.getDayOfWeek();

        System.out.println("========================================");
        System.out.println(" DAILY EXPENSE & PRODUCTIVITY TRACKER ");
        System.out.println("========================================");
        System.out.println("Today : " + today + " (" + day + ")");
        System.out.println();

        int dailyLimit = InputHelper.getValidPositiveInt("Set DAILY expense limit: ₹");

        int savingGoal;
        while (true) {
            savingGoal = InputHelper.getValidPositiveInt("Set DAILY saving goal: ₹");
            if (savingGoal <= dailyLimit) break;
            System.out.println("⚠ INVALID SAVING GOAL");
            System.out.println("Saving goal cannot be greater than daily expense limit.\n");
        }

        UserProfile user = new UserProfile(dailyLimit, savingGoal);

        Reminder reminder = null;
        boolean hasWork = InputHelper.getValidYesNo("\nAny important work? (yes/no):");

        if (hasWork) {
            String task = InputHelper.getValidText("Task: ");
            LocalDate rDate = InputHelper.getValidFutureDate(today);
            reminder = new Reminder(task, rDate);
        }

        int ac = InputHelper.getValidPositiveInt("\nNumber of activities: ");
        Activity[] acts = new Activity[ac];

        for (int i = 0; i < ac; i++) {
            String aName = InputHelper.getValidText("Activity name: ");
            int aHours = InputHelper.getValidPositiveInt("Hours: ");
            int aRating = InputHelper.getValidRating("Rating (1-5): ");
            acts[i] = new Activity(aName, aHours, aRating);
        }

        int ec = InputHelper.getValidPositiveInt("\nNumber of expenses: ");
        Expense[] exps = new Expense[ec];

        for (int i = 0; i < ec; i++) {
            String eName = InputHelper.getValidText("Expense name: ");
            int eAmount = InputHelper.getValidPositiveInt("Amount: ₹");
            String eCategory = InputHelper.getValidText("   Category: ");
            exps[i] = new Expense(eName, eAmount, eCategory);
        }

        Report.showActivities(acts);
        Report.showExpenses(exps, today);
        Report.showSummary(user, acts, exps);
        Report.showReminder(reminder, today);
    }
}
