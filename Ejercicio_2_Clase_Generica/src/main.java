import java.util.ArrayList;
import java.util.List;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      List<pet>pets=new ArrayList();
      pets.add(new pet(1234,"SNADIA","JESSIBEL"));
      pets.add(new pet(1254,"PICACHU","PAMELA"));
      pets.add(new pet(2323,"charizar","amber"));
      for(pet p:pets) {
          System.out.println(p.info());
        }
	}
   
}
//Generic<String> obj1=new Generic();
//obj1.atributeT2="Salesiana";
//Generic<Double> obj2=new Generic();
//obj2.atributeT2=25.25;
//
//Generic<Integer> obj3=new Generic();
//obj3.atributeT2=5;
//
//obj1.setAtributeT1("Programacion");
//obj2.setAtributeT1(40.25); 
//obj3.setAtributeT1(10);     
//System.out.println(obj1.toString());
//System.out.println(obj2.toString());
//System.out.println(obj3.toString());