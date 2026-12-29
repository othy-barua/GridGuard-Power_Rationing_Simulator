public class SectorDemand {
    public String sectorName;
    private double requiredEnergy;
    int priortyLevel;
    int startHour;
    int endHour;

    public void setEnergy(double requiredEnergy) throws InvalidDataException{
        if(requiredEnergy<=0){
            throw new InvalidDataException("Required Energy cannot be negative or zero!");
        }
        this.requiredEnergy=requiredEnergy;
    }

    public double getEnergy(){
        return requiredEnergy;
    }

    SectorDemand(String sectorName, double requiredEnergy, int priortyLevel, int startHour,
         int endHour) throws InvalidDataException{
            if(sectorName==null || sectorName==" "){
                throw new InvalidDataException("Invalid Sector Name!");
            }
            if(priortyLevel<1 || priortyLevel>4){
                throw new InvalidDataException("Invalid Priorty Level!");
            }
            if(startHour<0 || startHour>=endHour || endHour>24){
                throw new InvalidDataException("Invalid Timing!");
            }
            this.sectorName=sectorName;
            this.priortyLevel=priortyLevel;
            this.startHour=startHour;
            this.endHour=endHour;
            setEnergy(requiredEnergy);
         }

         public int getActiveHours(){
            return endHour-startHour;
         }

         public String getPriorty(){
            if(priortyLevel==1){
                return "Hospitals";
            }
            else if(priortyLevel==2){
                return "Industry";
            }
             else if(priortyLevel==3){
                return "Residential";
            }
             else{
                return "Daytime Only";
            }
         }
    public double getHourlyRate() {
    if (priortyLevel == 1) return 5.0;
    else if (priortyLevel == 2) return 15.0;
    else if (priortyLevel == 3) return 8.0;
    else return 12.0;
}

public void printMonthlyBill(double hoursPerDay) throws InvalidDataException {
    if (hoursPerDay <= 0 || hoursPerDay > 24) {
        throw new InvalidDataException("Hours must be between 1 and 24!");
    }
    double daily = hoursPerDay * getHourlyRate();
    System.out.println("\n=== Monthly Bill Estimate ==="
            + "\nSector: " + sectorName
            + "\nRate: " + getHourlyRate() + " Tk/hour"
            + "\nDaily Bill: " + daily + " Tk"
            + "\nEstimated Monthly Bill (30 days): " + (daily * 30) + " Tk");
}
}
