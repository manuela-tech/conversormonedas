package com.alura.conversor;

import java.util.Map;

public class MapaDeCodigoMoneda {
	public static final Map<String, RMoneda> MONEDAS = Map.ofEntries(
			Map.entry("sol", new RMoneda("sol", "PEN")),
            Map.entry("soles", new RMoneda("sol", "PEN")),

            Map.entry("dolar", new RMoneda("dólar", "USD")),
            Map.entry("dolares", new RMoneda("dólar", "USD")),

            Map.entry("peso mexicano", new RMoneda("peso mexicano", "MXN")),
            Map.entry("pesos mexicanos", new RMoneda("peso mexicano", "MXN")),

            Map.entry("peso argentino", new RMoneda("peso argentino", "ARS")),
            Map.entry("pesos argentinos", new RMoneda("peso argentino", "ARS")),

            Map.entry("real", new RMoneda("real", "BRL")),
            Map.entry("reales", new RMoneda("real", "BRL")),

            Map.entry("euro", new RMoneda("euro", "EUR")),
            Map.entry("euros", new RMoneda("euro", "EUR")),

            Map.entry("peso chileno", new RMoneda("peso chileno", "CLP")),
            Map.entry("pesos chilenos", new RMoneda("peso chileno", "CLP")),

            Map.entry("peso colombiano", new RMoneda("peso colombiano", "COP")),
            Map.entry("pesos colombianos", new RMoneda("peso colombiano", "COP")),

            Map.entry("peso uruguayo", new RMoneda("peso uruguayo", "UYU")),
            Map.entry("pesos uruguayos", new RMoneda("peso uruguayo", "UYU")),

            Map.entry("guarani", new RMoneda("guaraní", "PYG")),
            Map.entry("guaranies", new RMoneda("guaraní", "PYG")),

            Map.entry("boliviano", new RMoneda("boliviano", "BOB")),
            Map.entry("bolivianos", new RMoneda("boliviano", "BOB")),

            Map.entry("cordoba", new RMoneda("córdoba", "NIO")),
            Map.entry("cordobas", new RMoneda("córdoba", "NIO"))
    );
	public static String obtenerCodigoIso(String nombre) {
		String clave = nombre.toLowerCase().trim();
		RMoneda moneda = MONEDAS.get(clave);
		
		if(moneda == null) {
			System.out.println("Moneda no encontrada: "+ nombre);
			return null;
		}
		return moneda.codigoIso();
	}
}
