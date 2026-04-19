
public class hClinica {
	private Generic<Integer>dt1_hr;
	private Generic<String>dt2_hr;
  public hClinica(int id,int idPet,String desc) {
	  dt1_hr=new Generic(id,idPet);
	  dt2_hr=new Generic(desc);
  }
  public int getId() {
	  return dt1_hr.getatributeT1();
  }
  public int getIdPet() {
	  return dt1_hr.getatributeT2();
  }
  public String getDesc() {
	  return dt2_hr.getatributeT1();
  }
}
