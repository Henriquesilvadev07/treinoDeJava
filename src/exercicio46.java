public class exercicio46 {
    public static int contar(String texto) {
        if (texto == null || texto.isEmpty()) {
            return 0;
        }
        int total = 0;
        String minusculo = texto.toLowerCase();

        for (int i = 0; i < minusculo.length(); i++) {
            char c = minusculo.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                total++;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        String frase = "Java todo dia";
        System.out.println("Total de vogais em \"" + frase + "\": " + contar(frase));
    }
}
