package es.etg.prog.view;
import java.util.Scanner;

public class PokedexView {
    private Scanner entrada = new Scanner(System.in);
    int SALIR = 2;
    String CABEZA = "Selecciona una opción";
    String OPC2 = "2. SALIR";
    public void mostrarMenu(){
        int seleccion=0;
        //Crear opciones y al menos una para salir del método
        while (seleccion != SALIR){
            System.out.println(CABEZA);
            System.out.println(OPC2);
        }
    }

    public void leerString(){
        //Lee valor por teclado
        String valorA = entrada.nextLine();
    }

    public void leerEntero(){
        //Lee valor númerico por teclado
        int valorB = entrada.nextInt();
    }
}
