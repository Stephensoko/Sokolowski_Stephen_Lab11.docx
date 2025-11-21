import java.util.ArrayList;

public class ListMaker {
    private static final ArrayList<String> list = new ArrayList<>();

    public static void main(String[] args) {
        String menu = "A - Add  D - Delete  I - Insert  P - Print  Q - Quit";
        boolean done = false;

        while(!done) {
            displayList();
            System.out.println(menu);

            String choice = SafeInput.getRegExString("Enter a command", "[AaDdIiPpQq]");

            switch (choice.toUpperCase()) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":
                    printList();
                    break;
                case "Q":
                    if (SafeInput.getYNConfirm("Are you sure you want to quit?")) {
                        done = true;
                    }
                    break;
            }
        }

        System.out.println("Exiting... Goodbye!");
    }

    private static void displayList() {
        System.out.println("\n=== Current List ===");
        if (list.isEmpty()) {
            System.out.println("[Empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%d: %s\n", i + 1, list.get(i));
            }
        }
        System.out.println("====================\n");
    }

    private static void addItem() {
        String item = SafeInput.getNonZeroLenString("Enter item to add");
        list.add(item);
    }

    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }

        printNumberedList();
        int choice = SafeInput.getRangedInt("Enter item number to delete", 1, list.size());
        list.remove(choice - 1);
    }

    private static void insertItem() {
        if (list.isEmpty()) {
            System.out.println("List is empty. Insert will act like Add.");
            addItem();
            return;
        }

        printNumberedList();
        int position = SafeInput.getRangedInt("Enter position to insert at", 1, list.size());
        String item = SafeInput.getNonZeroLenString("Enter item to insert");

        list.add(position - 1, item);
    }

    private static void printList() {
        displayList();
    }

    private static void printNumberedList() {
        System.out.println("=== Numbered List ===");
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("%d: %s\n", i + 1, list.get(i));
        }
        System.out.println("====================");
    }
}

