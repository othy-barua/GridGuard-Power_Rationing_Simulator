
public class PowerGrid extends UtilityResource{
    String regionName;
    PowerGrid(String id, String sourceType, double availableUnits, double maxCapasity,
         String regionName) throws InvalidDataException
     {
        super(id, sourceType, availableUnits, maxCapasity);
        this.regionName=regionName;
    }
    @Override 
    public String getResourceType(){
        return "Power";
    }
    @Override 
    public void displayStatus(){
        System.out.println("ID: "+id+"\nResource Type: "+getResourceType()+"\nSource Type: "
        +sourceType+"\nRegion Name: "+regionName+"\nAvailable Units: "+getUnits()+
        "\nCapasity: "+getCapasity());
    }
}
