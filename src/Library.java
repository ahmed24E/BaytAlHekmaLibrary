public class Library {
    private static final int CAPACITY = 10;
    private final LibraryItem[] items = new LibraryItem[CAPACITY];
    private final Member[] members = new Member[CAPACITY];
    private int itemCount;
    private int memberCount;

    public boolean addItem(LibraryItem item) {
        if (item == null) {
            System.out.println("Cannot add item: item is null.");
            return false;
        }
        if (!hasValidItemDetails(item)) {
            System.out.println("Cannot add item: invalid item details.");
            return false;
        }
        if (itemCount >= items.length) {
            System.out.println("Cannot add item: item catalogue is full (10 items).");
            return false;
        }
        if (findItem(item.getCatalogueId()) != null) {
            System.out.println("Cannot add item: catalogue ID " + item.getCatalogueId() + " already exists.");
            return false;
        }
        items[itemCount++] = item;
        return true;
    }

    private boolean hasValidItemDetails(LibraryItem item) {
        if (item.getCatalogueId() <= 0 || item.getTitle() == null || item.getTitle().isBlank()) return false;
        if (item instanceof Book book) return book.getAuthor() != null && !book.getAuthor().isBlank();
        if (item instanceof Magazine magazine) return magazine.getIssueNumber() > 0;
        if (item instanceof DVD dvd) return dvd.getDurationMinutes() > 0;
        return false;
    }

    public boolean registerMember(Member member) {
        if (member == null) {
            System.out.println("Cannot register member: member is null.");
            return false;
        }
        if (!hasValidMemberDetails(member)) {
            System.out.println("Cannot register member: invalid member details.");
            return false;
        }
        if (memberCount >= members.length) {
            System.out.println("Cannot register member: member register is full (10 members).");
            return false;
        }
        if (findMember(member.getMembershipId()) != null) {
            System.out.println("Cannot register member: membership ID " + member.getMembershipId() + " already exists.");
            return false;
        }
        members[memberCount++] = member;
        return true;
    }

    private boolean hasValidMemberDetails(Member member) {
        if (member.getMembershipId() <= 0 || member.getName() == null || member.getName().isBlank()) return false;
        if (member instanceof Student student) return student.getGrade() >= 1 && student.getGrade() <= 12;
        if (member instanceof Teacher teacher) return teacher.getDepartment() != null && !teacher.getDepartment().isBlank();
        return false;
    }

    public LibraryItem findItem(int id) {
        if (id <= 0) return null;
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getCatalogueId() == id) return items[i];
        }
        return null;
    }

    public Member findMember(int id) {
        if (id <= 0) return null;
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getMembershipId() == id) return members[i];
        }
        return null;
    }

    public boolean borrowItem(int memberId, int itemId) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("Borrow failed: member ID " + memberId + " was not found.");
            return false;
        }
        if (item == null) {
            System.out.println("Borrow failed: item ID " + itemId + " was not found.");
            return false;
        }
        if (!item.isAvailable()) {
            System.out.println("Borrow failed: item is already borrowed by member ID " + item.getBorrowerMemberId() + ".");
            return false;
        }
        if (!member.canBorrow()) {
            System.out.println("Borrow failed: " + member.getClass().getSimpleName()
                    + " has reached the borrowing limit of " + member.getBorrowingLimit() + ".");
            return false;
        }


        if (!item.borrowBy(memberId)) {
            System.out.println("Borrow failed: item could not be assigned.");
            return false;
        }
        if (!member.addBorrowed()) {

            item.returnBy(memberId);
            System.out.println("Borrow failed: member borrowing limit was reached.");
            return false;
        }
        System.out.println("Borrow successful: " + member.getName() + " borrowed \"" + item.getTitle() + "\".");
        return true;
    }


    public double returnItem(int memberId, int itemId, int daysLate) {
        if (daysLate < 0) {
            System.out.println("Return failed: late days cannot be negative.");
            return -1;
        }

        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("Return failed: member ID " + memberId + " was not found.");
            return -1;
        }
        if (item == null) {
            System.out.println("Return failed: item ID " + itemId + " was not found.");
            return -1;
        }
        if (item.isAvailable()) {
            System.out.println("Return failed: this item is already available.");
            return -1;
        }
        if (item.getBorrowerMemberId() != memberId) {
            System.out.println("Return failed: this item is held by member ID " + item.getBorrowerMemberId() + ", not " + memberId + ".");
            return -1;
        }
        if (member.getBorrowedCount() <= 0) {
            System.out.println("Return failed: member borrowing record is inconsistent; no changes were made.");
            return -1;
        }

        double fee = item.calculateLateFee(daysLate);
        if (!item.returnBy(memberId)) {
            System.out.println("Return failed: item could not be returned.");
            return -1;
        }
        if (!member.removeBorrowed()) {

            item.borrowBy(memberId);
            System.out.println("Return failed: member count could not be updated.");
            return -1;
        }
        System.out.printf("Return successful: \"%s\" returned by %s.%n", item.getTitle(), member.getName());
        return fee;
    }

    public void displayItems() {
        System.out.println("\n========== LIBRARY ITEMS ==========");
        if (itemCount == 0) {
            System.out.println("No items have been added yet.");
            return;
        }
        for (int i = 0; i < itemCount; i++) System.out.println(items[i].getSummary());
    }

    public void displayMembers() {
        System.out.println("\n========== LIBRARY MEMBERS ==========");
        if (memberCount == 0) {
            System.out.println("No members have been registered yet.");
            return;
        }
        for (int i = 0; i < memberCount; i++) System.out.println(members[i].getSummary());
    }

    public int getItemCount() { return itemCount; }
    public int getMemberCount() { return memberCount; }
}
