Algoritmo HotelEspectral
	Definir Plantas Como Entero 
	Definir Vela, esMedianoche Como Caracter
	Definir Pasajeros Como entero 
	//Creo las variables
	
	Imprimir "A que planta vas?";
	Leer Plantas; 
	Si plantas > 13 o plantas <= 0 Entonces
		Imprimir "No hay tantas plantas";

	SiNo
		si Plantas>=1 y plantas<=12 entonces
			Imprimir "El ascensor pasa a la planta : ",plantas,""
		SiNo
			Imprimir "Tienes una vela? (S/N)";
			leer Vela
			Imprimir "Es medianoche? (S/N)";
			Leer esMedianoche
			si (Mayusculas(Vela) == 'S') y (Mayusculas(esMedianoche) == 'S') Entonces
				Imprimir "El ascensor pasa a la planta ";
			SiNo
				Imprimir "No puedes subir a la planta 13 porque necesitas una vela y que sea media noche";
			FinSi
			
		Fin Si
	FinSi
	
	
FinAlgoritmo
