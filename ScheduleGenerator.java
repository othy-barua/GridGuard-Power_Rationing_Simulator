
public class ScheduleGenerator {
    private RationingPolicy policy;
    double storedExcessEnergy = 0;

    ScheduleGenerator(RationingPolicy policy) { this.policy = policy; }

    public double showOneSector(double remaining, SectorDemand s) {
        try {
            double got = policy.allocateSector(remaining, s);
            int on = (int) ((got / s.getEnergy()) * s.getActiveHours());
            int off = s.getActiveHours() - on;
            int cut = s.startHour + on;
           if (s.priortyLevel == 3 && off > 3) {
                int night = off - 3;
                System.out.println("\nSector Name: " + s.sectorName
                + "\nRequired Energy: " + s.getEnergy() + " MWh"
                + "\nAllocated Energy: " + got + " MWh"
                + "\nActive Hours: " + on + " hours ON, " + off + " hours Load Shedding"
                + "\nLoad Shedding: 1:00-" + (1 + night) + ":00 | 11:00-12:00 | 15:00-16:00 | 21:00-22:00");
            } 
            else {
                System.out.println("\nSector Name: " + s.sectorName
                + "\nRequired Energy: " + s.getEnergy() + " MWh"
                + "\nAllocated Energy: " + got + " MWh"
                + "\nActive Hours: " + on + " hours ON, " + off + " hours Load Shedding"
                + "\nSchedule: " + s.startHour + ":00 - " + cut + ":00 ON | "
                + cut + ":00 - " + s.endHour + ":00 Load Shedding");
            }
            return remaining-got;
        }
         catch (SupplyDeficitException e) {
            System.out.println("\nSector Name: " + s.sectorName
             + "\nStatus: " + e.getMessage()+ "\nShortfall: " + e.shortfall+
             " MWh\nSchedule: " + s.startHour + ":00 - " + s.endHour + ":00 Load Shedding");
            return 0;
        }
    }

    public double getDailyOnHours(double totalAvailable, SectorDemand s) {
    try {
        double got = policy.allocateSector(totalAvailable, s);
        return (int) ((got / s.getEnergy()) * s.getActiveHours());
    } 
    catch (SupplyDeficitException e) {
        return 0;
    }
}

    public void generatePlan(UtilityResource s1, UtilityResource s2, UtilityResource s3, UtilityResource s4,
     SectorDemand d1, SectorDemand d2, SectorDemand d3, SectorDemand d4) {
    double avail = s1.getUnits() + s2.getUnits() + s3.getUnits() + s4.getUnits();
    double req = d1.getEnergy() + d2.getEnergy() + d3.getEnergy() + d4.getEnergy();
    System.out.println("\n=== Monthly Energy Report ==="+ "\nPolicy: " + policy.getPolicyName());
    if (avail >= req) {
        storedExcessEnergy = avail - req;
        System.out.println("Status: All sectors receive 100% power this month!");
    } 
    else {
        storedExcessEnergy = 0;
        System.out.println("Status: Distributing energy by priority:");
        showOneSector(avail, d1);
        showOneSector(avail, d2);
        showOneSector(avail, d3);
        showOneSector(avail, d4);
        
        
    }
}
}