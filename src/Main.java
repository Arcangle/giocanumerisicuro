public class Main {

    public static void main(String[] args) throws InterruptedException {
        long startTimeMain = System.currentTimeMillis();
        System.out.println("--- Inizio programma GiocaNumeri Sicuro ---");

        Giocatore g1 = new Giocatore("Mario");
        Giocatore g2 = new Giocatore("Luigi");

        Thread t1 = new Thread(g1, g1.getNome());
        Thread t2 = new Thread(g2, g2.getNome());

        // Avvio primo thread ed attesa della sua conclusione per sincronizzare l'input tastiera
        t1.start();
        t1.join();

        // Avvio secondo thread
        t2.start();
        t2.join();

        long elapsedTimeMain = System.currentTimeMillis() - startTimeMain;
        System.out.println("\n--- Fine programma Main (Tempo totale: " + elapsedTimeMain + " ms) ---");
    }
}