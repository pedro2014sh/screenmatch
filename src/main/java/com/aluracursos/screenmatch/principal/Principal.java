package com.aluracursos.screenmatch.principal;

import com.aluracursos.screenmatch.model.DatosEpisodio;
import com.aluracursos.screenmatch.model.DatosSerie;
import com.aluracursos.screenmatch.model.DatosTemporadas;
import com.aluracursos.screenmatch.model.Episodio;
import com.aluracursos.screenmatch.service.ConsumoAPI;
import com.aluracursos.screenmatch.service.ConvierteDatos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    private ConvierteDatos conversor = new ConvierteDatos();
    private  ConsumoAPI consumoAPI = new ConsumoAPI();
    private List<DatosTemporadas> temporadas = new ArrayList<>();
    private Scanner teclado = new Scanner(System.in);
    private  final String URL_BASE= "https://www.omdbapi.com/?t=";
    private  final String API_KEY ="&apikey=4d3b94c7";


    public  void muestraElMenu(){
        System.out.println("Por favor ingresar el nombre de la serie que desea buscar");
        // busca los datso generales de la serie
        var nombreSerie = teclado.nextLine();
        var json = consumoAPI.obtenerDatos(URL_BASE + nombreSerie.replace(" ","+") + API_KEY);
        var datos = conversor.obtenerDatos(json, DatosSerie.class);
        System.out.println(datos);

        //busca los datos de todoas las temporadas

        for (int i = 1; i <= datos.totalDeTemporadas() ; i++) {
            json = consumoAPI.obtenerDatos(URL_BASE + nombreSerie.replace(" ","+") +"&Season="+i+ API_KEY);
            var datostemporadas = conversor.obtenerDatos(json, DatosTemporadas.class);
            temporadas.add(datostemporadas);
        }
      // temporadas.forEach(System.out::println);

        // mostrar solo el titulo de cada episodio de  su respetiva  temporada 
        /*for (int i = 0; i < datos.totalDeTemporadas(); i++) {
            List<DatosEpisodio> episodiosTemporada = temporadas.get(i).episodios();
            for (int j = 0; j < episodiosTemporada.size() ; j++) {
                System.out.println(episodiosTemporada.get(j).titulo());
            }
        }*/
       // temporadas.forEach(t -> t.episodios().forEach(e -> System.out.println(e.titulo())));

        //Convertir toda la informacion en una lista de DatosEpisodios

        List<DatosEpisodio> datosEpisodios = temporadas.stream()
                .flatMap(t-> t.episodios().stream())
                .collect(Collectors.toList());

        // top 5 episodios
       /* System.out.println("top 5 episodios");
        datosEpisodios.stream()
                .filter(e-> !e.evaluacion().equalsIgnoreCase("N/A"))
                .peek(e -> System.out.println("Primer filtro (N/A)"+ e))
                .sorted(Comparator.comparing(DatosEpisodio::evaluacion).reversed())
                .peek(e -> System.out.println("Segunda ordenacion (M>m)"+ e))
                .map(e ->e.titulo().toUpperCase())
                .peek(e -> System.out.println("Tercer filtro (titulo mayuscula)"+ e))
                .limit(5)
                .forEach(System.out::println);*/


    // Convirtiendo los datos en una lista de tipo Episodio
    List<Episodio> episodios = temporadas.stream()
            .flatMap(t ->t.episodios().stream()
                    .map( d -> new Episodio(t.numero(),d)))
            .collect(Collectors.toList());

    episodios.forEach(System.out::println);

    // busqueda de episodios apartir del x anos
       /* System.out.println("por favor ingresa el año que desea ver episodio  ");
        var fecha = teclado.nextInt();
        teclado.nextLine();
        LocalDate fechaDeBusqueda = LocalDate.of(fecha, 1,1);

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        episodios.stream()
                .filter(e-> e.getFechaDeLazamiento() != null && e.getFechaDeLazamiento().isAfter(fechaDeBusqueda))
                .forEach(e -> System.out.println(
                        "Temporada : " + e.getTemporada() +
                                "Epesodio : " + e.getTitulo() +
                                " Fecha de Lazamiento : " + e.getFechaDeLazamiento().format(dtf)

                ));*/


    // Buscar episodios por pedazo del titulo
      /*  System.out.println("Por favor ingrese el titulo del episodio que desea buscar");
       var pedazoTitulo = teclado.nextLine();
        Optional<Episodio> episodioBuscado = episodios.stream()
                .filter(e -> e.getTitulo().toUpperCase().contains(pedazoTitulo.toUpperCase()))
                .findFirst();
        if (episodioBuscado.isPresent()){
            System.out.println("Episodio encontrado");
            System.out.println("Episodio "+ episodioBuscado.get());
        }else {
            System.out.println("episodio no encontrado");
        }*/
// Promedio por temporada
        System.out.println("Promedio por temporada de la serie");
   Map<Integer, Double> evaluacionesPorTemporada = episodios.stream()
           .filter(e -> e.getEvaluaciones()> 0.0)
           .collect(Collectors.groupingBy(Episodio::getTemporada,
                   Collectors.averagingDouble(Episodio::getEvaluaciones)));
        System.out.println(evaluacionesPorTemporada);

        DoubleSummaryStatistics est = episodios.stream()
                .filter(e -> e.getEvaluaciones()> 0.0)
                .collect(Collectors.summarizingDouble(Episodio::getEvaluaciones));
        System.out.println("La Media de las Evaluaciones " + est.getAverage());
        System.out.println("Episodio mejor evaluado " + est.getMax());
        System.out.println("Episodio peor evaluado "+ est.getMin());



    }
}
