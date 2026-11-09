Algoritmo  BusquedaBinaria
	Definir i, inicio, finA, medio, num, busqueda, encontrado Como Entero
	Dimensionar num(10)
	
	num(1) = 2
	num(2) = 7
	num(4) = 12
	num(5) = 18
	num(6) = 27
	num(7) = 31
	num(8) = 36
	num(9) = 45
	num(10) = 51
	
	Imprimir "--Array ordenado--"
	Para i = 1 Hasta 10 Con Paso 1 Hacer
		Imprimir num(i)
	FinPara
	Imprimir "Dime el numero que quieres buscar: "
	Leer busqueda
	
	inicio = 1
	finA = 10
	encontrado = 0
	
	Mientras inicio <= finA Y encontrado = 0 Hacer
		medio = trunc((inicio + finA) / 2)
		Imprimir "Revisando opciones: ",inicio," a ",finA," centro en la posicion ",medio
		si num(medio) = busqueda Entonces
			encontrado = encontrado + 1
		SiNo
			si busqueda > num(medio) Entonces
				inicio = medio + 1
			SiNo
				finA = medio - 1
			FinSi
		FinSi
		
	FinMientras
	
	si encontrado = 1 Entonces
		Imprimir "El numero esta en la posicion: ",medio
	SiNo
		Imprimir "El numero no existe en la array"
	FinSi
	
FinAlgoritmo

