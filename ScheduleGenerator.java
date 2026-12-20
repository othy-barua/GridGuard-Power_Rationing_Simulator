
public class ScheduleGenerator {
    private RationingPolicy policy;
    double storedExcessEnergy = 0;

    ScheduleGenerator(RationingPolicy policy) { this.policy = policy; }

    private double showOneSector(double remaining, SectorDemand s) {
        try {
            double got = policy.allocateSector(remaining, s);
            int on = (int) ((got / s.getEnergy()) * s.getActiveHours());
            int off = s.getActiveHours() - on;
            int cut = s.startHour + on;
           System.out.println("\nSector Name: " + s.sectorName+ "\nPriorty: " + s.getPriorty()+
            "\nRequired Energy: " + s.getEnergy()+ "\nAllocated Energy: " + got+ 
            "\nActive Hours: " + on + " hours ON, " + off + " hours Load Shedding"+
             "\nSchedule: " + s.startHour + ":00 - " + cut + ":00 ON | "+ cut + ":00 - " +
              s.endHour + ":00 Load Shedding");
            return remaining - got;
        }
         catch (SupplyDeficitException e) {
            System.out.println("\nSector Name: " + s.sectorName+ "\nPriorty: " +
             s.getPriorty()+ "\nStatus: " + e.getMessage()+ "\nShortfall: " + e.shortfall+
             "\nSchedule: " + s.startHour + ":00 - " + s.endHour + ":00 Load Shedding");
            return 0;
        }
    }

    public void generatePlan(UtilityResource s1, UtilityResource s2, UtilityResource s3, UtilityResource s4,
      SectorDemand d1, SectorDemand d2, SectorDemand d3, SectorDemand d4) {
        double avail = s1.getUnits() + s2.getUnits() + s3.getUnits() + s4.getUnits();
        double req = d1.getEnergy() + d2.getEnergy() + d3.getEnergy() + d4.getEnergy();
       System.out.println("\n=== Daily Energy Report ==="+"\nPolicy: "+policy.getPolicyName()
       +"\nTotal Available Energy: "+ avail+" units"+"\nTotal Required Energy: "+ req +" units");
        if (avail >= req) {
            storedExcessEnergy = avail - req;
            System.out.println("Status: No shortage today! All sectors receive 100% power."
            +"\nExcess Energy Stored: "+storedExcessEnergy +" units");
        }
        else {
            storedExcessEnergy = 0;
            System.out.println("Status: Shortage of " + (req - avail) + " units today."
            + "\nDistributing energy by priority:");
            double rem = showOneSector(avail, d1);
            rem = showOneSector(rem, d2);
            rem = showOneSector(rem, d3);
            showOneSector(rem, d4);
        }
    }
}