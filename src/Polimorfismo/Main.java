package Polimorfismo;

public class Main {
    public static void main(String[] args) {

        // Creamos dos guerreros y un enemigo.
        Guerrero aldo = new Guerrero("Aldo", 5, 100, 20, "Espada");
        Guerrero kai  = new Guerrero("Kai",  4, 90, 25, "Hacha");

        // Cuando tengas la clase Mago creada, instancia dos objetos
        
        // Creamos un enemigo con nombre, nivel, HP y ataque.
        Personaje enemigo = new Personaje("Ogro", 10, 200, 15);


        // ═══════════════════════════════════════════════════════════════
        // ESCENA 1: SIN POLIMORFISMO
        // ═══════════════════════════════════════════════════════════════
        // Cada personaje ataca por su cuenta. Si mañana sumamos 5 más,
        // hay que agregar 5 líneas acá.

        System.out.println("=== SIN POLIMORFISMO ===");
        aldo.atacar(enemigo);
        kai.atacar(enemigo);

        // Cuando tengas los dos magos, atacá con cada uno al enemigo

        System.out.println("\n=== CON POLIMORFISMO ===");
        // ═══════════════════════════════════════════════════════════════
        // ESCENA 2: CON POLIMORFISMO
        // ═══════════════════════════════════════════════════════════════
        // Metemos los MISMOS personajes en una lista de Personaje.
        // Un solo for los recorre a todos, sin importar qué son en concreto.
        //
        // TU TAREA:
        //  - Creá un ArrayList<Personaje> ejercito.
        //  - Agregá cuatro personajes
        //  - Recorrelo con un for y hacé que cada uno ataque al enemigo.


        // ═══════════════════════════════════════════════════════════════
        // ESCENA 3: MOSTRAR EL ESTADO DEL EJÉRCITO
        // ═══════════════════════════════════════════════════════════════
        // Con el mismo ejercito de arriba, recorrelo con otro for y llamá
        // a mostrarInfo() de cada uno. Fijate que también acá el polimorfismo
        // actúa: los Guerreros muestran su arma, y los Magos su hechizo.

        System.out.println("\n=== ESTADO DEL EJÉRCITO ===");
        // ... tu código acá ...
    }
}