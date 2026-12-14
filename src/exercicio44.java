public class exercicio44 {
    public static double calcular(double pesoKg, double alturaMetros) {
        if (pesoKg <= 0 || alturaMetros <= 0) {
            throw new IllegalArgumentException("Peso e altura devem ser maiores que zero.");
        }
        return pesoKg / (alturaMetros * alturaMetros);
    }
}
