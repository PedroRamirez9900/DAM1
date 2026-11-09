Funcion dano = CalcularDano(numeroDano)
	si numeroDano >= 1 y numeroDano <= 5 Entonces
		dano = numeroDano
	SiNo
		si numeroDano >= 6 y numeroDano <= 15 Entonces
			dano = numeroDano + 3
		SiNo
			si numeroDano >=16 y numeroDano <= 20 Entonces
				dano = numeroDano * 2
			FinSi
			
		FinSi
	FinSi
FinFuncion

Algoritmo JefeFinal
	Definir vidaJefe, vidaJugador, numeroDano, dano, ataquesTotal, danoTotal Como Entero
	
	vidaJugador = 100
	vidaJefe = 100
	ataquesTotal = 0
	danoTotal = 0
	
	
	Mientras vidaJefe > 0 Hacer
			Imprimir "Indica el daño (1-20)"
			Leer  numeroDano
			si numeroDano >= 1 y numeroDano <= 20
				dano = CalcularDano(numeroDano)
				
				vidaJefe = vidaJefe - dano
				
				si vidaJefe < 0 Entonces
					vidaJefe = 0
				FinSi
				
				ataquesTotal = ataquesTotal + 1
				danoTotal = danoTotal + dano	
				
				Imprimir "Has hecho ",danoTotal," de vida al jefe"
				Imprimir "Has atacado un total de ",ataquesTotal
			SiNo
				Imprimir "No puedes hacer un daño que no este dentro del rango 1-20"
			FinSi
			
	FinMientras
	
	Imprimir "Has derrotado al jefe"
	Imprimir "Ataques realizados ",ataquesTotal
	Imprimir "Daño total causado: ",danoTotal
	
	FinAlgoritmo
	