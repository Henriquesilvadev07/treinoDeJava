public class exercicio42 {
    public static boolean ehBissexto(int ano) {
        if (ano <= 0) {
            return false;
        }
            return (ano % 400 == 0) || (ano % 4 == 0 && ano % 100 != 0);
        }

    public static void main(String[] args) {

    }
}
