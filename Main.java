import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número de início do intervalo: ");
        int start = scanner.nextInt();
        System.out.print("Digite o número de fim do intervalo: ");
        int end = scanner.nextInt();

        System.out.println("--- Executando a Versão 1 (Sem Threads) ---");
        long startTimeV1 = System.currentTimeMillis();
        version1(start, end);
        long endTimeV1 = System.currentTimeMillis();
        System.out.println("Tempo de execução (V1): " + (endTimeV1 - startTimeV1) + "ms");

        System.out.println("\n--- Executando a Versão 2 (Uma Thread) ---");
        long startTimeV2 = System.currentTimeMillis();
        version2(start, end);
        long endTimeV2 = System.currentTimeMillis();
        System.out.println("Tempo de execução (V2): " + (endTimeV2 - startTimeV2) + "ms");

        System.out.println("\n--- Executando a Versão 3 (Duas Threads) ---");
        long startTimeV3 = System.currentTimeMillis();
        version3(start, end);
        long endTimeV3 = System.currentTimeMillis();
        System.out.println("Tempo de execução (V3): " + (endTimeV3 - startTimeV3) + "ms");

        System.out.println("\n--- Executando a Versão 4 (Múltiplas Threads) ---");
        long startTimeV4 = System.currentTimeMillis();
        version4(start, end, 4); // Exemplo com 4 threads
        long endTimeV4 = System.currentTimeMillis();
        System.out.println("Tempo de execução (V4): " + (endTimeV4 - startTimeV4) + "ms");

        System.out.println("\n--- Executando a Versão 5 (Múltiplas Threads com Lista Compartilhada) ---");
        long startTimeV5 = System.currentTimeMillis();
        version5(start, end, 4); // Exemplo com 4 threads
        long endTimeV5 = System.currentTimeMillis();
        System.out.println("Tempo de execução (V5): " + (endTimeV5 - startTimeV5) + "ms");

        scanner.close();
    }

    // Versão 1: Sem Threads
    public static void version1(int start, int end) {
        for (int i = start; i <= end; i++) {
            if (PrimeFinder.isPrime(i)) {
                System.out.println(i);
            }
        }
    }

    // Versão 2: Uma Thread
    public static void version2(int start, int end) throws InterruptedException {
        Thread thread = new Thread(new PrimeTask(start, end, null), "Thread-V2");
        thread.start();
        thread.join(); // Espera a thread terminar a execução
    }

    // Versão 3: Duas Threads
    public static void version3(int start, int end) throws InterruptedException {
        int mid = start + (end - start) / 2;
        Thread thread1 = new Thread(new PrimeTask(start, mid, null), "Thread-V3-1");
        Thread thread2 = new Thread(new PrimeTask(mid + 1, end, null), "Thread-V3-2");
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
    }

    // Versão 4: Múltiplas Threads
    public static void version4(int start, int end, int numThreads) throws InterruptedException {
        int range = (end - start + 1);
        int chunkSize = range / numThreads;
        int currentStart = start;
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < numThreads; i++) {
            int currentEnd = currentStart + chunkSize - 1;
            if (i == numThreads - 1) { // Última thread lida com o resto do intervalo
                currentEnd = end;
            }
            Thread thread = new Thread(new PrimeTask(currentStart, currentEnd, null), "Thread-V4-" + (i + 1));
            threads.add(thread);
            thread.start();
            currentStart = currentEnd + 1;
        }

        for (Thread thread : threads) {
            thread.join(); // Espera todas as threads finalizarem
        }
    }

    // Versão 5: Múltiplas Threads com Lista Compartilhada
    public static void version5(int start, int end, int numThreads) throws InterruptedException {
        List<Integer> primes = new ArrayList<>();
        int range = (end - start + 1);
        int chunkSize = range / numThreads;
        int currentStart = start;
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < numThreads; i++) {
            int currentEnd = currentStart + chunkSize - 1;
            if (i == numThreads - 1) {
                currentEnd = end;
            }
            Thread thread = new Thread(new PrimeTask(currentStart, currentEnd, primes), "Thread-V5-" + (i + 1));
            threads.add(thread);
            thread.start();
            currentStart = currentEnd + 1;
        }

        for (Thread thread : threads) {
            thread.join();
        }

        // Ordena os primos encontrados
        Collections.sort(primes);
        
        System.out.println("Primos encontrados, ordenados e indexados:");
        for (int i = 0; i < primes.size(); i++) {
            System.out.println((i + 1) + ". " + primes.get(i));
        }
    }
}