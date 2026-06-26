package co.edu.udistrital.controller;

import co.edu.udistrital.model.Estudiante;

import co.edu.udistrital.model.Persona;
import co.edu.udistrital.model.Profesor;

public class Controller {

	private int cantidad;
	private Persona directorio[];
	
	public Controller() {		
		cantidad= 0;
		directorio = new Persona[10];
		funcionar();
	}
	
	public void funcionar() {
		/*
		Estudiante x = new Estudiante("Luis", 21, 18);
		System.out.println(x);
		System.out.println(x.determinarClasificacion());
		
		Persona y = new Persona("Ana", 35);
		System.out.println(y);
		 */
		
		
		Persona y = new Estudiante("Hugo", 18, 12);
		directorio[0] = y;
		cantidad++;
		
		directorio[1] = new Profesor("Jhon", 40, "Ingenieria", 14);
		cantidad++;
		
		for (int i = 0; i < cantidad; i++) {
			System.out.println(directorio[i]);
			System.out.println("Clasificación: " + directorio[i].determinarClasificacion());
			System.out.println("Cansancio: " + directorio[i].calcularCansancio());
			System.out.println("__________________________________");
		}
	}
}
