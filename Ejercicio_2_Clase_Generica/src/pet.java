
public class pet {
	private Generic<Integer>dt1_pet;
	private Generic<String>dt2_pet;
   public pet(int id_pet,String namePet,String owner) {
	   dt1_pet=new Generic(id_pet);
	   dt2_pet=new Generic(namePet,owner);
   }
   public int getID() {
	   return dt1_pet.getatributeT1();
   }
   public String getName() {
	   return dt2_pet.getatributeT1();
   }
   public String getOwner() {
	   return dt2_pet.getatributeT2();
   }
   public String info() {
	   return String.format("ID:%d-%s-Dueño:%s",getID(),getName(),getOwner());
   }
}
