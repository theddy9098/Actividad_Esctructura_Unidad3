package Activida3;


import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;


public class Main {
    public static void main(String[] args) {
       ArrayList<Integer> Numeros = new ArrayList<>();
        Numeros.add(1);
        Numeros.add(2);
        Numeros.add(3);
        Numeros.add(4);
        Numeros.add(5);
        Numeros.add(6);

        for(int i:Numeros){
            System.out.println(i);
        }

        System.out.println("El arreglo es de orden: "+detectarOrden(Numeros));


        if (esAritmetica(Numeros)) {
            System.out.println("El arreglo es una progresión aritmética.");
        } else if (esGeometrica(Numeros)) {
            System.out.println("El arreglo es una progresión geométrica.");
        } else {
            System.out.println("El arreglo no cumple ninguna progresión.");
        }

        // MAP
        List<Integer> doble = Numeros.stream().map(n -> n * 2).toList();
        System.out.println("El nuevo arreglo es: " + doble);

        // filter
        List<Integer> filtrado = Numeros.stream().filter(n -> n > 3).toList();
        System.out.println("Los numeros Mayores a  3: " + filtrado);

    }




    public static String detectarOrden(ArrayList<Integer> Numeros) {
        boolean ascendente = IntStream.range(0, Numeros.size() - 1)
                .allMatch(i -> Numeros.get(i) <= Numeros.get(i + 1));

        boolean descendente = IntStream.range(0, Numeros.size() - 1)
                .allMatch(i -> Numeros.get(i) >= Numeros.get(i + 1));

        if (ascendente) return "Ascendente";
        else if (descendente) return "Descendente";
        else return "Desordenado";
    }

    public static boolean esAritmetica(ArrayList<Integer> Numeros) {
        if (Numeros.size() < 2) return false;
        return IntStream.range(1, Numeros.size() - 1)
                .allMatch(i -> Numeros.get(i + 1) - Numeros.get(i) == Numeros.get(1) - Numeros.get(0));
    }


    public static boolean esGeometrica(ArrayList<Integer> Numeros) {
        if (Numeros.size() < 2 || Numeros.get(0) == 0) return false;
        return IntStream.range(1, Numeros.size() - 1)
                .allMatch(i -> Numeros.get(i) != 0 && (double) Numeros.get(i + 1) / Numeros.get(i) == (double) Numeros.get(1) / Numeros.get(0));
    }




}
