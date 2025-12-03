/*Obtener el nombre mas largo de tres personas, según los siguientes requerimientos:

-Mediante el teclado pedir el nombre completo (nombre + apellido) de tres miembros de la familia o amigos usando la clase JOptionPane y método showInputDialog().
-Calcular e Imprimir el nombre de la persona que tenga el nombre más largo (en cantidad de caracteres) (Imprimir sólo uno de los tres, el de más caracteres en el nombre.)
-Podría usar .split(" "); del objeto String para separar nombre y apellido en un arreglo, y con el indice cero accedemos al nombre de la persona.
¡Restricción no usar loops en el desarrollo de la tarea!

Ejemplo del resultado: "Guillermo Doe tiene el nombre más largo."
*/

import javax.swing.*;

public class NombreMasLargo {
    public static void main(String[] args) {

        // Pedimos los nombres completos a traves de una ventana
        String nombreCompleto1 = JOptionPane.showInputDialog("Ingrese el nombre completo del primer miembro de la familia o amigos: ");
        String nombreCompleto2 = JOptionPane.showInputDialog("Ingrese el nombre completo del segundo miembro de la familia o amigos: ");
        String nombreCompleto3 = JOptionPane.showInputDialog("Ingrese el nombre completo del tercer miembro de la familia o amigos: ");

        // Separamos nombre y apellido con arreglos
        String[] arreglo1 = nombreCompleto1.split(" ");
        String[] arreglo2 = nombreCompleto2.split(" ");
        String[] arreglo3 = nombreCompleto3.split(" ");

        // Obtenemos el largo del nombre (posición 0 del arreglo)
        int nombreLargo1 = arreglo1[0].length();
        int nombreLargo2 = arreglo2[0].length();
        int nombreLargo3 = arreglo3[0].length();

        // Comparamos cuál nombre es más largo
        if (nombreLargo1 >= nombreLargo2 && nombreLargo1 >= nombreLargo3){
            JOptionPane.showMessageDialog(null, "El nombre mas largo ingresado es: " + arreglo1[0]);
        } else if (nombreLargo2 >= nombreLargo1 && nombreLargo2 >= nombreLargo3) {
            JOptionPane.showMessageDialog(null, "El nombre mas largo ingresado es: " + arreglo2[0]);
        }else {
            JOptionPane.showMessageDialog(null, "El nombre mas largo ingresado es: " + arreglo3[0]);
        }


    }
}
