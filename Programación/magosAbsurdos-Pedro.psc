Algoritmo magosAbsurdos
	
	Definir magos, puntos, sup, suspendido, suma, puntM Como Entero
	Definir nombre, nomM, hechizo Como Caracter
	
	Imprimir "Cuantos magos participan?"
	Leer  magos
	
	Para contador = 1 Hasta magos Con Paso 1 Hacer
		Imprimir "Cual es su nombre?"
		Leer nombre
		Imprimir "Cuantos puntos ha obtenido?"
		Leer puntos
		Imprimir "Su hechizo ha provocado una explosion?(S/N)"
		Leer hechizo
		
		si puntM < puntos Entonces
			puntM = puntos
			nomM = nombre
		FinSi
		
		si puntos >= 50 y (Mayusculas(hechizo) == 'N') Entonces
			Imprimir "El mago ",nombre," supera la prueba"
			sup = sup + 1
		SiNo
			Imprimir "El mago ",nombre," no supera la prueba"
			suspendido = suspendido + 1
		FinSi
		suma = suma + puntos
	FinPara
	
	
	Imprimir "Han superado la prueba un total de ",sup," mago/s"
	Imprimir "Y han suspendido la prueba ",suspendido," mago/s"
	Imprimir "Han hecho un total de ",suma," puntos"
	Imprimir "El mejor mago es ",nomM," y ha hecho ",puntM," puntos"
	
	
	
	
FinAlgoritmo
