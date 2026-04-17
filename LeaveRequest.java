public class LeaveRequest {
    private String id;
    private int days;
    private String status = "PENDING";

    public LeaveRequest(String id, int days) {
        this.id = id;
        this.days = days;
    }

    public String getId() { return id; }
    public int getDays() { return days; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
}
