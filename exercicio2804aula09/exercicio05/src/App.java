public class App {

    public static double calcularMedia(int[] numeros) {
        double soma = 0;

        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }
        
        return soma / numeros.length;
    }
    public static void main(String[] args) {
       
        int[] valores = { 10, 7, 3 };

        double media = calcularMedia(valores);

        System.out.printf("Saída: Média: %.2f\n", media);
    }
}