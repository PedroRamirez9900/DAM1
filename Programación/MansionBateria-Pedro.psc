Algoritmo MansionOscura
	Definir bateria Como Entero
	Definir habitacion Como entero
	
	bateria=100

	Mientras bateria > 0 Hacer
		Imprimir "Que habitacion quieres explorar"
		Imprimir "1. Biblioteca 10%"
		Imprimir "2. Laboratorio: Consume 20%"
		Imprimir "3. Sotano: Consume 30%"
		Imprimir "4. Salir de la mansion"
		Leer habitacion
		Si habitacion >= 1 y habitacion <= 4 Entonces
			
			Segun habitacion Hacer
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
					Imprimir "Has salido de la mansion"
					bateria = 0
			FinSegun
		
					
			
		
			si habitacion <> 4 y bateria >= 0 Entonces
				Imprimir "Bateria restante ", bateria,"%"
			FinSi
			
			
			si bateria = 0 Entonces
				Imprimir "Te has quedado sin bateria"
				Imprimir "No puedes explorar mas"
			FinSi
		SiNo
			Imprimir "No puedes elegir otras habitaciones que no sean esas"
			bateria = bateria - 100
		Fin Si
	Fin Mientras	
	
	
FinAlgoritmo
