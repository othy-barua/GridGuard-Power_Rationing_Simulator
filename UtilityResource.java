
public abstract class UtilityResource {
    protected String id;
    protected String sourceType;
    private double availableUnits;
    private double maxCapasity;

    public void setUnits(double availableUnits) throws InvalidDataException{
        if((availableUnits<0) || (availableUnits>maxCapasity)){
            throw new InvalidDataException("Invalid Available Units!");
        }
        this.availableUnits=availableUnits;
    }
    public void setCapasity(double maxCapasity) throws InvalidDataException{
        if(maxCapasity<0){
            throw new InvalidDataException("Invalid Capasity!");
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

    UtilityResource (String id, String sourceType, double availableUnits, double maxCapasity)
    throws InvalidDataException{
        this.id=id;
        this.sourceType=sourceType;
        setCapasity(maxCapasity);
        setUnits(availableUnits);
    }
    public void consumeUnits(double amount)throws InvalidDataException, SupplyDeficitException{
        if(amount<0){
            throw new InvalidDataException("Invalid Available Units!");
        }
        if(amount>availableUnits){
             throw new SupplyDeficitException("Invalid Available Units!", amount-availableUnits);
        }
        setUnits(availableUnits-amount);
    }

    public void consumeUnits(double amount, String sectorName)
        throws InvalidDataException, SupplyDeficitException {
    if (amount > availableUnits) {
        throw new SupplyDeficitException(
            "Insufficient units for " + sectorName + "!", amount - availableUnits);
    }
    consumeUnits(amount);
}
    
    public abstract String getResourceType();
    public abstract void displayStatus();
}
