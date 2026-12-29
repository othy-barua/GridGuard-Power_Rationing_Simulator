public class ComplaintManager {
    private String complaints = "";

    public void saveComplaint(String area, String issue) {
        complaints = complaints + "Area: " + area + " | Issue: " + issue + "\n";
        System.out.println("Complaint submitted successfully!");
    }

    public void showComplaints() {
        if (complaints.isEmpty()) {
            System.out.println("No citizen complaints filed yet.");
        } 
        else {
            System.out.println("\n=== Citizen Complaints ===\n" + complaints);
        }
    }
}