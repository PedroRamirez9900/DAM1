Funcion OrdenarNotas(notas)
	Definir totalCambios, pivote, cambio, rep Como Entero
	
	Repetir
		totalCambios = 0
		Para  rep = 1 Hasta  4 con paso 1 Hacer
			si notas(rep) < notas(rep+1) Entonces
				pivote = notas(rep)
				notas(rep) = notas(rep+1)
				notas(rep+1) = pivote
				totalCambios = totalCambios + 1
			FinSi
		FinPara
	Hasta Que totalCambios == 0
	
	
FinFuncion

Algoritmo OrdenarArrays
	Definir notas, totalCambios, pivote Como Entero
	Dimensionar listaNumeros(5)
	
	Escribir "Dime las notas"
	Para i = 1 Hasta 5 Hacer
		Escribir "Introduce la nota ", i, ":"
		Leer listaNumeros(i)
	FinPara
	
	OrdenarNotas(listaNumeros)
	
	Escribir ""
	Escribir "Notas ordenadas de mayor a menor"
	Para i = 1 Hasta 5 Hacer
		Escribir "Posición ", i, ": ", listaNumeros(i)
	FinPara
	
	
FinAlgoritmo
