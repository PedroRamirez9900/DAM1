Funcion  media = CalculoMedia(puntuaciones)
	Definir suma Como Entero
	suma = 0
	para i = 1 Hasta 5 Con Paso 1	Hacer
		suma = suma + puntuaciones(i)
	FinPara
	media = suma / 5
FinFuncion

Funcion maximo = BuscarMaximo(puntuaciones)
	puntMax = puntuaciones(1)
	Para i = 1 Hasta 5 Con Paso 1 Hacer
		si maximo < puntuaciones(i) Entonces
			maximo = puntuaciones(i)
		FinSi
	FinPara
	
FinFuncion

Funcion superadas = PartidasSuperadas(puntuaciones)
	Definir superadas Como Entero
	superadas = 0
	Para i = 1 Hasta 5 Con Paso 1 Hacer
		si puntuaciones(i) >= 50 Entonces
			superadas = superadas + 1
		FinSi
	FinPara
FinFuncion


Algoritmo DesafioPunt
	Definir puntuaciones, i, eleccion Como Entero
	Dimensionar puntuaciones(5)
	
	Imprimir "Dime las puntuaciones de las 5 partidas(entre 0 y 100)"
	Para i = 1 Hasta 5 Con Paso 1 Hacer
		Repetir
			Imprimir "Partida ",i,":"
			Leer puntuaciones(i)
			si puntuaciones(i) < 0 o puntuaciones(i) > 100 Entonces
				Imprimir "Error: No puedes elegir un numero que no este en el rango de 0 a 10"
			FinSi
		Hasta Que puntuaciones(i) >= 0 o puntuaciones(i) <= 100
FinPara

	Repetir	
		Imprimir  "MIS PUNTUACIONES"
		Imprimir "1. Mostrar todas las puntuaciones"
		Imprimir "2. Calcular la puntuación media"
		Imprimir "3. Mostrar la puntuación más alta"
		Imprimir "4. Contar partidas superadas"
		Imprimir "0. Salir"
		Imprimir "Selecciona una opción:"
		Leer eleccion
			
			Segun eleccion Hacer
				1:
					Imprimir "Lista de puntos"
					Para i = 1 hasta 5 Con Paso 1 Hacer
						Imprimir "Partida ",i," : ",puntuaciones(i)," puntos"
					FinPara
				2:
					media = CalculoMedia(puntuaciones)
					Imprimir "La media de las puntuaciones es ",media
				3:
					maximo = BuscarMaximo(puntuaciones)
					Imprimir "La puntuacion mas alta es ",maximo
				4:
					superadas = PartidasSuperadas(puntuaciones)
					Imprimir "Las partidas superadas son ",superadas
				De Otro Modo:
					Imprimir "Opccion incorrecta: Elige entre 0 y 4"
			FinSegun
		Hasta Que eleccion == 0
		Imprimir "Has finalizado la prueba"
	

	
FinAlgoritmo
