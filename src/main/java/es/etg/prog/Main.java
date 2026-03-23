package es.etg.prog;

import es.etg.prog.controller.PokedexController;
import es.etg.prog.view.PokedexView;

public class Main 
{
    public static void main( String[] args )
    {
        PokedexView vista = new PokedexView();

        PokedexController controlador = new PokedexController(vista);

        controlador.init();
    }
}
