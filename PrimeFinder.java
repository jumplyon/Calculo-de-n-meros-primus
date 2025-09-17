public class PrimeFinder {

    /**
     * Verifica se um número é primo.
     * @param number O número a ser verificado.
     * @return true se o número for primo, false caso contrário.
     */
    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        // Otimização: só precisamos verificar divisores até a raiz quadrada do número.
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}