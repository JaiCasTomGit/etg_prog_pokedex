# Pokédex 
## Jaime Castro Tomás 1º DAW

## Info sobre programa

Se han creado las carpetas Controller y View. En ellas se guarda los archivos .java que almacenarán la información sobre el menú y cómo se tiene que ejecutar.

### View
En esta carpeta se introduce el archivo PokedexView.java, el cuál tiene la función mostrarMenu(), que muestra por pantalla las opciones del menú de la Pokédex. 
También leerString() y leerEntero(), se usarán en el Controller para poder ejecutar el menú y aceptar entradas de teclado, así ganando interacción con el usuario.

### Controller

Utiliza PokedexView para poder ejecutar el menú desde esta clase, siempre que la entrada de teclado de tipo String no sea la de la constante SALIR, en la primera instancia esta será "2". El método que se ha creado para que esto funcione es init().

### Main

Llama tanto a View como a Controller, creando nuevos objetos de PokedexView y PokedexController, luego ejecuta el método init() de PokédexController.