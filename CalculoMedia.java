public class CalculoMedia {
    public static void main(String[] args) {
        Double n1 = 8.0, n2 = 9.0, n3 = 10.0, media=(n1 + n2 + n3) / 3;

        System.out.println("A média é de: " + media);

        if (media >= 7) {
            System.out.println("Aprovado");
        }
        else {
            System.out.println("Reprovado");
        }
    }
    
}
