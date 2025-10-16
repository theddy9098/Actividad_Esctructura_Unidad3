package Activida3;


import java.util.ArrayList;
import java.util.stream.IntStream;


public class Main {
    public static void main(String[] args) {
       ArrayList<Integer> Numeros = new ArrayList<>();
        Numeros.add(1);
        Numeros.add(2);
        Numeros.add(3);
        Numeros.add(4);

        for(int i:Numeros){
            System.out.println(i);
        }
        System.out.println(detectarOrden(Numeros));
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




}
