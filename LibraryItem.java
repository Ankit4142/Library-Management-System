public abstract class LibraryItem {
    private final String id;
    private final String title;
    private boolean issued;

    public LibraryItem(String id, String title) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be empty.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Book title cannot be empty.");
        }
        this.id = id.trim();
        this.title = title.trim();
        this.issued = false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isIssued() {
        return issued;
    }

    public void markIssued() {
        issued = true;
    }

    public void markReturned() {
        issued = false;
    }

    public abstract String getItemType();

    @Override
    public String toString() {
        return getItemType() + " [ID: " + id
                + ", Title: " + title
                + ", Status: " + (issued ? "Issued" : "Available") + "]";
    }
}
