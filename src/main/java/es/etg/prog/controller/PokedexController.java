package es.etg.prog.controller;

import es.etg.prog.view.PokedexView;

public class PokedexController {

    String SALIR = "2";

    private final PokedexView view;

    public PokedexController(PokedexView muestra){
        view=muestra;
    }
    
    public void init(){
        String opcion;
        do{
        view.mostrarMenu();
        opcion = view.leerString();
        } while (!opcion.equals(SALIR));
        
    }
}
