package br.com.fabiocorp.mediauno.service;

public interface IConvertData {
    <T> T convertData(String json, Class<T> classe);
}
