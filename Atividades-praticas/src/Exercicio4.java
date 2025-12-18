public class Exercicio4 {
    public static void main(String[] args) {
        int idade = 25;
        boolean temCarteira = true;
        boolean temCarro = true;

        if (idade >= 18 && temCarteira) {
            System.out.println("Pode dirigir");
        } else {
            System.out.println("Não pode dirigir");
        }

        boolean temAutorizacao = false;
        if (idade >= 18 || temAutorizacao) {
            System.out.println("Pode sair");
        }

        if (!(idade < 18)) {
            System.out.println("Não é menor de idade");
        }
    }
}
