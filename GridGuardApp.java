import java.util.Scanner;

public class GridGuardApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            SectorDemand d1 = new SectorDemand("Hospitals", 3000, 
            1, 0, 24);
            SectorDemand d2 = new SectorDemand("Industry", 4500, 
            2, 0, 24);
            SectorDemand d3 = new SectorDemand("Residential", 6000, 
            3, 0, 24);
            SectorDemand d4 = new SectorDemand("Daytime Shops", 2400, 
            4, 8, 20);

            RationingPolicy policy = new PriortyRationingPolicy();
            ScheduleGenerator gen = new ScheduleGenerator(policy);
            ComplaintManager cm = new ComplaintManager();
            GovernmentPortal gov = new GovernmentPortal();
            PublicPortal pub = new PublicPortal();

            while (true) {
                System.out.print("\n=== WELCOME TO GRIDGUARD ==="
                        + "\n1. Government Official"
                        + "\n2. Public User"
                        + "\n0. Exit"
                        + "\nChoice: ");
                int role = sc.nextInt();
                if (role == 1) {
                    gov.open(sc, gen, cm, d1, d2, d3, d4);
                } 
                else if (role == 2) {
                    pub.open(sc, gov, gen, cm, d1, d2, d3, d4);
                } 
                else if (role == 0) {
                    System.out.println("Goodbye!");
                    break;
                } 
                else {
                    System.out.println("Invalid choice!");
                }
            }
        } 
        catch (InvalidDataException e) {
            System.out.println("Setup Error: " + e.getMessage());
        } 
        catch (Exception e) {
            System.out.println("Error: Please enter valid numbers only!");
        } 
    }
}