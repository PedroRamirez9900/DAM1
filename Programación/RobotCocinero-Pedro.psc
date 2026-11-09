Algoritmo RobotCocinero
	Definir  precio, monedas, cambio, falta Como Entero
	Definir plato como entero
	Definir grande Como Caracter
	
	Imprimir "1. Pizza lunar- 8 monedas"
	Imprimir "2. Sopa de circuitos- 6 monedas"
	Imprimir "3. Hamburguesa invisible- 9 monedas"
	Imprimir "4. Ensalada marciana- 7 monedas"
	Imprimir "Elige un plato"
	leer plato
	
	Si plato>=1 y plato<=4 Entonces
		Segun plato Hacer
			1:
				Imprimir  "Pizza lunar"
				Imprimir "8 monedas"
				precio=precio+8
				
			2:
				Imprimir "Sopa de circuitos" 
				Imprimir "6 monedas" 
				precio=precio+6
				
			3:
				Imprimir "Hamburguesa invisible"
				Imprimir "9 monedas"
				precio=precio+9
				
			4:
				Imprimir "Ensalada marciana"
				Imprimir "7 monedas"
				precio=precio+7
		FinSegun
		
		Imprimir "Quieres una racion grande?(S/N)"
		Imprimir "Son 3 monedas mas"
		Leer grande
		
		si (Mayusculas(grande) == 'S') Entonces
			si plato <> 2 Entonces
				precio=precio+3
			SiNo
				Imprimir "La sopa de circuitos no se puede agrandar"
			FinSi
			
		FinSi
		
		Imprimir "Precio final: ", precio
		Imprimir "Cuantas monedas tienes?"
		Leer monedas
		
		si monedas>= precio Entonces
			cambio=monedas-precio
			Imprimir "Se ha hecho el cambio"
			Imprimir "Este es su cambio: ", cambio " monedas"
		SiNo
			falta=precio-monedas
			Imprimir "No tienes las monedas suficientes"
			Imprimir "le faltan ",falta "monedas"
			
		FinSi
		
	SiNo
		imprimir "No hay mas platos"
	FinSi
	
	
FinAlgoritmo


	
	
	