
public interface RationingPolicy {
    abstract String getPolicyName();
    abstract double allocateSector(double remaining, SectorDemand sector) 
    throws SupplyDeficitException;
}

    class PriortyRationingPolicy implements RationingPolicy{
        @Override
        public String getPolicyName(){
            return "Priorty Percentage Distribution (45%, 30%, 18%, 7%)";
        }
        @Override
        public double allocateSector(double remaining, SectorDemand sector)
        throws SupplyDeficitException{
           double needed= sector.getEnergy();
           if(remaining<=0){
            throw new SupplyDeficitException("No Energy left for "+sector.sectorName
            +"!", needed);
           }
           if(remaining>=needed){
            return needed;
           }
           else{
            return remaining;
           }
        }
    }

