/*Suponiendo un estanque de gasolina (gas) con capacidad 70 litros, se requiere un programa que pida la medida actual en litros y
mostrar el resultado de la forma: Insuficiente, Suficiente, Medio...
La medida o capacidad actual del estanque puede ser en tipo double, para una mejor precisión, pero tambien puede ser del tipo int.

Si la capacidad actual es 70 litros: imprimir Estanque lleno
Si está entre 60 y menor a 70: imprimir Estanque casi lleno
Si está entre 40 y menor a 60: imprimir Estanque 3/4
Si está entre 35 y menor a 40: imprimir Medio Estanque
Si está entre 20 y menor a 35: imprimir Suficiente
Si está entre 1 y menor a 20: imprimir Insuficiente*/

import java.util.Scanner;

public class SistemaEstanqueDeGasolina {
    public static void main(String[] args) {

        // Scanner para leer datos ingresados por el usuario desde el teclado
        Scanner scanner = new Scanner(System.in);

        // Solicita al usuario la cantidad de combustible actual
        System.out.println("Ingrese su medida actual de combustible: ");

        // Se utiliza double para permitir valores con decimales
        double gas = scanner.nextDouble();

        // Evaluamos el estado del estanque según la cantidad de combustible
        if (gas == 70){
            System.out.println("Estanque lleno!");
        } else if (gas >= 60 && gas < 70) {
            System.out.println("Estanque casi lleno");
        } else if (gas >= 40 && gas < 60) {
            System.out.println("Estanque 3/4");
        } else if (gas >= 35 && gas < 40) {
            System.out.println("Medio tanque");
        } else if (gas >= 20 && gas < 35) {
            System.out.println("Suficiente");
        } else if (gas >= 1 && gas < 20) {
            System.out.println("Insuficiente");
        }else {
            // En caso de que el valor ingresado no esté dentro del rango válido
            System.out.println("Valor ingresado invalido");
        }
    }
}

