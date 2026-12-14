package model;

public class BusPass {

    private String passId;
    private String issueDate;
    private String expiryDate;
    private String status;

    public BusPass(String passId, String issueDate,
                   String expiryDate) {

        this.passId = passId;
        this.issueDate = issueDate;
        this.expiryDate = expiryDate;
        this.status = "Valid";
    }

    public BusPass(String passId, String issueDate) {

        this.passId = passId;
        this.issueDate = issueDate;
        this.expiryDate = "Not Set";
        this.status = "Valid";
    }

    public String getPassId() {
        return passId;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayPassDetails() {

        System.out.println("Pass ID: " + passId);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Pass Status: " + status);
    }
}