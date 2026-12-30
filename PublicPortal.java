import java.util.Scanner;

public class PublicPortal {
    public void open(Scanner sc, GovernmentPortal gov, ScheduleGenerator gen, ComplaintManager cm,
                     SectorDemand d1, SectorDemand d2, SectorDemand d3, SectorDemand d4) {
        while (true) {
            System.out.print("\n=== PUBLIC PORTAL ==="
                    + "\n1. Check Sector Energy & Load-Shedding Schedule"
                    + "\n2. View Sector Rationing Policy"
                    + "\n3. Report a Power Outage / Complaint"
                    + "\n4. Estimate Monthly Electricity Bill"
                    + "\n5. Back"
                    + "\nChoice: ");
            int choice = sc.nextInt();
            if (choice == 1) {
                if (gov.s1 == null) {
                    System.out.println("This month's supply has not been updated yet.");
                } 
                else {
                    System.out.print("\n1. Hospitals\n2. Industry\n3. Residential\n4. Daytime Shops\nSelect Sector: ");
                    int sec = sc.nextInt();
                    if (sec == 1) gen.showOneSector(gov.lastAvail, d1);
                    else if (sec == 2) gen.showOneSector(gov.lastAvail, d2);
                    else if (sec == 3) gen.showOneSector(gov.lastAvail, d3);
                    else if (sec == 4) gen.showOneSector(gov.lastAvail, d4);
                    else System.out.println("Invalid sector!");
                }
            } 
            else if (choice == 2) {
                System.out.print("\n1. Hospitals\n2. Industry\n3. Residential\n4. Daytime Shops\nSelect Sector: ");
                int sec = sc.nextInt();
                if (sec == 1) {
                     System.out.println("Policy: Hospitals receive 22% of this month's total available energy.");
                }
                else if (sec == 2){
                    System.out.println("Policy: Industry receives 32% of this month's total available energy.");
                }  
                else if (sec == 3) {
                    System.out.println("Policy: Residential receives 35% of this month's total available energy.");
                }
                else if (sec == 4) {
                    System.out.println("Policy: Daytime Shops receive 11% of this month's total available energy."
                    +"\nAll daytime-only shops close after 8:00 PM (20:00).");
                }
                else {
                    System.out.println("Invalid sector!");
                }
            } 
            else if (choice == 3) {
                sc.nextLine();
                System.out.print("Enter Area Name: ");
                String area = sc.nextLine();
                System.out.print("Describe the Issue: ");
                String issue = sc.nextLine();
                cm.saveComplaint(area, issue);
            } 
           else if (choice == 4) {
                if (gov.s1 == null) {
                    System.out.println("This month's supply has not been updated yet.");
                } 
                else {
                    try {
                        System.out.print("\n1. Hospitals\n2. Industry\n3. Residential\n4. Daytime Shops\nSelect Sector: ");
                        int sec = sc.nextInt();
                        if (sec == 1) d1.printMonthlyBill(gen.getDailyOnHours(gov.lastAvail, d1));
                        else if (sec == 2) d2.printMonthlyBill(gen.getDailyOnHours(gov.lastAvail, d2));
                        else if (sec == 3) d3.printMonthlyBill(gen.getDailyOnHours(gov.lastAvail, d3));
                        else if (sec == 4) d4.printMonthlyBill(gen.getDailyOnHours(gov.lastAvail, d4));
                        else System.out.println("Invalid sector!");
                    } 
                    catch (InvalidDataException e) {
                        System.out.println("Invalid Input: " + e.getMessage());
                    }
                }
            }
            else if (choice == 5) {
                break;
            } 
            else {
                System.out.println("Invalid choice!");
            }
        }
    }
}