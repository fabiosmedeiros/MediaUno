package br.com.fabiocorp.mediauno.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// Com a anotacao JsonIgnoreProperties, tudo o que não for "Title", "totalSeasons" e "imdbRating" será ignorado.
@JsonIgnoreProperties(ignoreUnknown = true)
public record SerieDto (@JsonAlias("Title") String titulo,
                     @JsonAlias("totalSeasons") Integer totalTemporadas,
                     @JsonAlias("imdbRating") String avaliacao) {
}

