package rutatransmilenio;

import java.util.Scanner;

public class MainTransmilenio {

    public static void main(String[] args) {
        RutaTransMilenio ruta = new RutaTransMilenio();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nBIENVENIDO");
            System.out.println("1. Mostrar ruta");
            System.out.println("2. Mostrar ruta en reversa");
            System.out.println("3. Insertar estacion al inicio");
            System.out.println("4. Insertar estacion al final");
            System.out.println("5. Insertar estacion en la mitad");
            System.out.println("6. Insertar estacion antes de otra");
            System.out.println("7. Eliminar estacion");
            System.out.println("8. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    ruta.mostrarRuta();
                    break;
                case 2:
                    ruta.mostrarRutaReversa();
                    break;
                case 3:
                    System.out.print("Nombre de la estacion: ");
                    ruta.insertarInicio(sc.nextLine());
                    break;
                case 4:
                    System.out.print("Nombre de la estacion: ");
                    ruta.insertarFinal(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Nombre de la estacion: ");
                    ruta.insertarMitad(sc.nextLine());
                    break;
                case 6:
                    System.out.print("Nombre de la nueva estacion: ");
                    String nueva = sc.nextLine();
                    System.out.print("Antes de que estacion quieres agregar: ");
                    String ref = sc.nextLine();
                    ruta.insertarAntesDe(nueva, ref);
                    break;
                case 7:
                    System.out.print("Nombre de la estacion a eliminar: ");
                    ruta.eliminar(sc.nextLine());
                    break;
                case 8:
                    System.out.println("Saliendo");
                    break;
                default:
                    System.out.println("Opción invalida");
            }

        } while (opcion != 8);

        sc.close();
    }
}
