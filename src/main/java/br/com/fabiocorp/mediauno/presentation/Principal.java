package br.com.fabiocorp.mediauno.presentation;

import br.com.fabiocorp.mediauno.model.SerieDto;
import br.com.fabiocorp.mediauno.model.TemporadaDto;
import br.com.fabiocorp.mediauno.service.CallApi;
import br.com.fabiocorp.mediauno.service.ConvertData;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

    private final String URI_ENDPOINT = "http://www.omdbapi.com/?t=";
    private final String API_KEY = "7c6ca734";
    private Scanner scanner = new Scanner(System.in);
    private CallApi callApi = new CallApi();
    private ConvertData converter = new ConvertData();

    public void exibirMenu() {
        System.out.print("Digite o nome da serie para busca: ");

        // Lendo a entrada do teclado.
        var nomeSerie = scanner.nextLine();
        // Obtendo os dados de uma Serie. JSON serializado.
        var jsonSerieStr =
                callApi.getData(
                        URI_ENDPOINT
                                + nomeSerie.replace(" ", "+")
                                + "&apikey=" + API_KEY
                );
        // Desserializando o JSON.
        var serieObj =
                converter.convertData(jsonSerieStr, SerieDto.class);

        System.out.println("* Serie *****************************");
        System.out.println(serieObj);

        List<TemporadaDto> temporadas = new ArrayList<>();

        // Obtendo os dados de todas as temporadas disponiveis.
        for (int i = 1; i <= serieObj.totalTemporadas(); i++) {
            // Obtendo os dados de uma Temporada, para adicionar a lista de temporadas. JSON serializado.
            var jsonTemporadaStr =
                    callApi.getData(URI_ENDPOINT + nomeSerie.replace(" ", "+") + "&season=" + i + "&apikey=" + API_KEY);
            // Desserializando o JSON.
            var temporadaObj =
                    converter.convertData(jsonTemporadaStr, TemporadaDto.class);

            temporadas.add(temporadaObj);
        }

        System.out.println("* Temporada *************************");
        temporadas.forEach(System.out::println);
        }

}
