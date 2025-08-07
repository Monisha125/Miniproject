public class Bakery {
	String ownerName;
    String bakeryName;
    int serventCount;
    String sweets;
    String cakes;
    
    Bakery(String ownerName, String bakeryName, int serventCount, String sweets,String cakes){
    	this.ownerName = ownerName;
    	this.bakeryName = bakeryName;
    	this.serventCount = serventCount;
    	this.sweets = sweets;
    	this.cakes = cakes;
    }
        public String toString(){
       return "Owner name:" +ownerName+ " Bakery Name:" +bakeryName+ " Servent Count:" + serventCount+ " Sweets:" +sweets+ " Cakes:" +cakes;
   }

}
