Algoritmo EquipajeInterplanetario
	Definir nombre, objetoA, nomM Como Caracter
	Definir peso, personas, pesoDif, creditos, adicional, alien, pesoM, pesoDifMas Como Entero
	
	Imprimir "Cuantas personas van a viajar?"
	Leer personas
	
	Para contador=1 Hasta personas Con Paso 1 Hacer
		Imprimir "Cual es su nombre?"
		Leer nombre
		Imprimir "Cuanto pesa su equipaje?"
		Leer peso
		Imprimir "Lleva algun objeto alienigena?(S/N)"
		Leer objetoA
		
		si pesoM < peso Entonces
			pesoM = peso
			nomM = nombre
			
			
			
		FinSi
		
		si peso > 20 Entonces
			Imprimir "Como el equipaje pesa mas de 20 kilos, se cobraran 3 creditos mas por cada kg"
			pesoDif=peso-20
			pesoDif=pesoDif*3
			Imprimir "El coste del pasajero ",nombre," es de ",pesoDif," creditos"
			adicional=adicional+1
			creditos=creditos+pesoDif
			
			
		SiNo
			Imprimir "Su eq	uipaje no tiene coste adicional"
		FinSi
		
		
		
		
		si (Mayusculas(objetoA)=='S') Entonces
			Imprimir "Su equipaje se tiene que llevar a inspeccion, ya que lleva un objeto alienigena"
			alien=alien+1
		SiNo
			Imprimir "Su equipaje no tiene que pasar una inspeccion"
		FinSi
		
		
		
	FinPara
	
	Imprimir "En total se han recaudado un total de ",creditos," creditos"
	Imprimir "Hay ",adicional," pasajeros que tienen que pagar un coste adicional"
	Imprimir "Y tambien ",alien," pasajeros han tenido que pasar una inspeccion por llevar algun objeto alienigena"
	Imprimir "El pasajero que mas peso lleva es ",nomM," y son ",pesoM," kilo gramos"
	
FinAlgoritmo
