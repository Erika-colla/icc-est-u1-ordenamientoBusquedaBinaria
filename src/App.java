import java.util.Scanner;
import controllers.PersonaController;
import models.Persona;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        PersonaController controller = new PersonaController();

        System.out.print("Ingrese cantidad de Personas del listado: ");
        int n = sc.nextInt();
        sc.nextLine();

        Persona[] personas = new Persona[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Ingrese Persona:");
            System.out.print(" Nombre: ");
            String nombre = sc.nextLine();
            System.out.print(" Edad: ");
            int edad = sc.nextInt();
            sc.nextLine();

            personas[i] = new Persona(nombre, edad);
        }

        controller.ordenar(personas);

        for (int i = 0; i < personas.length; i++) {
            System.out.print(personas[i].getEdad());
            if (i < personas.length - 1) System.out.print(" | ");
        }
        System.out.println("\n");

        System.out.print("Valor de la edad a buscar: ");
        int edadBuscar = sc.nextInt();

        Persona encontrada = controller.buscarPorEdad(personas, edadBuscar);

        System.out.println();

        if (encontrada != null) {
            System.out.println("La persona con la edad " + edadBuscar + " es " + encontrada.getNombre());
        } else {
            System.out.println("No existe una persona con esa edad.");
        }

        sc.close();
    }
}