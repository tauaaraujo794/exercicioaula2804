public class App {

    public static double calcularMedia(int[] array) {
        double soma = 0;

        for (int i = 0; i < array.length; i++) {
            soma += array[i];
        }
      
        return soma / array.length;
    }
    public static void main(String[] args) {
       
        int[] numeros = { 10, 20, 30, 40, 50 };
        
        double media = calcularMedia(numeros);
        
        System.out.println("Saída: Média dos elementos: " + media);
    }
}