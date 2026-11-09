Funcion media = CalcularMedia(puntuaciones)
	Definir suma Como Entero
	para i = 1 Hasta 8 Con Paso 1	Hacer
		suma = suma + puntuaciones(i)
	FinPara
	media = suma / 8
FinFuncion

Funcion buscar = BuscarJuego(nombres, nombreBuscado)
	encontrado = 0
	buscar = -1
	i = 1
	Mientras i <= 8 y encontrado == 0 Hacer
	si nombres(i) = nombreBuscado Entonces
		buscar = i
		encontrado = encontrado + 1
	SiNo
		i = i + 1
	FinSi
FinMientras
FinFuncion

Funcion mejor = MejorPuntuacion(puntuaciones)
	puntMax = puntuaciones(1)
	Para i = 1 Hasta 8 Con Paso 1 Hacer
		si mejor < puntuaciones(i) Entonces
			mejor = puntuaciones(i)
		FinSi
	FinPara
FinFuncion

Funcion aprobado = juegoAprobado(puntuaciones)
	Definir aprobado Como Entero
	aprobado = 0
	Para i = 1 Hasta 8 Con Paso 1 Hacer
		si puntuaciones(i) >= 50 Entonces
			aprobado = aprobado + 1
		FinSi
	FinPara
FinFuncion

Algoritmo RankingVideojuegos
	Definir puntuaciones, eleccion, i, puntMax Como Entero
	Definir nombres, nombreBuscado, encontrado Como Caracter
	Dimensionar puntuaciones(8)
	Dimensionar nombres(8)
	
	Escribir "Registro de 8 juegos"
    Para i = 1 Hasta 8 Hacer
        Escribir ""
        Escribir "Introduce el nombre del videojuego ", i, ":"
        Leer nombres[i]
	
	Repetir
		Escribir "Introduce la puntuacion para ", nombres[i], " (de 0 a 100):"
		Leer puntuaciones[i]
		Si puntuaciones[i] < 0 o puntuaciones[i] > 100 Entonces
			Escribir "Error: La puntuacion debe estar entre 0 y 100. Intentalo de nuevo."
		FinSi
	Hasta Que puntuaciones[i] >= 0 y puntuaciones[i] <= 100
FinPara

	
	
	Repetir
		Imprimir "======= RANKING GAMER ======="
		Imprimir "1. Mostrar todos los videojuegos"
		Imprimir "2. Mostrar el juego mejor valorado"
		Imprimir "3. Calcular la puntuación media"
		Imprimir "4. Buscar un videojuego por nombre"
		Imprimir "5. Mostrar los juegos aprobados"
		Imprimir "0. Salir"
		leer eleccion
		
		Segun eleccion Hacer
			1:
				Imprimir "Lista de juegos"
				Para i = 1 hasta 8 Con Paso 1 Hacer
					Imprimir "Juego ",i," : ",nombres(i)
				FinPara
			2:
				mejor = MejorPuntuacion(puntuaciones)
				Imprimir "El juego mas valorado es: ",mejor
			3:
				media = CalcularMedia(puntuaciones)
				Imprimir "La media de los juegos es: ",media
			4:
				Imprimir "Dime el nombre del juego"
				Leer encontrado
				buscar = BuscarJuego(nombres, encontrado)
				Imprimir "El juego buscado es: ",buscar
			5:
				aprobado = juegoAprobado(puntuaciones)
				Imprimir "Hay un total de: ",aprobado," juegos aprobados"
			De Otro Modo:
				Imprimir "No puedes elegir una opcion que no este entre 1 y 5"
		FinSegun
	Hasta Que eleccion == 0
	
FinAlgoritmo
