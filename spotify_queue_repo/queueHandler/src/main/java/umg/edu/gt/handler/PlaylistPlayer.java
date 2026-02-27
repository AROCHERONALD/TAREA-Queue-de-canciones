package umg.edu.gt.handler;

import umg.edu.gt.data_structure.queue.Queue;

/**
 * Playlist con prioridad:
 * - Priority 1 se reproduce antes que priority 2
 * - Dentro de cada prioridad se respeta FIFO
 *
 * Implementa extensiones:
 * - addNext(song): inserta al frente (sin romper FIFO del resto)
 * - historial de reproducidas
 * - contador total y tiempo total
 * - barra de progreso visual
 * - skip(): permite saltar con teclado (s + Enter)
 */
public class PlaylistPlayer {

    private final Queue<Song> high = new Queue<>();
    private final Queue<Song> normal = new Queue<>();

    private final SongHistory history = new SongHistory();

    private int totalSongsPlayed = 0;
    private int totalSecondsPlayed = 0;

    private volatile boolean skipRequested = false;

    public void add(Song song) {
        if (isDuplicate(song)) {
            System.out.println("[LOG] Duplicate blocked: " + song.getTitle() + " - " + song.getArtist());
            return;
        }

        if (song.getPriority() == 1) high.enqueue(song);
        else normal.enqueue(song);
    }

    /** Inserta al frente de la cola de su prioridad. */
    public void addNext(Song song) {
        if (isDuplicate(song)) {
            System.out.println("[LOG] Duplicate blocked (addNext): " + song.getTitle() + " - " + song.getArtist());
            return;
        }

        if (song.getPriority() == 1) high.enqueueFront(song);
        else normal.enqueueFront(song);
    }

    public boolean isEmpty() {
        return high.isEmpty() && normal.isEmpty();
    }

    public void requestSkip() {
        skipRequested = true;
    }

    public void playAll() {
        System.out.println("[LOG] Starting playlist...");
        startInputListener();

        while (!isEmpty()) {
            Song current = nextSong();

            System.out.println("[LOG] Now playing: " + current.toString());

            skipRequested = false;

            int duration = current.getDurationSeconds();
            for (int sec = 1; sec <= duration; sec++) {
                if (skipRequested) {
                    System.out.println("[LOG] Skipped: " + current.getTitle());
                    break;
                }

                totalSecondsPlayed++;

                System.out.println("[LOG] Playing: " + current.getTitle()
                        + " | " + sec + "s / " + duration + "s "
                        + progressBar(sec, duration));

                sleep1s();
            }

            totalSongsPlayed++;
            history.push(current);

            System.out.println("[LOG] Finished: " + current.getTitle());
            System.out.println();
        }

        System.out.println("[LOG] Playlist finished.");
        System.out.println("[LOG] Total songs played: " + totalSongsPlayed);
        System.out.println("[LOG] Total time played: " + totalSecondsPlayed + "s");
        history.print();
    }

    private Song nextSong() {
        // prioridad 1 primero
        if (!high.isEmpty()) return high.dequeue();
        return normal.dequeue();
    }

    private boolean isDuplicate(Song song) {
        // valida en colas pendientes
        return high.contains(song) || normal.contains(song);
    }

    private static void sleep1s() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            // reestablece la bandera de interrupción
            Thread.currentThread().interrupt();
        }
    }

    private static String progressBar(int current, int total) {
        int slots = 10;
        int filled = (int) Math.round((current * 1.0 / total) * slots);
        if (filled > slots) filled = slots;
        if (filled < 0) filled = 0;

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < slots; i++) sb.append(i < filled ? "#" : "-");
        sb.append("] ");
        sb.append(current).append("s / ").append(total).append("s");
        return sb.toString();
    }

    private void startInputListener() {
        // Hilo daemon que escucha 's' + Enter para skip
        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    byte[] buf = new byte[64];
                    while (true) {
                        int n = System.in.read(buf);
                        if (n <= 0) continue;

                        String input = new String(buf, 0, n).trim().toLowerCase();
                        if ("s".equals(input) || "skip".equals(input)) {
                            requestSkip();
                        }
                    }
                } catch (Exception ignored) {
                    // Si no hay consola o falla lectura, simplemente no se soporta skip.
                }
            }
        });
        t.setDaemon(true);
        t.start();
        System.out.println("[LOG] Controls: type 's' + Enter to skip current song.");
    }
}
