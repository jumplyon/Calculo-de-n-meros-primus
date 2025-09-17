import java.util.ArrayList;
import java.util.List;

public class PrimeTask implements Runnable {
    private final int start;
    private final int end;
    private final List<Integer> primesFound;

    /**
     * Construtor para a tarefa de busca de primos.
     * @param start O início do intervalo.
     * @param end O fim do intervalo.
     * @param primesFound A lista compartilhada para armazenar os primos (pode ser nula).
     */
    public PrimeTask(int start, int end, List<Integer> primesFound) {
        this.start = start;
        this.end = end;
        this.primesFound = primesFound;
    }

    @Override
    public void run() {
        // Itera sobre o intervalo e encontra os primos.
        for (int i = start; i <= end; i++) {
            if (PrimeFinder.isPrime(i)) {
                // Se a lista for compartilhada, adiciona o primo.
                if (primesFound != null) {
                    // Sincroniza o acesso à lista para evitar problemas de concorrência.
                    synchronized (primesFound) {
                        primesFound.add(i);
                    }
                } else {
                    // Caso contrário, apenas imprime o número.
                    System.out.println(Thread.currentThread().getName() + " encontrou: " + i);
                }
            }
        }
    }
}