Algoritmo Aduana
	Definir Año Como Entero
	definir Objetos Como Entero
	Definir acontecim Como Caracter
	
	Imprimir "De que año vienes?";
	Leer año
	Imprimir "Cuantos objetos llevas?";
	Leer Objetos
	Imprimir "Sabes algun acontecimiento?(S/N)";
	Leer acontecim
	
	si año>1900 y año<2100 y Objetos =0 y acontecim == 'N' Entonces
		Imprimir "puedes pasar"
	SiNo
		si año <= 1900 y Objetos >= 1 Entonces
			Imprimir "Eres sospechoso"
		finsi	
		si año >= 2100 y (Mayusculas(acontecim) == 'S') Entonces
			Imprimir "no puedes pasar, eres peligroso"
			si Objetos > 5 o acontecim == 'S' Entonces
				Imprimir "Tienes que pasar por una inspección temporal";
			FinSi
		FinSi
	Finsi	
		
FinAlgoritmo

	

	
	