
Funcion lista = darNotas(notas)
	Definir aprobado Como Entero
	Para  i = 1 Hasta 5 Con Paso 1 Hacer
		Imprimir notas(i)
		
		si notas(i) >= 5 Entonces
			aprobado = aprobado + 1
			
		FinSi
	FinPara
	Imprimir "Hay ",aprobado," aprobados"
	
FinFuncion

Funcion ordernadosMayMen(notas)
	Definir orden Como Logico
	Definir i Como Entero
	
	orden = Verdadero
	
	Para  i = 1 Hasta 4 Hacer
		si notas(i) < notas(i+1)
			orden = Falso
		FinSi
	FinPara
	
	si orden == Falso Entonces
		Imprimir "El listado no esta ordenado"
	SiNo
		Imprimir "El listado esta ordenado"
	FinSi
	
FinFuncion


Algoritmo GestionNotas
	Definir notas Como Real
	Definir aprobado Como Entero
	Dimensionar notas(5)
	
	Para  i = 1 Hasta 5 Con Paso 1 Hacer
		Repetir
			
			Imprimir "dime la nota: ",i
			Leer notas(i)
			
			si notas(i) < 0 o notas(i) > 10 Entonces
				Imprimir "La nota tiene que estar entre 1 y 10"
			FinSi
		Hasta Que notas(i) >= 0 y notas(i) <= 10
	FinPara
	Imprimir lista = darNotas(notas)
	ordernadosMayMen(notas)
	
	
	
	
FinAlgoritmo
