package br.com.fabiocorp.mediauno.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// Com a anotacao JsonIgnoreProperties, tudo o que nao for "Title", "Episode", "imdbRating" e "Released" sera ignorado.
@JsonIgnoreProperties(ignoreUnknown = true)
public record EpisodioDto (@JsonAlias("Title") String titulo,
                          @JsonAlias("Episode") Integer numeroEpisodio,
                          @JsonAlias("imdbRating") String avaliacao,
                          @JsonAlias("Released") String dataLancamento) {
}
