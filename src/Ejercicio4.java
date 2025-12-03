import java.util.Scanner;

public class Ejercicio4
{
    public static void cajeroAutomatico()
    {
        Scanner scanner = new Scanner(System.in);
        double saldo = 1000.0;
        int opcion;

        System.out.println("CAJERO AUTOMATICO");

        do
        {
            System.out.println("\nMENU DE OPCIONES:");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Consignar dinero");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion)
            {
                case 1:
                    System.out.println("Tu saldo actual es: $" + saldo);
                    break;

                case 2:
                    System.out.print("Cuanto deseas retirar? $");
                    double retiro = scanner.nextDouble();

                    if (retiro > saldo)
                    {
                        System.out.println("Saldo insuficiente.");
                    }

                    else if (retiro <= 0)
                    {
                        System.out.println("Cantidad invalida.");
                    }

                    else
                    {
                        saldo = saldo - retiro;
                        System.out.println("Retiro exitoso, su saldo actual es de: $" + saldo);
                    }
                    break;

                case 3:
                    System.out.print("Cuanto deseas consignar? $");
                    double consignacion = scanner.nextDouble();

                    if (consignacion <= 0)
                    {
                        System.out.println("Cantidad invalida.");
                    }

                    else
                    {
                        saldo = saldo + consignacion;
                        System.out.println("Consignacion exitosa, su saldo actual es de: $" + saldo);
                    }
                    break;

                case 4:
                    System.out.println("Gracias por usar el cajero de su banco amigo!");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        }

        while (opcion != 4);
    }
}