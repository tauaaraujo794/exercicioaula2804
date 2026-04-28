public class App {

    public static int encontrarMaior(int[] array) {
    
        int maiorEncontrado = array[0];
       
        for (int i = 1; i < array.length; i++) {
           
            if (array[i] > maiorEncontrado) {
                
                maiorEncontrado = array[i];
            }
        }

        return maiorEncontrado; // Retorna o maior de todos
    }
    
    public static void main(String[] args) {
       
        int[] numeros1 = { 4, 7, 2, 9, 1 };
        int maior1 = encontrarMaior(numeros1);
        System.out.println("Saída: Maior valor: " + maior1);

        int[] numeros2 = { 100, 50, 75 };
        int maior2 = encontrarMaior(numeros2);
        System.out.println("Saída: Maior valor: " + maior2);
    }
}