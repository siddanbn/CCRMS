package Project1;

public class Complaint {

    private int userId, categoryId, officerId;
    private String description;
    private String status;

    // Insert constructor
    public Complaint(int userId, int categoryId, int officerId, String description) {
        this.userId = userId;
        this.categoryId = categoryId;
        this.officerId = officerId;
        this.description = description;
        this.status = "Pending";
    }

    public int getUserId() { return userId; }
    public int getCategoryId() { return categoryId; }
    public int getOfficerId() { return officerId; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
}