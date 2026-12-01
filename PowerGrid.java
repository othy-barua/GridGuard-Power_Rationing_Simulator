
public class PowerGrid extends UtilityResource{
    PowerGrid(String id, String sourceType, double availableUnits, double maxCapasity){
        super(id, sourceType, availableUnits, maxCapasity);
    }
    @Override 
    public String getResourceType(){
        return "Power";
    }
}
