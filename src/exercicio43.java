public class exercicio43 {
    public static String formatarSegundos(int totalSegundos) {
        if (totalSegundos < 0) {
            throw new IllegalArgumentException("O tempo não pode ser negativo.");
        }
        int horas = totalSegundos / 3600;
        int minutos = (totalSegundos % 3600) / 60;
        int segundos = totalSegundos % 60;

        return String.format("%02d:%02d:%02d", horas, minutos, segundos);
    }

    public static void main(String[] args) {
        int segundos = 3725;
        System.out.println(segundos + " segundos equivalem a: " + formatarSegundos(segundos));
    }
}
