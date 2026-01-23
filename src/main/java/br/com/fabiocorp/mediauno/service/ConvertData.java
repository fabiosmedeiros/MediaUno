package br.com.fabiocorp.mediauno.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConvertData implements IConvertData {
    // Com ObjectMapper podemos transformar classes POJO em JSON e vice-versa.
    private final ObjectMapper mapper = new ObjectMapper();

    // convertData recebe um JSON, faz a desserializacao e retorna um tipo generico.
    @Override
    public <T> T convertData(String json, Class<T> classe) {
        try {
            return mapper.readValue(json, classe);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
