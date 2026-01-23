package br.com.fabiocorp.mediauno.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record TemporadaDto (@JsonAlias("Season") Integer numeroTemporada,
                           @JsonAlias("Episodes") List<EpisodioDto> episodios) {
}
