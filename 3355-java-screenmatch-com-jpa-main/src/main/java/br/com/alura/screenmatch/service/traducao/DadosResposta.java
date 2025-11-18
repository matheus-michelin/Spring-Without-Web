package br.com.alura.screenmatch.service.traducao;

import com.fasterxml.jackson.annotation.JsonAlias;

public class DadosResposta {
    @JsonAlias(value = "translatedText")
    public String textoTraduzido;
}
