// Josué Luís Pimenta Alecrim
// 1261948087
public class App {

    public static int encontrarMaior(int[] numeros) {
        int maior = numeros[0]; 
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }
        return maior;
    }
    public static void main(String[] args) {

        int[] valores = {15, 42, 8, 97, 23};

        int resultado = encontrarMaior(valores);

        System.out.println("O maior valor é: " + resultado);
    }
}