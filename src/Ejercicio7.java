import java.util.Scanner;

public class Ejercicio7
{
    public static void calculadoraPromedios()
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("CALCULADORA DE PROMEDIOS");
        System.out.print("¿Cuantas notas desea ingresar? ");
        int cantidad = scanner.nextInt();

        double suma = 0;

        for (int i = 1; i <= cantidad; i++)
        {
            System.out.print("Ingresa la nota " + i + ": ");
            double nota = scanner.nextDouble();
            suma = suma + nota;
        }

        double promedio = suma / cantidad;

        System.out.println("\nResultado");
        System.out.println("El promedio es de: " + promedio);

        if (promedio < 6)
        {
            System.out.println("Estado: Reprobado, sigue intentando");
        }

        else if (promedio >= 6 && promedio < 8)
        {
            System.out.println("Estado: Aprobado, a seguir esforzandose");
        }

        else
        {
            System.out.println("Estado: Excelente, sigue asi");
        }
    }
}