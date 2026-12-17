public class exercicio45 {
    public static void exibirExtremos(int[] numeros) {
        if (numeros == null || numeros.length == 0) {
            System.out.println("Array vazio ou nulo.");
            return;
        }
        int menor = numeros[0];
        int maior = numeros[0];

        for (int numero : numeros) {
            if (numero < menor) {
                menor = numero;
            }
            if (numero > maior) {
                maior = numero;
            }
        }
        System.out.println("Menor número: " + menor);
        System.out.println("Maior número: " + maior);
    }

    public static void main(String[] args) {
        int[] valores = {14, -3, 42, 8, 27, 0, 19};
        exibirExtremos(valores);
    }
}
