  public class GridGuardExceptions extends Exception{
    GridGuardExceptions(String m){
        super(m);
  }
}
  class InvalidDataException extends GridGuardExceptions{
    InvalidDataException(String m1){
        super(m1);
    }
}

 class SupplyDeficitException extends GridGuardExceptions{
     double shortfall;
    SupplyDeficitException(String m2, double shortfall){
        super(m2);
        this.shortfall=shortfall;
    }
}
