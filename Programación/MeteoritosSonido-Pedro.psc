Algoritmo MeteoritosRaros
	
	Definir meteoritos, noche, sonido Como Entero
	Definir totalMet, nochesPe Como Entero
	Definir MSonido, nocheMSon como entero
	
	
	
	Para noche = 1 Hasta 7 Con Paso 1 Hacer
		
		Imprimir "noche ", noche
		Imprimir "Cuantos meteoritos has visto?"
		Leer meteoritos
		Imprimir "Que sonido a registrado? 0-100"
		Leer  sonido
		
		Mientras sonido < 0 o sonido > 100 Hacer
			Imprimir "Error, ese numero de sonido no esta dentro del rango permitido"
			Imprimir "El sonido tiene que estar entre 0 y 100"
			Leer sonido
		FinMientras
		
		totalMet = totalMet + meteoritos
		
		si sonido > MSonido Entonces
			MSonido = sonido
			nocheMSon = noche
		FinSi
		
		si meteoritos > 20 o sonido >= 80 Entonces
			Imprimir "La noche es peligrosa"
			nochesPe = nochesPe + 1
		SiNo
			Imprimir "La noche es tranquila"
		FinSi
		
	FinPara
	
	Imprimir "Total de meteoritos: ",totalMet
	Imprimir "Noches peligrosas: ",nochesPe
	Imprimir "Mayor nivel de sonido: ", MSonido
	Imprimir "Registrado en la noche: ",nocheMSon
	
	si nochesPe > 3 Entonces
		Imprimir "Hace falta activar el escudo"
	FinSi
	
	
	
	
	
	
FinAlgoritmo
