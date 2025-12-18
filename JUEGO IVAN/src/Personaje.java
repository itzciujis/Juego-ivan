import java.util.Random;

public class Personaje {

    private String nombre;
    private int ps;
    private int danio;
    private int ataqueCargado;

    // Esto lo uso para que la defensa solo sirva para 1 golpe (el siguiente del enemigo)
    private int defensaActual = 0;

    private final Random rand = new Random();

    // 1-5 son mis piratas, 6 es el enemigo fijo
    public Personaje(int opcionClase) {
        checkClass(opcionClase);
    }

    // ------------------ MÉTODOS QUE ME PIDEN ------------------

    // ATAQUE: genero random para saber si fallo o no, y si sale especial o normal
    public int atacar() {
        int prob = rand.nextInt(100); // 0..99

        // 20% de fallar (me lo pide el enunciado)
        if (prob < 20) return 0;

        // 15% de ataque cargado/especial
        if (prob > 85) {
            System.out.println("💥 " + nombre + " usa ATAQUE ESPECIAL!");
            return ataqueCargado;
        }

        // Ataque normal con un mini random para que no sea siempre igual
        int variacion = rand.nextInt(9) - 4; // -4..+4
        int d = danio + variacion;
        if (d < 1) d = 1;
        return d;
    }

    // DEFENDERSE: genero un número que reduce daño, pero a veces falla
    public int defenderse() {
        int prob = rand.nextInt(100);

        // 30% falla (entonces defensa = 0)
        if (prob < 30) return 0;

        // defensa entre 6 y 18
        return 6 + rand.nextInt(13);
    }

    // ENEMIGO: toda la lógica suya aquí (o ataca o se cura)
    public void turnoEnemigo(Personaje jugador) {

        int decision = rand.nextInt(100);

        // 25% de curarse si va tocado (si no, sería demasiado roto)
        if (decision < 25 && this.ps <= 90) {
            int cura = 12 + rand.nextInt(19); // 12..30
            this.ps += cura;
            System.out.println("\n🩹 " + nombre + " se bebe un ron raro y se cura +" + cura + " PS!");
            return;
        }

        // Si no se cura, ataca
        int danioHecho = this.atacar();

        // Aplico la defensa del jugador SOLO a este golpe
        int defensa = jugador.getDefensaActual();
        jugador.setDefensaActual(0);

        int danioFinal = danioHecho - defensa;
        if (danioFinal < 0) danioFinal = 0;

        if (danioHecho == 0) {
            System.out.println("\n❌ " + nombre + " falla su ataque!");
        } else {
            System.out.println("\n☠️ " + nombre + " ataca!");
            if (defensa > 0) System.out.println("🛡️ Tu defensa reduce " + defensa + " de daño.");
            jugador.recibirDanio(danioFinal);
            System.out.println("💢 Te hace " + danioFinal + " de daño.");
        }
    }

    // Mostrar estadísticas: vida de ambos (y ya que estoy muestro daño también)
    public void mostrarStats(Personaje enemigo) {
        System.out.println("\n📊 ESTADÍSTICAS");
        System.out.println("Jugador: " + this.nombre + " | PS: " + this.ps + " | Daño: " + this.danio + " | Especial: " + this.ataqueCargado);
        System.out.println("Enemigo: " + enemigo.nombre + " | PS: " + enemigo.ps + " | Daño: " + enemigo.danio + " | Especial: " + enemigo.ataqueCargado);
    }

    // ------------------ FUNCIONES AUXILIARES ------------------

    public void recibirDanio(int d) {
        ps -= d;
        if (ps < 0) ps = 0;
    }

    // ------------------ PERSONAJES (STATS FIJOS) ------------------

    public void checkClass(int clasePJ) {
        if (clasePJ == 1) setStatsJack();
        else if (clasePJ == 2) setStatsMara();
        else if (clasePJ == 3) setStatsNico();
        else if (clasePJ == 4) setStatsLia();
        else if (clasePJ == 5) setStatsBruno();
        else if (clasePJ == 6) setStatsBarbanegra();
    }

    private void setStatsJack() { // espadachín equilibrado
        nombre = "Jack 'El Tuerto'";
        ps = 150;
        danio = 28;
        ataqueCargado = 75;
    }

    private void setStatsMara() { // capitana: menos vida, pero pega fuerte
        nombre = "Mara 'Tormenta'";
        ps = 125;
        danio = 34;
        ataqueCargado = 95;
    }

    private void setStatsNico() { // bruto: mucha vida, menos daño
        nombre = "Nico 'Garfio'";
        ps = 180;
        danio = 22;
        ataqueCargado = 65;
    }

    private void setStatsLia() { // asesina: rápido y buen especial
        nombre = "Lía 'Sombra'";
        ps = 135;
        danio = 30;
        ataqueCargado = 85;
    }

    private void setStatsBruno() { // artillero: especial alto
        nombre = "Bruno 'Cañón'";
        ps = 140;
        danio = 26;
        ataqueCargado = 105;
    }

    private void setStatsBarbanegra() { // enemigo fijo
        nombre = "Barbanegra del Abismo";
        ps = 170;
        danio = 26;
        ataqueCargado = 90;
    }

    // ------------------ GETTERS / SETTERS ------------------

    public String getNombre() { return nombre; }
    public int getPs() { return ps; }

    public int getDefensaActual() { return defensaActual; }
    public void setDefensaActual(int defensaActual) { this.defensaActual = defensaActual; }
}
