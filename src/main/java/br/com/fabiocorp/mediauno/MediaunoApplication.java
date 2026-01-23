package br.com.fabiocorp.mediauno;

import br.com.fabiocorp.mediauno.model.EpisodioDto;
import br.com.fabiocorp.mediauno.model.SerieDto;
import br.com.fabiocorp.mediauno.model.TemporadaDto;
import br.com.fabiocorp.mediauno.service.CallApi;
import br.com.fabiocorp.mediauno.service.ConvertData;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class MediaunoApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(MediaunoApplication.class, args);
	}

	@Override
	public void run(String... args) {
		System.out.println("*************************************");
		System.out.println("***** Obtendo dados da API OMDB *****");
		System.out.println("*************************************");
		System.out.println();

		CallApi callApi = new CallApi();
		ConvertData converter = new ConvertData();
		// Obtendo os dados de uma Serie.
		var jsonSerieStr =
				callApi.getData("http://www.omdbapi.com/?t=peaky+blinders&apikey=7c6ca734");
		// Desserializando o JSON.
		var serieObj =
				converter.convertData(jsonSerieStr, SerieDto.class);

		System.out.println("* Serie *****************************");
		System.out.println(serieObj);

		// Obtendo os dados de um Episodio.
		var jsonEpisodioStr =
				callApi.getData("http://www.omdbapi.com/?t=peaky+blinders&season=1&episode=2&apikey=7c6ca734");
		// Desserializando o JSON.
		var episodioObj =
				converter.convertData(jsonEpisodioStr, EpisodioDto.class);

		System.out.println("* Episodio **************************");
		System.out.println(episodioObj);

		List<TemporadaDto> temporadas = new ArrayList<>();

		// Obtendo os dados de todas as temporadas disponiveis.
		for (int i = 1; i <= serieObj.totalTemporadas(); i++) {
			// Obtendo os dados de uma Temporada, para adicionar a lista de temporadas.
			var jsonTemporadaStr =
					callApi.getData("http://www.omdbapi.com/?t=peaky+blinders&season=" + i + "&apikey=7c6ca734");
			// Desserializando o JSON.
			var temporadaObj =
					converter.convertData(jsonTemporadaStr, TemporadaDto.class);

			temporadas.add(temporadaObj);
		}

		System.out.println("* Temporada *************************");
		temporadas.forEach(System.out::println);
	}

}
