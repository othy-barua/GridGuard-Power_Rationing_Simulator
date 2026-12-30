
public interface RationingPolicy {
    abstract String getPolicyName();
    abstract double allocateSector(double totalAvailable, SectorDemand sector)
            throws SupplyDeficitException;
}

class PriortyRationingPolicy implements RationingPolicy {
    @Override
    public String getPolicyName() {
        return "Priority Percentage Distribution (22%, 32%, 35%, 11%)";
    }

    @Override
    public double allocateSector(double totalAvailable, SectorDemand sector)
            throws SupplyDeficitException {
        if (totalAvailable <= 0) {
            throw new SupplyDeficitException("No Energy available this month!", sector.getEnergy());
        }

        double share;
        if (sector.priortyLevel == 1) {
            share = totalAvailable * 0.22;
        }
        else if (sector.priortyLevel == 2) {
            share = totalAvailable * 0.32;
        }
        else if (sector.priortyLevel == 3) {
            share = totalAvailable * 0.35;
        }
        else {
            share = totalAvailable * 0.11;
        }
        if (share > sector.getEnergy()) {
            return sector.getEnergy();
        }
        return share;
    }
}
