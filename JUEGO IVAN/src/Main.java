import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Menú para elegir personaje (piratas)
        System.out.println("🏴‍☠️ ELIGE TU PIRATA 🏴‍☠️");
        System.out.println("1. Jack 'El Tuerto' (Espadachín)");
        System.out.println("2. Mara 'Tormenta' (Capitana)");
        System.out.println("3. Nico 'Garfio' (Bruto)");
        System.out.println("4. Lía 'Sombra' (Asesina)");
        System.out.println("5. Bruno 'Cañón' (Artillero)");

        int opcionClase = pedirOpcion(sc, 1, 5);

        // Creo el jugador con stats fijos según la opción
        Personaje jugador = new Personaje(opcionClase);
        System.out.println("\n✅ Has elegido: " + jugador.getNombre());

        // Creo el enemigo fijo
        Personaje enemigo = new Personaje(6);
        System.out.println("☠️ Enemigo: " + enemigo.getNombre());

        // Bucle principal: mientras ambos sigan vivos
        while (jugador.getPs() > 0 && enemigo.getPs() > 0) {

            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Atacar");
            System.out.println("2. Defenderse");
            System.out.println("3. Mostrar estadísticas");

            int opcionMenu = pedirOpcion(sc, 1, 3);

            if (opcionMenu == 1) {
                // Atacar: el método ya controla si falla o si sale especial
                int danio = jugador.atacar();

                if (danio == 0) {
                    System.out.println("❌ Tu ataque ha fallado!");
                } else {
                    enemigo.recibirDanio(danio);
                    System.out.println("🗡️ Le haces " + danio + " de daño.");
                }

            } else if (opcionMenu == 2) {
                // Defenderse: genero una defensa (a veces falla) y la guardo para el próximo golpe enemigo
                int defensa = jugador.defenderse();
                jugador.setDefensaActual(defensa);

                if (defensa == 0) {
                    System.out.println("❌ No has conseguido defenderte!");
                } else {
                    System.out.println("🛡️ Te cubres y reduces el próximo daño en " + defensa + ".");
                }

            } else {
                // Mostrar estadísticas (vida y stats)
                jugador.mostrarStats(enemigo);
            }

            // Turno del enemigo: SI sigue vivo y yo también
            if (enemigo.getPs() > 0 && jugador.getPs() > 0) {
                enemigo.turnoEnemigo(jugador);
            }

            // Vida al final de cada ronda
            System.out.println("\n📌 Vida " + jugador.getNombre() + ": " + jugador.getPs()
                    + " | Vida " + enemigo.getNombre() + ": " + enemigo.getPs());
        }

        // Resultado final
        if (jugador.getPs() <= 0) {
            System.out.println("\n💀 Te han mandado al fondo del mar... fin.");
        } else {
            System.out.println("\n🏆 ¡Has ganado el abordaje! Te llevas el tesoro 🏴‍☠️");
        }

        sc.close();
    }

    // Para que el usuario no pueda meter números raros y romper el programa
    private static int pedirOpcion(Scanner sc, int min, int max) {
        while (true) {
            System.out.print("Elige (" + min + "-" + max + "): ");
            if (sc.hasNextInt()) {
                int op = sc.nextInt();
                if (op >= min && op <= max) return op;
            } else {
                sc.next(); // limpio lo que ha escrito si no es número
            }
            System.out.println("❗ Opción inválida.");
        }
    }
}
