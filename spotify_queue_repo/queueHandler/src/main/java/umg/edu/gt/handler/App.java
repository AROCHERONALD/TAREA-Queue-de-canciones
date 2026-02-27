package umg.edu.gt.handler;

/**
 * Ejecución desde consola:
 *   java -jar target/queueHandler-1.0.0-shaded.jar
 *
 * Nota: Duraciones 5-30s (variadas).
 * Prioridad: 1 = alta, 2 = normal.
 */
public class App {

    public static void main(String[] args) {

        PlaylistPlayer player = new PlaylistPlayer();

        // Playlist Fuerza Regida (duraciones variadas)
player.add(new Song("TQM", "Fuerza Regida", 10, 1));
player.add(new Song("Bebe Dame", "Fuerza Regida", 12, 2));
player.add(new Song("Ch y la Pizza", "Fuerza Regida", 9, 1));
player.add(new Song("Sigo Chambeando", "Fuerza Regida", 11, 2));
player.add(new Song("Igualito a Mi Apa", "Fuerza Regida", 13, 2));
player.add(new Song("Billete Grande", "Fuerza Regida", 8, 1));
player.add(new Song("Harley Quinn", "Fuerza Regida", 14, 2));

        // Extensión: agregar una canción al frente (se reproduce inmediatamente según su prioridad)
        player.addNext(new Song("Intro (Next)", "System", 6, 1));

        // Validación de duplicados (bloquea si coincide título+artista)
        player.add(new Song("Billie Jean", "Michael Jackson", 15, 2));

        player.playAll();
    }
}
