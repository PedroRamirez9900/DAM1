Funcion pista = CrearPista(posicion)
	Definir pista Como caracter
	Definir i Como Entero
	
	pista = ""
	
	Para i = 0 hasta 30 Hacer
		si i = posicion Entonces
			pista = pista + "@"
		SiNo
			pista = pista + "-"
		FinSi
	FinPara
FinFuncion

Algoritmo CarreraCaracol
	Definir  pos1, pos2, avance1, avance2 Como Entero
	
	pos1 = 0
	pos2 = 0
	
	Mientras pos1 < 30 y pos2 < 30 Hacer
		Si Aleatorio(1,10) = 1 Entonces
			avance1 = 5
		SiNo
			avance1 = Aleatorio(1,3)
		FinSi
		Si Aleatorio(1,10) = 1 Entonces
			avance2 = 5
		SiNo
			avance2 = Aleatorio(1,3)
		FinSi
		pos1 = pos1 + avance1
		pos2 = pos2 + avance2
		
		Imprimir "CARRERA"
		Imprimir ""
		Imprimir "Caracol 1"
		Imprimir CrearPista(pos1)
		Imprimir ""
		
		Imprimir "Caracol 2"
		Imprimir CrearPista(pos2)
		Imprimir ""
		
		Imprimir "META: 30"
		
		Esperar 300 Milisegundos
		
	FinMientras
	
	Imprimir "Resultado"
	
	si pos1 >= 30 y pos2 >= 30 Entonces
		Imprimir "Los dos caracoles han llegado a la meta!"
	SiNo
		si pos1 >= 30 Entonces
			Imprimir "Ha ganado el caracol 1!"
		SiNo
			Imprimir "Ha ganado el caracol 2!"
		FinSi
	FinSi
	
	
FinAlgoritmo
