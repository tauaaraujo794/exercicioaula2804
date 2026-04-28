public class App {

    public static int somarArray(int[] array) {
        int somaTotal = 0; 

        for (int i = 0; i < array.length; i++) {
            somaTotal += array[i];
        }

        return somaTotal; 
    }

    public static void main(String[] args) {

        int[] numeros1 = { 1, 2, 3, 4, 5 };
        int resultado1 = somarArray(numeros1);
        System.out.println("Saída: Soma: " + resultado1);

        int[] numeros2 = { 10, 20, 30 };
        int resultado2 = somarArray(numeros2);
        System.out.println("Saída: Soma: " + resultado2);
    }
}