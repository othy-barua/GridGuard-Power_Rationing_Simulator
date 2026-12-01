
abstract public class UtilityResource {
    protected String id;
    protected String sourceType;
    private double availableUnits;
    private double maxCapasity;

    public void setUnits(double availableUnits){
        if((availableUnits<0) || (availableUnits>maxCapasity)){
            System.out.println("Invalid Unit!");
            return ;
        }
        this.availableUnits=availableUnits;
    }
    public void setCapasity(double maxCapasity){
        if(maxCapasity<0){
            System.out.println("Invalid Capasity!");
            return ;
        }
        this.maxCapasity=maxCapasity;
    }

    public double getUnits(){
        return availableUnits;
    }
    public double getCapasity(){
        return maxCapasity;
    }
    public String getSource(){
        return sourceType;
    }

    UtilityResource(String id, String sourceType, double availableUnits, double maxCapasity){
        this.id=id;
        this.sourceType=sourceType;
        setCapasity(maxCapasity);
        setUnits(availableUnits);
    }
    public void consumeUnits(double amount){
        if(amount<0 || amount>availableUnits){
            System.out.println("Invalid Amount!");
            return ;
        }
        setUnits(availableUnits-amount);
    }
    public abstract String getResourceType();
}
