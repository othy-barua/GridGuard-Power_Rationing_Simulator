import java.util.Scanner;

public class GridGuardApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            SectorDemand d1 = new SectorDemand("Hospitals", 100, 
            1, 0, 24);
            SectorDemand d2 = new SectorDemand("Industry", 150, 
            2, 0, 24);
            SectorDemand d3 = new SectorDemand("Residential", 200, 
            3, 0, 24);
            SectorDemand d4 = new SectorDemand("Daytime Shops", 120, 
            4, 8, 20);

            RationingPolicy policy = new PriortyRationingPolicy();
            ScheduleGenerator gen = new ScheduleGenerator(policy);

            while (true) {
                System.out.println("\n=== GRIDGUARD ===\n1. Enter Today's Supply & Generate Plan"
                +"\n0. Exit\nChoice: ");

                int choice = sc.nextInt();

                if (choice == 1) {
                    try {
                        System.out.print("Imported Power (MWh, max 500): ");
                        double imported = sc.nextDouble();
                        System.out.print("Nuclear Power (MWh, max 500): ");
                        double nuclear = sc.nextDouble();
                        System.out.print("Solar Power (MWh, max 500): ");
                        double solar = sc.nextDouble();
                        System.out.print("Gas Power (MWh, max 500): ");
                        double gas = sc.nextDouble();

                        UtilityResource s1 = new PowerGrid("P1", "Imported", 
                        imported, 500, "Grid 1");
                        UtilityResource s2 = new PowerGrid("P2", "Nuclear", 
                        nuclear, 500, "Grid 2");
                        UtilityResource s3 = new PowerGrid("P3", "Solar", solar, 
                        500, "Grid 3");
                        UtilityResource s4 = new GasSupply("G1", "Gas", gas, 
                        500, "Gas Line 1");

                        gen.generatePlan(s1, s2, s3, s4, d1, d2, d3, d4);
                    } 
                    catch (InvalidDataException e) {
                        System.out.println("Invalid Input: " + e.getMessage());
                    }
                } 
                else if (choice == 0) {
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
        finally {
            sc.close();
        }
    }
}