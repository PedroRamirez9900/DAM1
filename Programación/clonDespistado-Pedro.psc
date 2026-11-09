Algoritmo clonDespistado
	
	Definir clon, defect, cient, expl Como Entero
	
	Imprimir "Cuantos clones se han fabricado?"
	Leer clon
	
	Para contador = 1 Hasta clon Con Paso 1 Hacer
		
		si contador % 4 = 0 Entonces
			Imprimir "El clon ", contador ," es defectuoso"
			defect = defect + 1
		SiNo
			Imprimir "Activando clon ",contador
			si contador % 2 = 0 Entonces
				Imprimir "Es científico"
				cient = cient + 1
			SiNo
				Imprimir "Es explorador"
				expl = expl + 1
			FinSi
		FinSi
	FinPara
	
	Imprimir "Hay ",defect," clones defectuosos"
	Imprimir expl," clones son exploradores"
	Imprimir "Y ",cient," son cientificos"
	
	
FinAlgoritmo
