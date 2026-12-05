
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Library {


    private Map<String, LibraryItem> catalog;
    private Map<String, Member> members;
    private Set<String> borrowedIds;

    public Library() {

        catalog = new HashMap<>();
        members = new HashMap<>();
        borrowedIds = new HashSet<>();
    }

    public void addItem(LibraryItem item) {

        catalog.put(item.getId(), item);

        System.out.println("Item added successfully.");
    }

    public void addMember(Member m) {

        members.put(m.getMemberId(), m);

        System.out.println("Member added successfully.");
    }

    public void borrowItem(String memberId, String itemId)
            throws LibraryException {

        Member member = members.get(memberId);

        if (member == null) {
            throw new LibraryException("Member not found.");
        }

        LibraryItem item = catalog.get(itemId);

        if (item == null) {
            throw new LibraryException("Item not found.");
        }

        if (item.isBorrowed()) {
            throw new LibraryException(
                    "Item " + itemId + " is already out."
            );
        }

        if (!member.canBorrowMore()) {
            throw new LibraryException(
                    "Member has reached the borrowing limit."
            );
        }

        item.markBorrowed();

        member.addBorrowedItem(item);

        borrowedIds.add(itemId);

        System.out.println(
                "Borrowed " + itemId + " to " + memberId + "."
        );
    }


    public void returnItem(String memberId, String itemId)
            throws LibraryException {

        Member member = members.get(memberId);

        if (member == null) {
            throw new LibraryException("Member not found.");
        }

        LibraryItem item = catalog.get(itemId);

        if (item == null) {
            throw new LibraryException("Item not found.");
        }

        if (!item.isBorrowed()) {
            throw new LibraryException(
                    "Item is not currently borrowed."
            );
        }

        if (!member.hasBorrowedItem(item)) {
            throw new LibraryException(
                    "This member does not hold this item."
            );
        }

        item.markReturned();

        member.removeBorrowedItem(item);

        borrowedIds.remove(itemId);

        System.out.println(
                "Returned " + itemId + " from " + memberId + "."
        );
    }


    public void listCatalog() {

        System.out.println("\n===== Library Catalog =====");

        for (LibraryItem item : catalog.values()) {

            item.displayInfo();
        }
    }


    public void printReport() {

        System.out.println("\n===== Library Report =====");

        System.out.println(
                "Total items: " + catalog.size()
        );

        System.out.println(
                "Currently borrowed: " + borrowedIds.size()
        );

        System.out.println(
                "Borrowed IDs: " + borrowedIds
        );

        Map<String, Integer> typeCounts = new HashMap<>();

        for (LibraryItem item : catalog.values()) {

            String type = item.getType();

            typeCounts.put(
                    type,
                    typeCounts.getOrDefault(type, 0) + 1
            );
        }

        System.out.println("\nItems by type:");

        for (String type : typeCounts.keySet()) {

            System.out.println(
                    type + ": " + typeCounts.get(type)
            );
        }

        System.out.println(
                "Total items created: "
                        + LibraryItem.getTotalItemsCreated()
        );
    }

}
