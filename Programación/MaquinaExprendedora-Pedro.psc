Algoritmo MaquinaExprendedora
	Definir monedas, gastado, eleccion, precio, faltan, compra Como Entero
	
	monedas = 20
Repetir
	Imprimir "La maquina ofrece: "
	Imprimir "1.Calcetín de invisibilidad: 5 monedas"
	Imprimir "2.Paraguas antigravedad: 8 monedas"
	Imprimir "3.Galleta que habla: 3 monedas"
	Imprimir "4.Finalizar la compra"
	Leer eleccion
	
			
		Segun eleccion Hacer
			1:
				precio = 5
				si monedas >= precio Entonces
					Imprimir "Su precio es de 5 monedas"
					monedas	= monedas - precio
					gastado = gastado + precio
					compra = compra + 1
					Imprimir "Has elegido el calcetin de invisibilidad"
					Imprimir "Te quedan ",monedas," monedas"
				SiNo
					faltan = precio - monedas
					Imprimir "No tienes suficientes monedas, te faltan ",faltan," monedas"
				FinSi
				
			2:
				precio = 8
				si monedas >= precio Entonces
					Imprimir "Su precio es de 8 monedas"
					monedas	= monedas - precio
					gastado = gastado + precio
					compra = compra + 1
					Imprimir "Has elegido Paraguas antigravedad"
					Imprimir "Te quedan ",monedas," monedas"
				SiNo
					faltan = precio - monedas
					Imprimir "No tienes suficientes monedas, te faltan ",faltan," monedas"
				FinSi
			3:	
				precio = 3
				si monedas >= precio Entonces
					Imprimir "Su precio es de 3 monedas"
					monedas	= monedas - precio
					gastado = gastado + precio
					compra = compra + 1
					Imprimir "Has elegido la Galleta que habla"
					Imprimir "Te quedan ",monedas," monedas"
				SiNo
					faltan = precio - monedas
					Imprimir "No tienes suficientes monedas, te faltan ",faltan," monedas"
				FinSi
			4:
				Imprimir "Finalizando compra"
				
			De Otro Modo:
				Imprimir "No hay mas opciones"
				
		Fin Segun		
	Hasta Que eleccion = 4
	
	Imprimir "Has gastado ",gastado," monedas"
	Imprimir "Te quedan ",monedas," monedas"
	
	si compra > 0 Entonces
		Imprimir "Has comprado ",compra," objetos"
	SiNo
		Imprimir "No has comprado ningun objeto"
	FinSi
	
FinAlgoritmo
