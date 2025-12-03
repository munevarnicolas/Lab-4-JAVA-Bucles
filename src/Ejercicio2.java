import java.util.Scanner;

public class Ejercicio2
{
    public static void calculadoraDescuentos()
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("CALCULADORA DE DESCUENTOS");
        System.out.print("Ingresa el precio del producto: $");
        double precio = scanner.nextDouble();

        System.out.println("\nSu producto tendria unos precios con descuento de:");

        for (int descuento = 10; descuento <= 50; descuento = descuento + 10)
        {
            double precioConDescuento = precio - (precio * descuento / 100);
            System.out.println("Con " + descuento + "% de descuento: $" + precioConDescuento);
        }
    }
}