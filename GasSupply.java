
public class GasSupply extends UtilityResource{
     GasSupply(String id, String sourceType, double availableUnits, double maxCapasity){
        super(id, sourceType, availableUnits, maxCapasity);
    }
    @Override 
    public String getResourceType(){
        return "Gas";
    }
}
