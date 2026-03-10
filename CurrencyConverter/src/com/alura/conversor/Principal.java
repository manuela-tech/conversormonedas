package com.alura.conversor;

import java.text.DecimalFormat;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		ConsultaApi  consultaApi = new ConsultaApi();
		
		// mostrar menu rapido
	    miniMenu.mostrar(consultaApi);
	    
	   // 100 sol a dolar 

		try(Scanner scanner = new Scanner(System.in)){
			while(true) {
				try {
					System.out.println("Ingrese la tasa de cambio que desea cambiar");
					String frase = scanner.nextLine();
					if (frase.toLowerCase().trim().equals("salir")) {
						System.out.println("Programa terminado");
						break;
					}//if
					
					ConvertidorDeFechaConsola.Resultado resultado = ConvertidorDeFechaConsola.analizar(frase);
					
					assert resultado != null;
					
					if(resultado.monedaOrigen().equals(resultado.monedaDestino())) {
						System.out.println("Las monedas de origen y destino son identicaas");
						continue;
					}//if
					if (resultado.cantidad() <= 0) {
						System.out.println("La cantidad debe ser mayor a cero");
						continue;
					}//if
					
					DecimalFormat formato = new DecimalFormat("#.##");
					
					RConvertidor moneda = consultaApi.consultar(
							MapaDeCodigoMoneda.obtenerCodigoIso(resultado.monedaOrigen()),
							MapaDeCodigoMoneda.obtenerCodigoIso(resultado.monedaDestino()),
							resultado.cantidad());
					
					String fechaIngles = moneda.time_last_update_utc();
					
					DateTimeFormatter formatoIngles = DateTimeFormatter.ofPattern(
							"EEE, dd MMM yyyy HH:mm:ss Z", Locale.ENGLISH);
					ZonedDateTime fecha = ZonedDateTime.parse(fechaIngles, formatoIngles);
					Locale localeEspanol = Locale.forLanguageTag("es-ES");
					DateTimeFormatter formatoEspanol = DateTimeFormatter.ofPattern(
							  "EEEE, dd MMMM yyyy",
	                            localeEspanol);
							
					System.out.println(
							resultado.cantidad() + " " +
								resultado.monedaOrigen() + " son: " +
								formato.format(moneda.conversion_result()) + " " +
								resultado.monedaDestino() + "\nÚltima actualización: " +
								fecha.format(formatoEspanol));
//							)
//							)
					
					
				} catch (NumberFormatException e) {//try
					System.out.println("Error la cantidad ingresada no es un numero valido");
				} catch (NullPointerException e) {
					System.out.println("Error: no se puede obtener la tasa de cambion");
				} catch (IllegalArgumentException e) {
					System.out.println("Error: " + e.getMessage());
				} catch (Exception e) {
					System.out.println("Error inesperado: "+ e.getMessage());
				}
					
			}
		}//try
		

	}

}
