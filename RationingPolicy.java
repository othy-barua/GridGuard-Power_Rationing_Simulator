
public interface RationingPolicy {
    abstract String getPolicyName();
    abstract double allocateSector(double totalAvailable, SectorDemand sector)
            throws SupplyDeficitException;
}

class PriortyRationingPolicy implements RationingPolicy {
    @Override
    public String getPolicyName() {
        return "Priority Percentage Distribution (45%, 30%, 18%, 7%)";
    }

    @Override
    public double allocateSector(double totalAvailable, SectorDemand sector)
            throws SupplyDeficitException {
        if (totalAvailable <= 0) {
            throw new SupplyDeficitException("No Energy available today!", sector.getEnergy());
        }

        double share;
        if (sector.priortyLevel == 1) {
            share = totalAvailable * 0.45;
        }
        else if (sector.priortyLevel == 2) {
            share = totalAvailable * 0.30;
        }
        else if (sector.priortyLevel == 3) {
            share = totalAvailable * 0.18;
        }
        else {
            share = totalAvailable * 0.07;
        }
        if (share > sector.getEnergy()) {
            return sector.getEnergy();
        }
        return share;
    }
}
