Funcion poder = CalcularPoder(fuerza, defensa, velocidad, clase)
	Segun clase Hacer
		1:
			poder = fuerza * 2 + defensa + velocidad // Guerrero
		2:
			poder = fuerza + defensa * 2 + velocidad // Mago
		3:
			poder = fuerza + defensa + velocidad * 2 // Arquero
	FinSegun
FinFuncion

Funcion rango = RangoPersonaje(poder)
	Si poder <= 15 Entonces
		rango = "Novato"
	SiNo
		Si poder <= 18 Entonces
			rango = "Veterano"
		SiNo
			rango = "Legendario"
		FinSi
	FinSi
FinFuncion
Algoritmo Personaje
	Definir nombre, rango, tipo Como Caracter
	Definir clase, fuerza, defensa, velocidad, poder Como Entero
	
	Escribir "Introduce el nombre de tu personaje:"
	Leer nombre
	
	Repetir
		Escribir "Que clase quieres ser: "
		Escribir "1. Guerrero"
		Escribir "2. Mago"
		Escribir "3. Arquero"
		Leer clase
	Hasta Que clase >= 1 Y clase <= 3
	
	Segun clase Hacer
		1:
			Imprimir "Guerrero"
			tipo = "Guerrero"
		2:
			Imprimir  "Mago"
			tipo = "Mago"
		3:
			Imprimir "Arquero"
			tipo = "Arquero"
	FinSegun
	
	Repetir
		Imprimir  "Reparte exactamente 10 puntos de habilidad"
		
		Imprimir  "Fuerza:"
		Leer fuerza
		
		Escribir "Defensa:"
		Leer defensa
		
		Escribir "Velocidad:"
		Leer velocidad
		
		Si fuerza < 0 O defensa < 0 O velocidad < 0 O fuerza + defensa + velocidad <> 10 Entonces
			Imprimir  "Error: la suma debe ser 10 y no pueden haber numeros negativos"
		FinSi
		
	Hasta Que fuerza >= 0 Y defensa >= 0 Y velocidad >= 0 Y fuerza + defensa + velocidad = 10	
	
	poder = CalcularPoder(fuerza, defensa, velocidad, clase)
	rango = RangoPersonaje(poder)
	
	Imprimir "PERSONAJE CREADO"
	Imprimir "Nombre: ", nombre
	Imprimir "Clase: ", tipo
	Imprimir "Fuerza: ", fuerza
	Imprimir "Defensa: ", defensa
	Imprimir "Velocidad: ", velocidad
	Imprimir "Poder total: ", poder
	Imprimir "Rango: ", rango
	
	
	
	
	
FinAlgoritmo
