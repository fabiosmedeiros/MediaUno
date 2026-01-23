package br.com.fabiocorp.mediauno;

import br.com.fabiocorp.mediauno.model.EpisodioDto;
import br.com.fabiocorp.mediauno.model.SerieDto;
import br.com.fabiocorp.mediauno.service.CallApi;
import br.com.fabiocorp.mediauno.service.ConvertData;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MediaunoApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(MediaunoApplication.class, args);
	}

	@Override
	public void run(String... args) {
		System.out.println("***** Obtendo dados da API OMDB *****");

		CallApi callApi = new CallApi();
		ConvertData converter = new ConvertData();
		// Obtendo os dados de uma Serie.
		var jsonSerieStr =
				callApi.getData("http://www.omdbapi.com/?t=peaky+blinders&apikey=7c6ca734");
		// Desserializando o JSON.
		var serieObj = converter.convertData(jsonSerieStr, SerieDto.class);

		System.out.println(serieObj);

		// Obtendo os dados de um Episodio.
		var jsonEpisodioStr =
				callApi.getData("http://www.omdbapi.com/?t=peaky+blinders&season=1&episode=2&apikey=7c6ca734");
		// Desserializando o JSON.
		var episodioObj =
				converter.convertData(jsonEpisodioStr, EpisodioDto.class);

		System.out.println(episodioObj);
	}

}
