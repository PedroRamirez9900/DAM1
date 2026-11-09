Funcion descuento = PorcentajeDescuento(precio)
	
	si precio < 20 Entonces
		descuento = 0
	SiNo
		si precio < 50 Entonces
			descuento = 10
		SiNo
			si precio < 100 Entonces
				descuento = 20
			SiNo
				descuento = 30
			FinSi
		FinSi
	FinSi
FinFuncion

	
Funcion precioFinal = precioDescuento(precio)
		Definir descuento Como Real
		
		descuento = PorcentajeDescuento(precio)
		precioFinal = precio - (precio * descuento / 100)
FinFuncion

Algoritmo BlackFriday
	
	Definir precio ,precioFinal Como real
	Definir contador Como Entero
	Definir totalAntes, totalDespues, ahorro, productoMasCaro Como Real
	totalAntes = 0
	totalDespues = 0
	contador = 0
	productoMasCaro = 0
	
	Imprimir "Introduce el precio de los productos(0 para acabar)"
	Leer  precio
	
	mientras precio > 0 Hacer
		precioFinal = precioDescuento(precio)
		totalAntes = totalAntes + precio
		totalDespues = totalDespues + precioFinal
		contador = contador + 1
		
		si precio > productoMasCaro Entonces
			productoMasCaro = precio
		FinSi
		
		Imprimir "Di otro precio(0 para acabar)"
		Leer precio
		
	FinMientras
	
	ahorro = totalAntes - totalDespues
	
	Imprimir "Has comprado ",contador," productos"
	Imprimir "Total antes del descuento: ",totalAntes," $"
	Imprimir "Total despues del descuento: ",totalDespues," $"
	Imprimir "Dinero ahorrado: ",ahorro," $"
	Imprimir "Producto mas caro: ",productoMasCaro," $"
	
FinAlgoritmo
