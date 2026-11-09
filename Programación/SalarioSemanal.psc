Algoritmo Practica
	//defino las variables
	Definir semana Como Real
	Definir salarioPorHora Como Real
	definir total Como real 
	Definir masdinero Como Real
	//pregunto horas y salario 
	Imprimir "Cuantas horas has trabajado esta semana?";
	Leer semana;
	Imprimir "Cuanto cobras por hora?";
	Leer  salarioPorHora;
	//si tiene menos de 40 horas sigo
	Si semana > 40 Entonces
		Imprimir "No puedes trabajar mas de 40 horas a la semana"
		
	SiNo
		total = semana * salarioPorHora
		Imprimir "Has cobrado ",total," euros esta semana";
		Si total > 3000 Entonces
			Imprimir "Eres el puto amo campeon"
	
			
		Fin Si
	
		Imprimir "Fin del programa"
	fin si

	
	
	
FinAlgoritmo
