Funcion puedeSubir(edad, altura)
	si edad >= 12 y altura >= 140 Entonces
		Imprimir "Si que puede subir"
	SiNo
		Imprimir "No cumple con los requisitos para subir"
	FinSi
FinFuncion

Algoritmo subirAtraccion
	Definir edad, altura Como Entero
	Definir pedirPersonas Como Logico
	
	pedirPersonas = Verdadero
	
	
	Mientras pedirPersonas == Verdadero Hacer
		
		Imprimir "Cuantos años tiene ?"
		Leer edad
		
		
		Imprimir "Cuanto mide?(cm)"
		Leer altura
		
		
		puedeSubir(edad, altura)
		
		
		
		Imprimir "Quieres ver si otra persona puede subir?(Verdadero/Falso)"
		Leer pedirPersonas
		
	FinMientras
	
FinSubProceso

FinAlgoritmo



	
	
	
	

