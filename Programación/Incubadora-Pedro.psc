Algoritmo Incubadora
	Definir Temperatura Como Entero
	Definir humedad Como Entero
	Definir brilla Como Caracter
	
	Imprimir "Dime la temperatura";
	Leer Temperatura
	Imprimir "Dime la humedad";
	Leer humedad
	Imprimir "El huevo brilla?(S/N)";
	Leer brilla
	
	si Temperatura>=30 y Temperatura<=40 y humedad>=60 y humedad <=80 Entonces
		Imprimir "El huevo eclosiona correctamente"
	sino
		si Temperatura>40 y (Mayusculas(brilla)=='S') Entonces
			Imprimir "Hay peligro de explosión!"
		sino
			Imprimir "El huevo sigue cerrado"
		FinSi
	finsi
	
FinAlgoritmo
