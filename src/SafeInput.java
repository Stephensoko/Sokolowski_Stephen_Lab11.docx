import java.util.Scanner;

public class SafeInput {
    private static final Scanner in = new Scanner(System.in);

    public static String getNonZeroLenString(String prompt) {
        String retString;

        do {
            System.out.print(prompt + ": ");
            retString = in.nextLine().trim();
        } while (retString.isEmpty());

        return retString;
    }

    public static String getRegExString(String prompt, String regEx) {
        String input;

        while (true) {
            System.out.print(prompt + ": ");
            input = in.nextLine();

            if (input.matches(regEx)) {
                return input;
            } else {
                System.out.println("Invalid input. Try again.");
            }
        }
    }

    public static int getRangedInt(String prompt, int low, int high) {
        int num;

        while (true) {
            System.out.print(prompt + " (" + low + "-" + high + "): ");

            if (in.hasNextInt()) {
                num = in.nextInt();
                in.nextLine(); // clear buffer

                if (num >= low && num <= high) {
                    return num;
                }
            } else {
                in.nextLine(); // clear invalid input
            }

            System.out.println("Invalid number. Try again.");
        }
    }

    public static boolean getYNConfirm(String prompt) {
        String input;

        while (true) {
            System.out.print(prompt + " (Y/N): ");
            input = in.nextLine().trim().toUpperCase();

            if (input.equals("Y") || input.equals("N")) {
                return input.equals("Y");
            }

            System.out.println("Invalid input. Enter Y or N.");
        }
    }
}
