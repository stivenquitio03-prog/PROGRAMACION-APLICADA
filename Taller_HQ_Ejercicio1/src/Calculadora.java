import java.util.Scanner;

public class Calculadora {

	public static void main(String[] args) {
		//TODO Auto-generated method stub
        Scanner leer=new Scanner (System.in);
        int opt;
        double a,b;
		do {
		
	         System.out.println("Bienvenidos a mi Programa :D");
	         System.out.println("1.-Sumar");
	         System.out.println("2.-Restar");
	         System.out.println("3.-Multiplicar");
	         System.out.println("4.-Dividir");
	         System.out.println("5.-Salir");
	         System.out.println("Selecion una opcion:");
	         opt =leer.nextInt();
	         switch(opt) {
	         case 1:
	         {
	        	 System.out.println("Ingrese un numero a");
	        	 a=leer.nextDouble();
	        	 System.out.println("Ingrese otro numero");
	        	 b=leer.nextDouble();
	        	 System.out.println("El Resultado es: "+ (a+b));
	        	 break;
	         }
	         case 2:
	         {
	         	 System.out.println("Ingrese un numero a");
	        	 a=leer.nextDouble();
	        	 System.out.println("Ingrese otro numero");
	        	 b=leer.nextDouble();
	        	 System.out.println("El Resultado es: "+(a-b));
	        	 break;
	         }
	         case 3:
	         {
	         	 System.out.println("Ingrese un numero a");
	        	 a=leer.nextDouble();
	        	 System.out.println("Ingrese otro numero");
	        	 b=leer.nextDouble();
	        	 System.out.println("El Resultado es: "+(a*b));
	        	 break;
	         }
	         case 4:
	         {
	        	 System.out.println("Ingrese un numero a");
	        	 a=leer.nextDouble();
	        	 System.out.println("Ingrese otro numero");
	        	 b=leer.nextDouble();
	        	 if(b>0) {
	        		 System.out.println("El Resultado es: "+(a/b)); 
	        		 break;
	        	 }else 
	        		 System.out.println("NO EXISTE!!!");
	        		 break;
	        	 
	         }
	         case 5:
	         {
	        	 System.out.println("Saliendo......");
	        	 System.out.println("Gracias por usamarme como ella XD");
	        	 break;
	         }
	         default :
	         {
	        	 System.out.println("Error selecione bien por favor");
	        	 break;
	         }
	         }
	         
		}while(opt !=5);

	}

}
