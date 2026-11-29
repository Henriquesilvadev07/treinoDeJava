public class exercicio41 {
    public static void contar(int[] numeros) {
        if (numeros == null || numeros.length == 0) {
            System.out.println("Array vazio ou nulo.");
            return;
        }
        int pares = 0;
        int impares = 0;

        for (int numero : numeros) {
            if (numero % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }
        System.out.println("Pares: " + pares);
        System.out.println("Ímpares: " + impares);
    }

    public static void main(String[] args) {
        int[] valores = {3, 8, 12, 5, 19, 24, 7, 10};
        contar(valores);
    }
}
