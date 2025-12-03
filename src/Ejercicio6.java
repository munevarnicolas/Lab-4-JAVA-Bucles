import java.util.Scanner;

public class Ejercicio6
{
    public static void controlAsistencia()
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("CONTROL DE ASISTENCIA ESTUDIANTES");
        System.out.print("¿Cuantos estudiantes son en total? ");
        int totalEstudiantes = scanner.nextInt();
        scanner.nextLine();

        String presentes = "";
        String ausentes = "";

        for (int i = 1; i <= totalEstudiantes; i++)
        {
            System.out.print("Nombre del estudiante " + i + ": ");
            String nombre = scanner.nextLine();

            System.out.print(nombre + " esta Presente o Ausente? (P/A): ");
            String asistencia = scanner.nextLine();

            if (asistencia.equalsIgnoreCase("P"))
            {
                presentes = presentes + nombre + ", ";
            }

            else if (asistencia.equalsIgnoreCase("A"))
            {
                ausentes = ausentes + nombre + ", ";
            }

            else
            {
                System.out.println("Opcion invalida, por tal motivo se marcara como ausente.");
                ausentes = ausentes + nombre + ", ";
            }
        }

        System.out.println("\nReporte de Asistencia Actual");

        if (presentes.length() > 0)
        {
            System.out.println("Estudiantes Presentes: " + presentes);
        }

        else
        {
            System.out.println("No hay estudiantes presentes en esta clase.");
        }

        if (ausentes.length() > 0)
        {
            System.out.println("Estudiantes Ausentes: " + ausentes);
        }

        else
        {
            System.out.println("No hay estudiantes ausentes en esta clase.");
        }
    }
}