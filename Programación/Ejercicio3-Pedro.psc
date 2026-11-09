Algoritmo  Ejercicio3
	
    Definir n1, n2, n3, mayor Como Entero
	
    Escribir "Introduce tres numeros:"
    Leer n1, n2, n3
	
    mayor = MaximoTres(n1, n2, n3)
	
    Escribir "El numero mayor es: ", mayor
	
FinAlgoritmo

Funcion mayor = MaximoTres(a, b, c)
	
    mayor = a
	
    Si b > mayor Entonces
        mayor = b
    FinSi
	
    Si c > mayor Entonces
        mayor = c
    FinSi
	
FinFuncion
