import java.util.Scanner;
/*
public class Notas {

	public static void main(String[] args) {
		
		Scanner leer=new Scanner (System.in);
		System.out.println("Bienvenidos a mi programa :D");
		System.out.println("Ingrese su nota [1-10]");
	    double nota= leer.nextDouble();
	    if(nota>=7) {
	    	System.out.println("Usted aprobo  :D");
	    }else {
	    	System.out.println("Usted reprobo  D:");
	    }
	}

}*/

public class Notas{
	public static void main(String[] args) {
		Scanner leer=new Scanner(System.in);
		double nota;
		System.out.println("Bienvenidos a mi programa");
		System.out.println("Ingrese su nota[1-10]");
		nota=leer.nextDouble();
		String aprobar=(nota>=7)?
	    "Usted Aprobo :D" :"Usted desaprobo D:";
		System.out.println(aprobar);
	   
		
	}
}