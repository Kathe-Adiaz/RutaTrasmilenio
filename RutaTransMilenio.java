package rutatransmilenio;

import java.util.LinkedList;
import java.util.Collections;
import java.util.Iterator;

public class RutaTransMilenio {
    private LinkedList<String> estaciones;

    public RutaTransMilenio() {
        estaciones = new LinkedList<>();
        estaciones.add("Las Aguas");
        estaciones.add("Museo del Oro");
        estaciones.add("Av. Jimenez");
        estaciones.add("San Victorino");
        estaciones.add("Tercer Milenio");
    }

    public void mostrarRuta() {
        System.out.println("\nRuta actual:");
        for (String estacion : estaciones) {
            System.out.print("" + estacion + "");
            if (!estacion.equals(estaciones.getLast())) System.out.print(" - ");
        }
        System.out.println();
    }

    public void mostrarRutaReversa() {
        System.out.println("\nRuta en reversa:");
        Iterator<String> it = estaciones.descendingIterator();
        while (it.hasNext()) {
            String estacion = it.next();
            System.out.print("[" + estacion + "]");
            if (it.hasNext()) System.out.print(" ⇄ ");
        }
        System.out.println();
    }

    public void insertarInicio(String estacion) {
        estaciones.addFirst(estacion);
        System.out.println("Estacion agregada al inicio: " + estacion);
    }

    public void insertarFinal(String estacion) {
        estaciones.addLast(estacion);
        System.out.println("Estacion agregada al final: " + estacion);
    }

    public void insertarMitad(String estacion) {
        int mitad = estaciones.size() / 2;
        estaciones.add(mitad, estacion);
        System.out.println("Estacion agregada en la mitad: " + estacion);
    }

    public void insertarAntesDe(String nueva, String referencia) {
        int index = estaciones.indexOf(referencia);
        if (index != -1) {
            estaciones.add(index, nueva);
            System.out.println("Estacion '" + nueva + "' agregada antes de '" + referencia + "'");
        } else {
            System.out.println("No se encontro la estacion de referencia.");
        }
    }

    public void eliminar(String estacion) {
        if (estaciones.remove(estacion)) {
            System.out.println("Estacion '" + estacion + "' eliminada correctamente.");
        } else {
            System.out.println("No se encontro la estación a eliminar.");
        }
    }
}
