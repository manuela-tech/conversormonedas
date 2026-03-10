/**
 * 
 */
/**
 * 
 */
module CurrencyConverter {
	requires java.net.http;
	requires com.google.gson;
	requires java.desktop;
	opens com.alura.conversor to com.google.gson;
}