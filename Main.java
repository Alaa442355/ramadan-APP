import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static String userName = "";

    public static void main(String[] args) {
        printWelcome();
        getUserName();
        mainMenu();
    }

    static void printWelcome() {
        clearScreen();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║      Ramadan Assistant 1447 / 2026       ║");
        System.out.println("║          Your Ramadan Companion          ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();
        pressEnter();
    }

    static void getUserName() {
        System.out.print("  Welcome! Enter your name: ");
        userName = sc.nextLine().trim();
        if (userName.isEmpty()) userName = "Friend";
        System.out.println("\n  Ramadan Kareem, " + userName + "!\n");
        pressEnter();
    }

    static void mainMenu() {
        while (true) {
            clearScreen();
            printHeader("Main Menu");
            System.out.println("  [1]  Calculate Zakat");
            System.out.println("  [2]  Daily Sadakat (Charity) Plan");
            System.out.println("  [3]  Quran Completion Tracker");
            System.out.println("  [4]  My Ramadan Goals");
            System.out.println("  [0]  Exit");
            printDivider();
            System.out.print("  Your choice: ");

            String input = sc.nextLine().trim();

            switch (input) {
                case "1": zakatMenu();      break;
                case "2": sadakatMenu();    break;
                case "3": quranMenu();      break;
                case "4": goalsMenu();      break;
                case "0": exitApp(); return;
                default:  invalidChoice();  break;
            }
        }
    }

    static void zakatMenu() {
        while (true) {
            clearScreen();
            printHeader("Calculate Zakat");
            System.out.println("  [1]  Zakat on Money (Bank Savings)");
            System.out.println("  [2]  Zakat on Gold & Silver");
            System.out.println("  [3]  Zakat on Trade Goods");
            System.out.println("  [4]  Calculate ALL Zakat at Once");
            System.out.println("  [0]  Back");
            printDivider();
            System.out.print("  Your choice: ");

            String input = sc.nextLine().trim();

            switch (input) {
                case "1": calculateMoneyZakat(); break;
                case "2": calculateGoldZakat();  break;
                case "3": calculateTradeZakat(); break;
                case "4": calculateAllZakat();   break;
                case "0": return;
                default:  invalidChoice();       break;
            }
        }
    }

    static void calculateAllZakat() {
        clearScreen();
        printHeader("Full Zakat Calculator");

        double goldPrice = getPositiveDouble("Gold price per gram (EGP): ");
        double nisab     = 85 * goldPrice;

        System.out.printf("%n  Nisab = %.0f EGP  (85 grams of gold)%n", nisab);
        printDivider();

        double bankMoney  = getPositiveDouble("Money in bank / cash (EGP): ");
        double goldGrams  = getPositiveDouble("Weight of gold you own (grams): ");
        double tradeGoods = getPositiveDouble("Value of trade goods (EGP): ");
        double debts      = getPositiveDouble("Debts to deduct (EGP): ");

        double goldValue   = goldGrams * goldPrice;
        double totalAssets = bankMoney + goldValue + tradeGoods;
        double netAssets   = totalAssets - debts;

        clearScreen();
        printHeader("Zakat Report - " + userName);

        System.out.printf("  Bank Money          = %,12.0f EGP%n", bankMoney);
        System.out.printf("  Gold Value          = %,12.0f EGP  (%.0f g x %.0f)%n", goldValue, goldGrams, goldPrice);
        System.out.printf("  Trade Goods         = %,12.0f EGP%n", tradeGoods);
        System.out.printf("  Debts Deducted      = %,12.0f EGP%n", debts);
        printDivider();
        System.out.printf("  Net Assets          = %,12.0f EGP%n", netAssets);
        System.out.printf("  Nisab               = %,12.0f EGP%n", nisab);
        printDivider();

        if (netAssets >= nisab) {
            double zakatMoney  = bankMoney  * 0.025;
            double zakatGold   = goldValue  * 0.025;
            double zakatTrade  = tradeGoods * 0.025;
            double totalZakat  = zakatMoney + zakatGold + zakatTrade;

            System.out.println("  [OK] Nisab reached - Zakat is due!");
            printDivider();
            System.out.printf("  Zakat on Money      = %,12.0f EGP%n", zakatMoney);
            System.out.printf("  Zakat on Gold       = %,12.0f EGP%n", zakatGold);
            System.out.printf("  Zakat on Trade      = %,12.0f EGP%n", zakatTrade);
            printDivider();
            System.out.printf("  TOTAL ZAKAT DUE     = %,12.0f EGP%n", totalZakat);
            System.out.println();
            System.out.println("  May Allah accept from you, " + userName + "!");
        } else {
            System.out.printf("  [X] Nisab NOT reached. Still need %.0f EGP%n", nisab - netAssets);
        }

        printDivider();
        pressEnter();
    }

    static void calculateMoneyZakat() {
        clearScreen();
        printHeader("Zakat on Money");
        double goldPrice = getPositiveDouble("Gold price per gram (EGP): ");
        double nisab     = 85 * goldPrice;
        double amount    = getPositiveDouble("Your savings (EGP): ");

        System.out.println();
        if (amount >= nisab) {
            System.out.printf("  [OK] Nisab reached (%.0f EGP)%n", nisab);
            System.out.printf("  Zakat Due = %.0f EGP%n", amount * 0.025);
        } else {
            System.out.printf("  [X] Nisab NOT reached. Nisab = %.0f EGP%n", nisab);
        }
        pressEnter();
    }

    static void calculateGoldZakat() {
        clearScreen();
        printHeader("Zakat on Gold");
        double grams     = getPositiveDouble("Weight of gold (grams): ");
        double goldPrice = getPositiveDouble("Price per gram (EGP): ");
        double value     = grams * goldPrice;

        System.out.println();
        if (grams >= 85) {
            System.out.printf("  [OK] Nisab reached (85 grams)%n");
            System.out.printf("  Gold Value = %.0f EGP%n", value);
            System.out.printf("  Zakat Due  = %.0f EGP%n", value * 0.025);
        } else {
            System.out.printf("  [X] You have %.0f grams. Nisab = 85 grams%n", grams);
        }
        pressEnter();
    }

    static void calculateTradeZakat() {
        clearScreen();
        printHeader("Zakat on Trade");
        double goldPrice = getPositiveDouble("Gold price per gram (EGP): ");
        double nisab     = 85 * goldPrice;
        double goods     = getPositiveDouble("Value of trade goods (EGP): ");

        System.out.println();
        if (goods >= nisab) {
            System.out.printf("  [OK] Nisab reached%n");
            System.out.printf("  Zakat Due = %.0f EGP%n", goods * 0.025);
        } else {
            System.out.printf("  [X] Nisab NOT reached (%.0f EGP)%n", nisab);
        }
        pressEnter();
    }

    static void sadakatMenu() {
        clearScreen();
        printHeader("Ramadan Charity Plan");

        double budget = getPositiveDouble("Total charity budget for Ramadan (EGP): ");
        int    today  = getIntInRange("Today's day in Ramadan (1-30): ", 1, 30);

        double lastTenNights = budget * 0.50;
        double regularDays   = budget * 0.40;
        double laylatAlQadr  = budget * 0.10;

        double dailyRegular  = regularDays / 20;
        double dailyLastTen  = lastTenNights / 10;

        String[] types = {
            "Feed a fasting person",
            "Ongoing charity (Sadaka Garia)",
            "Clothe someone in need",
            "Support a family",
            "Support a student"
        };

        clearScreen();
        printHeader("Your Daily Charity Plan");
        System.out.printf("  Total Budget        = %,.0f EGP%n", budget);
        System.out.printf("  First 20 days       = %,.0f EGP  (%.0f EGP/day)%n", regularDays, dailyRegular);
        System.out.printf("  Last 10 nights      = %,.0f EGP  (%.0f EGP/day)%n", lastTenNights, dailyLastTen);
        System.out.printf("  Laylat Al-Qadr (27) = %,.0f EGP%n", laylatAlQadr);
        printDivider();

        System.out.println("  Upcoming days:");
        System.out.println();

        for (int day = today; day <= Math.min(today + 5, 30); day++) {
            double amount = (day <= 20) ? dailyRegular : dailyLastTen;
            if (day == 27) amount += laylatAlQadr;
            String type = types[(day - 1) % types.length];
            String star = (day >= 21) ? "* " : "  ";
            System.out.printf("  %sDay %2d: %,.0f EGP  -> %s%n", star, day, amount, type);
        }

        if (today < 30) System.out.println("  ...");
        System.out.println();
        System.out.println("  (* = Last 10 nights - double the reward!)");
        printDivider();
        pressEnter();
    }

    static void quranMenu() {
        clearScreen();
        printHeader("Quran Completion Tracker");
        System.out.println("  [1] Complete in 30 days  (1 juz/day)");
        System.out.println("  [2] Complete in 15 days  (2 juz/day)");
        System.out.println("  [3] Complete in 10 days  (3 juz/day)");
        printDivider();

        int plan    = getIntInRange("  Choose your plan: ", 1, 3);
        int today   = getIntInRange("  Today in Ramadan (1-30): ", 1, 30);
        int reached = getIntInRange("  Which juz have you reached? (1-30): ", 1, 30);

        int[] targets  = {1, 2, 3};
        int   target   = targets[plan - 1];
        int   expected = Math.min(today * target, 30);
        int   diff     = expected - reached;

        clearScreen();
        printHeader("Quran Progress Report");
        System.out.println("  Plan        : Complete in " + (30 / target) + " days");
        System.out.println("  Should be at: Juz " + expected);
        System.out.println("  Currently at: Juz " + reached);
        printDivider();

        System.out.print("  Progress: ");
        System.out.println(getProgressBar(reached, 30, 20) + "  Juz " + reached + "/30");
        printDivider();

        if      (diff == 0)  System.out.println("  PERFECT! Right on schedule!");
        else if (diff < 0)   System.out.println("  AHEAD by " + Math.abs(diff) + " juz! Keep it up!");
        else {
            System.out.println("  Behind by " + diff + " juz.");
            System.out.println("  Tip: Read " + (diff / 3 + 1) + " extra juz/day to catch up in 3 days.");
        }

        printDivider();
        pressEnter();
    }

    static void goalsMenu() {
        String[] goals   = {"Taraweeh prayer daily", "Complete Quran", "Daily charity", "Fajr in mosque"};
        int[]    targets = {30, 30, 30, 30};
        int[]    done    = {0, 0, 0, 0};

        while (true) {
            clearScreen();
            printHeader("My Ramadan Goals");

            for (int i = 0; i < goals.length; i++) {
                System.out.printf("[%d]%s%n%s%d/%d%n%n",
                    (i + 1), goals[i],
                    getProgressBar(done[i], targets[i], 10),
                    done[i], targets[i]);
            }
            System.out.println("  [0] Back");
            printDivider();
            System.out.print("  Choose goal to update: ");

            String input = sc.nextLine().trim();
            if (input.equals("0")) return;

            try {
                int choice = Integer.parseInt(input) - 1;
                if (choice >= 0 && choice < goals.length) {
                    System.out.print("  How many days completed for '" + goals[choice] + "'? ");
                    try {
                        int val = Integer.parseInt(sc.nextLine().trim());
                        if (val >= 0 && val <= targets[choice]) {
                            done[choice] = val;
                            System.out.println("  Updated successfully!");
                        } else {
                            System.out.println("  Invalid number!");
                        }
                    } catch (NumberFormatException e) {
                        invalidChoice();
                    }
                    pressEnter();
                }
            } catch (NumberFormatException e) {
                invalidChoice();
            }
        }
    }
    static void printHeader(String title) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.printf( "║  %-40s║%n", title);
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();
    }

    static void printDivider() {
        System.out.println("  ------------------------------------------");
    }

    static void pressEnter() {
        System.out.print("\n  Press Enter to continue...");
        sc.nextLine();
        
    }

    static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void invalidChoice() {
        System.out.println("  Invalid choice! Please try again.");
    }

    static void exitApp() {
        clearScreen();
        printHeader("Goodbye!");
        System.out.println("  May Allah accept from you, " + userName + ".");
        System.out.println("  Kol Aam wa anta/y bekhair!");
        printDivider();
    }

    static double getPositiveDouble(String prompt) {
        while (true) {
            System.out.print("  " + prompt);
            try {
                double val = Double.parseDouble(sc.nextLine().trim());
                if (val >= 0) return val;
                System.out.println("  Please enter a positive number!");
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input! Please enter a number.");
            }
        }
    }

    static int getIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print("  " + prompt);
            try {
                int val = Integer.parseInt(sc.nextLine().trim());
                if (val >= min && val <= max) return val;
                System.out.println("  Please enter a number between " + min + " and " + max);
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input! Please enter a number.");
            }
        }
    }

    static String getProgressBar(int current, int total, int width) {
        int filled = (total == 0) ? 0 : (int) ((current / (double) total) * width);
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < width; i++) bar.append(i < filled ? "#" : ".");
        bar.append("] ").append(total == 0 ? 0 : current * 100 / total).append("%");
        return bar.toString();
    }
}
