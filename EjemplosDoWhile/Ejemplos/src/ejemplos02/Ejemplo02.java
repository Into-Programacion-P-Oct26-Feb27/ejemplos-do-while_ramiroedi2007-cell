/*
 Al ejecutar el siguiente código, el usuario puede salir del ciclo cuando
ingrese las siguientes opciones
s
si
yes
y

 */
package ejemplos02;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejemplo02 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        String cadenaFinal = "";
        double nota;
        boolean bandera = true;
        String salida;
        do {
            System.out.println("Ingrese calificación");
            nota = entrada.nextDouble();
            cadenaFinal = String.format("%s%.2f\n", cadenaFinal, nota);
            entrada.nextLine(); // limpieza de buffer

            System.out.println("Ingrese si desea salir del ciclo ");
            salida = entrada.nextLine();

            if (salida.equals("s")||salida.equals("yes")||salida.equals("y")
                    || salida.equals("si")) { // f
                bandera = false;
            }

        } while (bandera); // (bandera==true)

        System.out.printf("Listado de Notas\n%s\n", cadenaFinal);
    }
}
/*
Hice un si con varias salida.equals y un or para que ingrese cada uno de lo que
pide para salir del programa, pero tambien hice de otra forma con varios si 
ya que da lo mismo pero de una manera mas extensa.
*/