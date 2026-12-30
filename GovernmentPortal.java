import java.util.Scanner;

public class GovernmentPortal {
    UtilityResource s1 = null, s2 = null, s3 = null, s4 = null;
    double lastAvail = 0;

    public void open(Scanner sc, ScheduleGenerator gen, ComplaintManager cm,
        SectorDemand d1, SectorDemand d2, SectorDemand d3, SectorDemand d4) {
        double reqTotal = d1.getEnergy() + d2.getEnergy() + d3.getEnergy() + d4.getEnergy();
        System.out.print("Enter Government ID: ");
        String id = sc.next();

        if(id.length() != 4|| id.charAt(0) != 'G'|| id.charAt(1) < '0' || id.charAt(1) > '9'
        || id.charAt(2) < '0' || id.charAt(2) > '9'|| id.charAt(3) < '0' || id.charAt(3) > '9') {
            System.out.println("Access Denied! Invalid Government ID.");
            return;
        }
        System.out.println("\nAccess Granted!");
        while (true) {
            System.out.print("\n=== GOVERNMENT PANEL ==="
                    + "\n1. Enter This Month's Supply & Generate Plan"
                    + "\n2. View Stored Reserve / Shortage"
                    + "\n3. View Power & Gas Source Status"
                    + "\n4. View Citizen Complaints"
                    + "\n5. Logout"
                    + "\nChoice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                try {
                    System.out.print("Imported Power (MWh, max 15000): ");
                    double imported = sc.nextDouble();
                    System.out.print("Nuclear Power (MWh, max 15000): ");
                    double nuclear = sc.nextDouble();
                    System.out.print("Solar Power (MWh, max 15000): ");
                    double solar = sc.nextDouble();
                    System.out.print("Gas Power (MWh, max 15000): ");
                    double gas = sc.nextDouble();

                    s1 = new PowerGrid("P1", "Imported", imported, 15000,
                     "Grid 1");
                    s2 = new PowerGrid("P2", "Nuclear", nuclear, 15000,
                     "Grid 2");
                    s3 = new PowerGrid("P3", "Solar", solar, 15000,
                     "Grid 3");
                    s4 = new GasSupply("G1", "Gas", gas, 15000,
                     "Gas Line 1");

                    lastAvail = s1.getUnits() + s2.getUnits() + s3.getUnits() + s4.getUnits();
                    gen.generatePlan(s1, s2, s3, s4, d1, d2, d3, d4);
                } 
                catch (InvalidDataException e) {
                    System.out.println("Invalid Input: " + e.getMessage());
                }
            } 
            else if (choice == 2) {
                if (s1 == null) {
                    System.out.println("No supply entered yet this month.");
                } 
                else if (lastAvail >= reqTotal) {
                    System.out.println("Total Available: " + lastAvail + " MWh"
                            + "\nTotal Required: " + reqTotal + " MWh"
                            + "\nExcess Energy Stored: " + gen.storedExcessEnergy + " MWh");
                } 
                else {
                    System.out.println("Total Available: " + lastAvail + " MWh"
                            + "\nTotal Required: " + reqTotal + " MWh"
                            + "\nThis Month's Shortage: " + (reqTotal - lastAvail) + " MWh");
                }
            } 
            else if (choice == 3) {
                if (s1 == null) {
                    System.out.println("No supply entered yet this month.");
                } 
                else {
                    s1.displayStatus();
                    s2.displayStatus();
                    s3.displayStatus();
                    s4.displayStatus();
                }
            } 
            else if (choice == 4) {
                cm.showComplaints();
            } 
            else if (choice == 5) {
                System.out.println("You have safely logged out.");
                break;
            } 
            else {
                System.out.println("Invalid choice!");
            }
        }
    }
}