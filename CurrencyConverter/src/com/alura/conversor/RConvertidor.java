package com.alura.conversor;

/*
 * 
Consider a simple class Employee, whose objective is to contain an employee's
 data such as its ID and name and act as a data carrier to be transferred across modules. 
 To create such a simple class, you'd need to define its constructor, getter, and setter methods, 
 and if you want to use the object with data structures like HashMap or print the contents 
of its objects as a string, we would need to override methods such as equals(), hashCode(), and toString().
 * */


public record RConvertidor(
		String time_last_update_utc,
		String base_code,
		String target_code,
		double conversion_result
) {}
