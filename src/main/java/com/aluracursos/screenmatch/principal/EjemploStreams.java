package com.aluracursos.screenmatch.principal;


import java.util.Arrays;
import java.util.List;

public class EjemploStreams {
    public void MuestraEjemplo(){
        List<String> nombres = Arrays.asList("pedro", "luis","alex","ana", "eric", "brenda");
        nombres.stream()
                .sorted()
                .limit(4)
                .filter(n -> n.startsWith("e"))
                .map( n -> n.toUpperCase())
                .forEach(System.out::println);
    }
}
