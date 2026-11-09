Funcion DarPista(secreto)
	si eleccion = 0 Entonces
		Imprimir "Has elegido la pista"
		si secreto MOD 2 = 0 Entonces
			Imprimir "Pista: Es un numero par"
		SiNo
			Imprimir "Pista: Es un numero impar"
			
		FinSi
	FinSi
FinFuncion

Funcion EstaCerca(eleccion, secreto)
	
	si (eleccion - secreto) <= 5 Entonces
		Imprimir "MUY CALIENTE"
	SiNo
		si (eleccion - secreto) <= 15 Entonces
			Imprimir "CALIENTE"
		SiNo
			Imprimir "FRIO"
		FinSi
	FinSi
FinFuncion

Algoritmo NumeroAlAzar
	Definir secreto, eleccion, intentos, MaxIntentos, acertado, pistaUsada Como Entero
	secreto = Aleatorio(1, 100)
	intentos = 0
	MaxIntentos = 7 
	acertado = 0
	pistaUsada = 0
	
	Imprimir "Se ha creado el numero secreto"
	Imprimir "Adivina el numero del 1 al 100"
	Imprimir "Tienes 7 intentos para acertarlo"
	Imprimir "Escribe 0 para pedir una pista, pero solo la puedes pedir una vez"
	
		Mientras intentos < MaxIntentos y eleccion <> secreto Hacer
			Imprimir "Dime un numero"
			Leer eleccion
			
			si eleccion == 0 y pistaUsada == 0 Entonces
				DarPista(secreto)
				pistaUsada = pistaUsada + 1
			SiNo
				si eleccion == secreto Entonces
					Imprimir "Has acertado!"
					acertado = acertado + 1
				SiNo
					EstaCerca(eleccion, secreto)
					Imprimir "Ese numero no es"
					si eleccion < secreto Entonces
						Imprimir "Es un numero mas grande"
					SiNo
						Imprimir "Es un numero mas pequeño"
					FinSi
					intentos = intentos + 1
				FinSi
				
				
			FinSi
			si intentos = MaxIntentos Entonces
				Imprimir "Te has quedado sin intentos"
			FinSi
		FinMientras
		si acertado = 0 Entonces
			Imprimir "El numero secreto era ",secreto
		FinSi
	
	
FinAlgoritmo
