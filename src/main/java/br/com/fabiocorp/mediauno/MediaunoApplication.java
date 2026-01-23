package br.com.fabiocorp.mediauno;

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
		var jsonStr =
				callApi.getData("http://www.omdbapi.com/?t=peaky+blinders&apikey=7c6ca734");
		ConvertData converter = new ConvertData();
		var serieObj = converter.convertData(jsonStr, SerieDto.class);

		System.out.println(serieObj);
	}

}
