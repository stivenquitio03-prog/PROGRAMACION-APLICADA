import java.util.Scanner;

public class Recorrido {

    public static void main(String[] args) {
        int suma = 0;
        int num1;
        int i = 1;

        Scanner leer = new Scanner(System.in);

        System.out.println("Bienvenidos a mi Programa :D");
        System.out.println("Ingrese un número:");

        num1 = leer.nextInt();

        while (i <= num1) {
            if (i % 2 == 0) {
                suma += i;
            }
            i++;
        }

        System.out.println("El resultado es: " + suma);
    }
}