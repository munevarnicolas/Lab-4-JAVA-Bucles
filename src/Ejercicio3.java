import java.util.Scanner;

public class Ejercicio3
{
    public static void tablaMultiplicar()
    {
        Scanner scanner = new Scanner(System.in);
        int numero = 0;

        System.out.println("TABLA DE MULTIPLICAR");

        while (numero < 1 || numero > 10)
        {
            System.out.print("Ingresa un numero del 1 al 10: ");
            numero = scanner.nextInt();

            if (numero < 1 || numero > 10)
            {
                System.out.println("Numero invalido, intente nuevamente por favor.");
            }
        }

        System.out.println("\nLa tabla del " + numero + "es:");

        int i = 1;
        while (i <= 10)
        {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
            i++;
        }
    }
}