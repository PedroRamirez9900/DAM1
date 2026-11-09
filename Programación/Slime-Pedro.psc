Algoritmo Slime
	
	Definir tamano, comida Como Entero
	tamano = 10
	
	Mientras tamano < 50 Hacer
		Imprimir "Cuanta comida hay que darle al slime?"
		Leer comida
		
		si comida <= 0 Entonces
			Imprimir "No se puede dar menos de 0 unidades"
		SiNo
			tamano = tamano + comida * 2
			Imprimir "Tu slime mide ",tamano
			si tamano > 70 Entonces
				Imprimir "El slime es muy grande ya, no te pases o se escapara"
			FinSi
		FinSi
	Fin Mientras
	
	Imprimir "Tu slime mide ",tamano," y has consumido ",comida," de comida"
FinAlgoritmo
