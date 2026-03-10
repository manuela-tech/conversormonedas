

package com.alura.conversor;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;

public class ConsultaApi {

    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public RConvertidor consultar(String codigoOrigen, String codigoDestino, double cantidad) {

        String url = "https://v6.exchangerate-api.com/v6/dc59e65d0df15795719b07bb/pair/"
                + codigoOrigen + "/" + codigoDestino + "/" + cantidad;

        System.out.println("URL => " + url);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("HTTP status => " + response.statusCode());
            System.out.println("Body => " + response.body());

            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                throw new RuntimeException("HTTP " + response.statusCode() + " - " + response.body());
            }

            RConvertidor conversor = gson.fromJson(response.body(), RConvertidor.class);

            if (conversor == null) {
                throw new RuntimeException("JSON parse devolvió null. Body: " + response.body());
            }

            return conversor;

        } catch (Exception e) {
            // No ocultes el error original
            System.err.println("Fallo consultando API. Detalle:");
            e.printStackTrace();
            throw new RuntimeException("Error al consultar api: " + e.getMessage(), e);
        }
    }
}


//package com.alura.conversor;
//
//import java.net.URI;
//import java.net.http.HttpClient;
//import java.net.http.HttpRequest;
//import java.net.http.HttpResponse;
//
//import com.google.gson.Gson;
//
//public class ConsultaApi {
//	public Conversor consultar(String codigoOrigen, String codigoDestino, double cantidad) {
//		URI direccion = URI.create
//				("https://v6.exchangerate-api.com/v6/dc59e65d0df15795719b07bb/pair/" + codigoOrigen +
//						"/" + codigoDestino + "/" + cantidad);
//		
//		// this is from documentation
//		HttpClient client = HttpClient.newHttpClient();
//      HttpRequest request = HttpRequest.newBuilder()
//              .uri(direccion)
//              .build();
//      
//      try {
//      	HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//      	return new Gson().fromJson(response.body(), Conversor.class);
//      	
//      } catch (Exception e) {
//      	throw new RuntimeException("Error al consultar api");
//      }
//						
//						
//	}
//}

