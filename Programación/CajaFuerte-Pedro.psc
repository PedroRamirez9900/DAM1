Algoritmo CajaFuerte
	Definir contrasena Como caracter
	Definir intentos Como Entero
	contrasena = 'MEGALASER'
	intentos = 2
	
	Imprimir "Cual es la contraseña?"
	Leer contrasena
	
	
		Si (Mayusculas(contrasena)) = 'MEGALASER' Entonces
			Imprimir "Contraseña correcta"
		SiNo
			Mientras intentos > 0 Hacer
				Imprimir "Contraseña incorrecta, te quedan ",intentos," intentos mas"
				Imprimir "Cual es la contraseña?"
				Leer contrasena
				intentos = intentos - 1
			Fin Mientras	
		Fin Si
	
FinAlgoritmo
