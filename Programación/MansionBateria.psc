Algoritmo MansionOscura
	Definir bateria Como Entero
	Definir habitacion Como entero
	
	bateria=100
	Repetir
		bateria>=0
		
		Imprimir "Que habitacion quieres explorar"
		Imprimir "1. Biblioteca 10%"
		Imprimir "2. Laboratorio: Consume 20%"
		Imprimir "3. Sotano: Consume 30%"
		Imprimir "4. Salir de la mansion"
		Leer habitacion
		Segun bateria Hacer
			1:
				Imprimir "Has entrado a la biblioteca, has consumido un 10% de la bateria"
				bateria=bateria-10
				
			2:
				Imprimir "Has entrado al laboratorio, has consumido un 20% de la bateria"
				bateria=bateria-20
			3:
				Imprimir "Has entrado al sotano, has consumido un 30% de la bateria"
				bateria=bateria-30
			4:
				Imprimir "Has salido de la mansion, por lo que no has consumido bateria"
				bateria=bateria
		Fin Segun
		
		
		
	Hasta Que 
		Imprimir 
	
	
	
	
	
	
FinAlgoritmo
