package com.aluracursos.screenmatch;

import com.aluracursos.screenmatch.model.DatosEpisodio;
import com.aluracursos.screenmatch.model.DatosSerie;
import com.aluracursos.screenmatch.model.DatosTemporadas;
import com.aluracursos.screenmatch.principal.EjemploStreams;
import com.aluracursos.screenmatch.principal.Principal;
import com.aluracursos.screenmatch.service.ConsumoAPI;
import com.aluracursos.screenmatch.service.ConvierteDatos;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
        Principal principal = new Principal();
        principal.muestraElMenu();
		//EjemploStreams ejemplo = new EjemploStreams();
		//ejemplo.MuestraEjemplo();

    /* var consumoAPI = new ConsumoAPI();
	 var json = consumoAPI.obtenerDatos("https://www.omdbapi.com/?t=Game+of+Thrones&apikey=4d3b94c7");
		System.out.println(json);

		ConvierteDatos conversor = new ConvierteDatos();
		var datos = conversor.obtenerDatos(json, DatosSerie.class);
		System.out.println(datos);
	    json = consumoAPI.obtenerDatos("https://www.omdbapi.com/?t=Game+of+Thrones&Season=1&episode=1&apikey=4d3b94c7");
		DatosEpisodio episodio =conversor.obtenerDatos(json, DatosEpisodio.class);
		System.out.println(episodio);

		List<DatosTemporadas>  temporadas = new ArrayList<>();
		for (int i = 1; i < datos.totalDeTemporadas() ; i++) {
			json = consumoAPI.obtenerDatos("https://www.omdbapi.com/?t=Game+of+Thrones&Season="+i+"&apikey=4d3b94c7");
            var datostemporadas = conversor.obtenerDatos(json, DatosTemporadas.class);
			temporadas.add(datostemporadas);
		}
		temporadas.forEach(System.out::println);*/
	}
}
