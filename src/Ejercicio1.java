import java.util.Scanner;

public class Ejercicio1
{
    public static void cajaRegistradora()
    {
        Scanner scanner = new Scanner(System.in);
        int total = 0;
        int opcion;

        System.out.println("WELCOME A LA CAJA REGISTRADORA");

        do
        {
            System.out.println("\nMENU :");
            System.out.println("1. Pasta - $50");
            System.out.println("2. Pizza - $30");
            System.out.println("3. Gaseosa - $20");
            System.out.println("4. Terminar y pagar");
            System.out.print("Selecciona una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion)
            {
                case 1:
                    total = total + 50;
                    System.out.println("Pasta agregada. Total actual: $" + total);
                    break;

                case 2:
                    total = total + 30;
                    System.out.println("Pizza agregada. Total actual: $" + total);
                    break;

                case 3:
                    total = total + 20;
                    System.out.println("Gaseosa agregada. Total actual: $" + total);
                    break;

                case 4:
                    System.out.println("\nTotal a pagar: $" + total);

                    if (total > 0)
                    {
                        System.out.print("Ingresa el monto con el que pagas: $");
                        int pago = scanner.nextInt();

                        if (pago >= total)
                        {
                            int cambio = pago - total;
                            System.out.println("Sus vueltas son de: $" + cambio);
                            System.out.println("Gracias por tu compra, vuelva pronto!");
                        }

                        else
                        {
                            System.out.println("Faltan recursos monetarios.");
                        }
                    }

                    else
                    {
                        System.out.println("No has comprado nada.");
                    }
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 4);
    }
}