/*Mostrar ordenados dos números
El desafío es un programa que pida dos números y los muestre ordenados de mayor a menor.
Podría ser utilizando operador ternario*/

import java.util.Scanner;

public class MostrarDosNumerosOrdenados {
    public static void main(String[] args) {

        // Variables donde se almacenará el número mayor y el menor
        int mayor = 0;
        int menor = 0;

        // Scanner para leer datos desde el teclado
        Scanner scanner = new Scanner(System.in);

        // Solicita el primer número
        System.out.println("Ingrese un primer numero: ");
        int num1 = scanner.nextInt();

        // Solicita el segundo número
        System.out.println("Ingrese un segundo numero: ");
        int num2 = scanner.nextInt();

        // Muestra los números ingresados por el usuario
        System.out.println("Numeros ingresados: " + num1 +", "+ num2);

        // Operador ternario para determinar el número mayor
        mayor = (num1 > num2) ? num1 : num2;

        // Operador ternario para determinar el número menor
        menor= (num1 > num2) ? num2 : num1;

        // Muestra los resultados ordenados
        System.out.println("El numero mayor ingresado es: " + mayor);
        System.out.println("El numero menor ingresado es: " + menor);

    }
}
