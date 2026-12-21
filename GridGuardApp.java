import java.util.Scanner;

public class GridGuardApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            SectorDemand d1 = new SectorDemand("Hospitals", 100, 1, 0, 24);
            SectorDemand d2 = new SectorDemand("Industry", 150, 2, 0, 24);
            SectorDemand d3 = new SectorDemand("Residential", 200, 3, 0, 24);
            SectorDemand d4 = new SectorDemand("Daytime Shops", 120, 4, 8, 20);

            UtilityResource s1 = null, s2 = null, s3 = null, s4 = null;
            double lastAvail = 0;
            double reqTotal = d1.getEnergy() + d2.getEnergy() + d3.getEnergy() + d4.getEnergy();

            RationingPolicy policy = new PriortyRationingPolicy();
            ScheduleGenerator gen = new ScheduleGenerator(policy);

            while (true) {
                System.out.print("\n=== WELCOME TO GRIDGUARD ==="
                        + "\n1. Government Official"
                        + "\n2. Public User"
                        + "\n0. Exit"
                        + "\nChoice: ");
                int role = sc.nextInt();

                if (role == 1) {
                    System.out.print("Enter Government ID: ");
                    String id = sc.next();

                    if (id.startsWith("GOV-")) {
                        System.out.println("Access Granted!");
                        while (true) {
                            System.out.print("\n=== GOVERNMENT PANEL ==="
                                    + "\n1. Enter Today's Supply & Generate Plan"
                                    + "\n2. View Stored Reserve / Shortage"
                                    + "\n3. View Power & Gas Source Status"
                                    + "\n0. Logout"
                                    + "\nChoice: ");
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

                                    s1 = new PowerGrid("P1", "Imported", imported, 500, "Grid 1");
                                    s2 = new PowerGrid("P2", "Nuclear", nuclear, 500, "Grid 2");
                                    s3 = new PowerGrid("P3", "Solar", solar, 500, "Grid 3");
                                    s4 = new GasSupply("G1", "Gas", gas, 500, "Gas Line 1");

                                    lastAvail = s1.getUnits() + s2.getUnits() + s3.getUnits() + s4.getUnits();
                                    gen.generatePlan(s1, s2, s3, s4, d1, d2, d3, d4);
                                } 
                                catch (InvalidDataException e) {
                                    System.out.println("Invalid Input: " + e.getMessage());
                                }
                            } 
                            else if (choice == 2) {
                                if (s1 == null) {
                                    System.out.println("No supply entered yet today.");
                                } 
                                else if (lastAvail >= reqTotal) {
                                    System.out.println("Total Available: " + lastAvail + " MWh"
                                            + "\nTotal Required: " + reqTotal + " MWh"
                                            + "\nExcess Energy Stored: " + gen.storedExcessEnergy + " MWh");
                                } 
                                else {
                                    System.out.println("Total Available: " + lastAvail + " MWh"
                                            + "\nTotal Required: " + reqTotal + " MWh"
                                            + "\nToday's Shortage: " + (reqTotal - lastAvail) + " MWh");
                                }
                            } 
                            else if (choice == 3) {
                                if (s1 == null) {
                                    System.out.println("No supply entered yet today.");
                                } else {
                                    s1.displayStatus();
                                    s2.displayStatus();
                                    s3.displayStatus();
                                    s4.displayStatus();
                                }
                            } 
                            else if (choice == 0) {
                                break;
                            } 
                            else {
                                System.out.println("Invalid choice!");
                            }
                        }
                    } 
                    else {
                        System.out.println("Access Denied! Invalid Government ID.");
                    }
                } 
                else if (role == 2) {
                    while (true) {
                        System.out.print("\n=== PUBLIC PORTAL ==="
                                + "\n1. Check Sector Energy & Load-Shedding Schedule"
                                + "\n2. View Sector Rationing Policy"
                                + "\n0. Back"
                                + "\nChoice: ");
                        int choice = sc.nextInt();

                        if (choice == 1) {
                            if (s1 == null) {
                                System.out.println("Today's supply has not been updated yet.");
                            } 
                            else {
                                System.out.print("\n1. Hospitals\n2. Industry\n3. Residential\n4. Daytime Shops\nSelect Sector: ");
                                int sec = sc.nextInt();
                                if (sec == 1) gen.showOneSector(lastAvail, d1);
                                else if (sec == 2) gen.showOneSector(lastAvail, d2);
                                else if (sec == 3) gen.showOneSector(lastAvail, d3);
                                else if (sec == 4) gen.showOneSector(lastAvail, d4);
                                else System.out.println("Invalid sector!");
                            }
                        } 
                        else if (choice == 2) {
                            System.out.print("\n1. Hospitals\n2. Industry\n3. Residential\n4. Daytime Shops\nSelect Sector: ");
                            int sec = sc.nextInt();
                            if (sec == 1) System.out.println("Policy: Hospitals receive 45% of today's total available energy.");
                            else if (sec == 2) System.out.println("Policy: Industry receives 30% of today's total available energy.");
                            else if (sec == 3) System.out.println("Policy: Residential receives 18% of today's total available energy.");
                            else if (sec == 4) System.out.println("Policy: Daytime Shops receive 7% of today's total available energy.");
                            else System.out.println("Invalid sector!");
                        } 
                        else if (choice == 0) {
                            break;
                        } 
                        else {
                            System.out.println("Invalid choice!");
                        }
                    }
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
        finally {
            sc.close();
        }
    }
}