
public class GasSupply extends UtilityResource{
    String pipelineName;
     GasSupply(String id, String sourceType, double availableUnits, double maxCapasity, 
        String pipelineName) throws InvalidDataException{
        super(id, sourceType, availableUnits, maxCapasity);
        this.pipelineName=pipelineName;
    }
    @Override 
    public String getResourceType(){
        return "Gas";
    }
    @Override 
    public void displayStatus(){
        System.out.println("ID: "+id+"\nResource Type: "+getResourceType()+"\nSource Type: "
        +sourceType+"\nPipeline Name: "+pipelineName+"\nAvailable Units: "+getUnits()+
        "\nCapasity: "+getCapasity());
    }
}
