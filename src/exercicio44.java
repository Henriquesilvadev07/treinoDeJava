public class exercicio44 {
    public static double calcular(double pesoKg, double alturaMetros) {
        if (pesoKg <= 0 || alturaMetros <= 0) {
            throw new IllegalArgumentException("Peso e altura devem ser maiores que zero.");
        }
        return pesoKg / (alturaMetros * alturaMetros);
    }
    public static String classificar(double imc) {
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 25.0) {
            return "Peso normal";
        } else if (imc < 30.0) {
            return "Sobrepeso";
        }
        return "Obesidade";
    }

    public static void main(String[] args) {
        double imc = calcular(75.0, 1.78);
        System.out.printf("IMC: %.2f - Classificação: %s%n", imc, classificar(imc));
    }
}
