Algoritmo RadioDragones
	definir codigo Como Real
	Definir tamaño Como Real
	
	Escribir "Centro de dragones"
	Escribir "Introduce el código de emergencia:"
	Escribir "1. El dragon tiene hambre"
	Escribir "2. El dragon se ha escapado"
	Escribir "3. El dragon esta resfriado"
	Escribir "4. El dragon esta dormido"
	Leer codigo
	
	Si codigo>=1 y codigo<=4 Entonces
		Imprimir "dime el tamaño del dragon"
		Imprimir "1 es grande"
		Imprimir "2 es mediano"
		Imprimir "3 es grande"
		Leer tamano
		Si tamano>=1 y tamano<=3 Entonces
			Segun codigo Hacer
				1: Imprimir "Entregando 2 ovejas de emergencias"
					
				2: Imprimir "Cerrar las puertas y seguir huellas"
					
				3: Imprimir "Necesita una manta ignifuga"
					
				4: Imprimir "No hacer ruido ni tocar su tesoro"
			FinSegun
			
		SiNo
			Imprimir "Debes elegir un tamaño entre 1 y 3"
			
		Fin Si
	SiNo
		Imprimir "Debes elegir un numero del 1 al 4"

FinSi
FinAlgoritmo

