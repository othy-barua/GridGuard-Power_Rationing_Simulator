import java.util.Scanner;

public class GridGuardApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Welcome to GridGuard: Daily Energy Rationing Planner ===");
        try {
            System.out.print("Enter today's Imported Power units (max 500): ");
            double imported=sc.nextDouble();
            System.out.print("Enter today's Nuclear Power units (max 500): ");
            double nuclear= sc.nextDouble();
            System.out.print("Enter today's Solar Power units (max 500): ");
            double solar =sc.nextDouble();
            System.out.print("Enter today's Gas Power units (max 500): ");
            double gas=sc.nextDouble();

            UtilityResource s1=new PowerGrid("P1", "Imported", imported,
             500, "National Grid");
            UtilityResource s2=new PowerGrid("P2", "Nuclear", nuclear,
             500, "Rooppur");
            UtilityResource s3=new PowerGrid("P3", "Solar", solar,
             500, "National Grid");
            UtilityResource s4= new GasSupply("G1", "Gas", gas,
             500, "Karnaphuli Line");

            SectorDemand d1 =new SectorDemand("City Hospitals", 100,
             1, 0, 24);
            SectorDemand d2 =new SectorDemand("Garments & Industry",150,
             2, 0, 24);
            SectorDemand d3= new SectorDemand("Residential Areas", 200,
             3, 0, 24);
            SectorDemand d4=new SectorDemand("Daytime Shops & Offices", 
            120, 4, 8, 20);

            RationingPolicy policy = new PriortyRationingPolicy();
            ScheduleGenerator gen = new ScheduleGenerator(policy);
            gen.generatePlan(s1, s2, s3, s4, d1, d2, d3, d4);
        }
        catch (InvalidDataException e) {
            System.out.println("Invalid Input: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Error: Please enter valid numbers only!");
        }
        finally {
            sc.close();
        }
    }
}