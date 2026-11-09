Algoritmo Ejercicio2
	
    Definir celsius, fahrenheit Como Real
	
    Escribir "Introduce la temperatura en grados Celsius:"
    Leer celsius
	
    fahrenheit <- ConvertirCelsiusAFahrenheit(celsius)
	
    Escribir "Temperatura en Fahrenheit: ", fahrenheit
	
FinAlgoritmo

Funcion f = ConvertirCelsiusAFahrenheit(c)
	
    f = (c * 9 / 5) + 32
	
FinFuncion
