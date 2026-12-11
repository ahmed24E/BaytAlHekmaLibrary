import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final Library LIBRARY = new Library();

    public static void main(String[] args) {
        System.out.println("Welcome to Bayt Al Hekma Library Management System!");
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1 -> addItem();
                case 2 -> registerMember();
                case 3 -> LIBRARY.displayItems();
                case 4 -> LIBRARY.displayMembers();
                case 5 -> borrowItem();
                case 6 -> returnItem();
                case 0 -> {
                    running = false;
                    System.out.println("Thank you. Goodbye!");
                }
                default -> System.out.println("Invalid menu option. Please choose from 0 to 6.");
            }
            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println("========== BAYT AL HEKMA LIBRARY ==========");
        System.out.println("1. Add item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
    }

    private static void addItem() {
        System.out.println("\n--- Add Library Item ---");
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");
        int type = readInt("Choose item type: ");
        if (type < 1 || type > 3) {
            System.out.println("Invalid item type.");
            return;
        }

        int id = readPositiveInt("Catalogue ID: ");
        if (id == -1) return;
        String title = readRequiredText("Title: ");
        if (title == null) return;

        try {
            LibraryItem item;
            switch (type) {
                case 1 -> {
                    String author = readRequiredText("Author: ");
                    if (author == null) return;
                    item = new Book(id, title, author);
                }
                case 2 -> {
                    int issue = readPositiveInt("Issue number: ");
                    if (issue == -1) return;
                    item = new Magazine(id, title, issue);
                }
                default -> {
                    int duration = readPositiveInt("Duration in minutes: ");
                    if (duration == -1) return;
                    item = new DVD(id, title, duration);
                }
            }

            if (LIBRARY.addItem(item)) {
                System.out.println("Item added successfully: ID " + item.getCatalogueId()
                        + ", " + item.getTypeName() + ", \"" + item.getTitle() + "\".");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("Item was not added: " + ex.getMessage());
        }
    }

    private static void registerMember() {
        System.out.println("\n--- Register Member ---");
        System.out.println("1. Student");
        System.out.println("2. Teacher");
        int type = readInt("Choose member type: ");
        if (type < 1 || type > 2) {
            System.out.println("Invalid member type.");
            return;
        }

        int id = readPositiveInt("Membership ID: ");
        if (id == -1) return;
        String name = readRequiredText("Name: ");
        if (name == null) return;

        try {
            Member member;
            if (type == 1) {
                int grade = readInt("Grade (1-12): ");
                if (grade < 1 || grade > 12) {
                    System.out.println("Invalid grade. Grade must be from 1 to 12. Member was not registered.");
                    return;
                }
                member = new Student(id, name, grade);
            } else {
                String department = readRequiredText("Department: ");
                if (department == null) return;
                member = new Teacher(id, name, department);
            }

            if (LIBRARY.registerMember(member)) {
                System.out.println("Member registered successfully: ID " + member.getMembershipId()
                        + ", " + member.getClass().getSimpleName() + ", " + member.getName() + ".");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("Member was not registered: " + ex.getMessage());
        }
    }

    private static void borrowItem() {
        System.out.println("\n--- Borrow Item ---");
        int memberId = readPositiveInt("Member ID: ");
        if (memberId == -1) return;
        int itemId = readPositiveInt("Item ID: ");
        if (itemId == -1) return;
        LIBRARY.borrowItem(memberId, itemId);
    }

    private static void returnItem() {
        System.out.println("\n--- Return Item ---");
        int memberId = readPositiveInt("Member ID: ");
        if (memberId == -1) return;
        int itemId = readPositiveInt("Item ID: ");
        if (itemId == -1) return;
        int daysLate = readNonNegativeInt("Whole late days (0 or more): ");
        if (daysLate == -1) return;

        double fee = LIBRARY.returnItem(memberId, itemId, daysLate);
        if (fee >= 0) System.out.printf("Late fee: EGP %.2f%n", fee);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = INPUT.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number. Please enter a whole number.");
            }
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) return value;
            System.out.println("Value must be greater than zero. Please try again.");
        }
    }

    private static int readNonNegativeInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value >= 0) return value;
            System.out.println("Late days cannot be negative.");
        }
    }

    private static String readRequiredText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            if (!value.isBlank()) return value;
            System.out.println("This field cannot be blank.");
            System.out.print("Enter C to cancel or press Enter to try again: ");
            if (INPUT.nextLine().trim().equalsIgnoreCase("C")) return null;
        }
    }
}
