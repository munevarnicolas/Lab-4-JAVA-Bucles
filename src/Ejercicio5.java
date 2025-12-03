import java.util.Scanner;
import java.util.Random;

public class Ejercicio5
{
    public static void generadorContrasenas()
    {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("GENERADOR DE CONTRASEÑAS");
        System.out.print("¿Cuantos caracteres quiere para su contraseña? ");
        int longitud = scanner.nextInt();

        String letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%&*";
        String contrasena = "";

        for (int i = 0; i < longitud; i++)
        {

            int numeroAzar = random.nextInt(letras.length());
            char letra = letras.charAt(numeroAzar);
            contrasena = contrasena + letra;
        }
        System.out.println("\nSu contraseña generada es: " + contrasena);
    }
}