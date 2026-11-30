package org.example;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;

public class API {
    private final String BASE_URL = "https://pokeapi.co/api/v2/";
    private HttpClient client;

    public API(){
        this.client = HttpClient.newHttpClient();
    }

    public String getPokemonByName(String name) throws URISyntaxException {
        //buildato la richiesta
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .GET()
                .uri(new URI(BASE_URL + "pokemon/" + name))
                .build();



    }





}
