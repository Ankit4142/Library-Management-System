public class LibraryMember {
    private final String memberId;
    private final String name;

    public LibraryMember(String memberId, String name) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Member name cannot be empty.");
        }
        this.memberId = memberId.trim();
        this.name = name.trim();
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }
}
