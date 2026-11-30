import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Giocatore implements Runnable {
    private String nome;
    private String parola;
    private int numero;
    private int punteggio;

    public Giocatore(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public String getParola() {
        return parola;
    }

    public void setParola(String parola) {
        this.parola = parola;
    }

    public int getPunteggio() {
        return punteggio;
    }

    public void setPunteggio(int punteggio) {
        this.punteggio = punteggio;
    }

    // Cifratura con Cifrario di Cesare: +6 posizioni
    private String cifraParola(String testo) {
        StringBuilder cifrata = new StringBuilder();
        for (char c : testo.toCharArray()) {
            if (Character.isLetter(c)) {
                cifrata.append((char) (c + 6));
            } else {
                cifrata.append(c);
            }
        }
        return cifrata.toString();
    }

    public void gioca() throws InterruptedException, IOException {
        long startTime = System.currentTimeMillis();

        // 1. Lettura input da tastiera
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n--- Turno di " + nome + " ---");

        System.out.print(nome + ", inserisci un numero intero: ");
        this.numero = Integer.parseInt(scanner.nextLine());

        System.out.print(nome + ", inserisci una parola: ");
        this.parola = scanner.nextLine();

        // 2. Cifratura della parola (+6 salti)
        String parolaCifrata = cifraParola(this.parola);

        // Calcolo del punteggio
        setPunteggio(this.parola.length() * this.numero);

        // Simulazione del gioco
        for (int i = 0; i < this.numero; i++) {
            System.out.println("Giocatore: " + nome + " | ciclo i: " + i);
            Thread.sleep(500);
        }

        long elapsedTime = System.currentTimeMillis() - startTime;

        // 3. Scrittura su file e output
        scriviSuFileEStampa(parolaCifrata, elapsedTime);
    }

    private void scriviSuFileEStampa(String parolaCifrata, long elapsedTime) throws IOException {
        LocalDate oggi = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMyyyy");
        String dataFormattata = oggi.format(formatter);

        String nomeFile = nome + " - gioco del " + dataFormattata + ".txt";

        FileWriter fileWriter = new FileWriter(nomeFile, true);
        PrintWriter writer = new PrintWriter(fileWriter);

        writer.println("=== Risultati Giocatore ===");
        writer.println("Giocatore: " + nome);
        writer.println("Numero inserito: " + numero);
        writer.println("Punteggio ottenuto: " + punteggio);
        writer.println("Parola cifrata: " + parolaCifrata);
        writer.println("Tempo impiegato: " + elapsedTime + " ms");
        writer.println("---------------------------");
        writer.close();

        System.out.println("\n[FILE SALVATO: " + nomeFile + "]");
        System.out.println("OUTPUT FINALE -> Giocatore: " + nome
                + " | Numero: " + numero
                + " | Parola Cifrata: " + parolaCifrata
                + " | Punteggio: " + punteggio
                + " | Tempo: " + elapsedTime + " ms");
    }

    @Override
    public void run() {
        try {
            gioca();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}