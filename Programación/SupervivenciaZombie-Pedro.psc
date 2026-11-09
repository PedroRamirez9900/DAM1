Algoritmo SupervivenciaZombie
	
	Definir vida, comida, municion, dia, eleccion Como Entero
    Definir cantidad Como Entero
	
	vida = 100
    comida = 50
    municion = 10
    dia = 1
	
	Mientras dia <= 10 Y EstaVivo(vida) Hacer
		
        Escribir "========================"
        Escribir "        DIA ", dia
        Escribir "========================"
        Escribir ""
        Escribir "Vida: ", vida
        Escribir "Comida: ", comida
        Escribir "Municion: ", municion
        Escribir ""
        Escribir "¿Que quieres hacer?"
        Escribir "1. Buscar comida"
        Escribir "2. Buscar municion"
        Escribir "3. Descansar"
		Leer opcion
		
        Segun opcion Hacer
            1:
                cantidad = BuscarComida(comida)
                comida = comida + cantidad
                Escribir "Has encontrado ", cantidad, " de comida"
				
            2:
                cantidad = BuscarMunicion(municion)
                municion = municion + cantidad
                Escribir "Has encontrado ", cantidad, " balas"
				
            3:
                vida = Descansar(vida)
                Escribir "Has descansado y recuperado vida"
				
            De Otro Modo:
                Escribir "Opcion no valida"
        FinSegun
		
        vida = vida - 10
		
        dia = dia + 1
		
    FinMientras
	
	Si vida > 0 Entonces
        Escribir "Has sobrevivido 10 dias!"
    SiNo
        Escribir "Has muerto..."
    FinSi
	
FinAlgoritmo



Funcion cantidad = BuscarComida(comida)
    cantidad = Aleatorio(5,20)
FinFuncion


Funcion cantidad = BuscarMunicion(municion)
    cantidad = Aleatorio(1,6)
FinFuncion


Funcion nuevaVida = Descansar(vida)
	
    nuevaVida = vida + 5
	
    Si nuevaVida > 100 Entonces
        nuevaVida = 100
    FinSi
	
FinFuncion


Funcion vivo = EstaVivo(vida)
	
    Si vida > 0 Entonces
        vivo = Verdadero
    SiNo
        vivo = Falso
    FinSi
	
FinFuncion


