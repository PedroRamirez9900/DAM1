Algoritmo  Ejercicio4
	
    Definir num Como Entero
    Definir dia Como Caracter
	
    Escribir "Introduce un numero del 1 al 7:"
    Leer num
	
    dia = DiaSemana(num)
	
    Escribir "Dia correspondiente: ", dia
	
FinAlgoritmo

Funcion nombre = DiaSemana(num)
	
    Segun num Hacer
        1:
            nombre = "Lunes"
        2:
            nombre = "Martes"
        3:
            nombre = "Miercoles"
        4:
            nombre = "Jueves"
        5:
            nombre = "Viernes"
        6:
            nombre = "Sabado"
        7:
            nombre = "Domingo"
        De Otro Modo:
            nombre = "Dia no valido"
    FinSegun
	
FinFuncion