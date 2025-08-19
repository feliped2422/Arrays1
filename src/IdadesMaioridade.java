//Atividade 01
public class IdadesMaioridade {
    public static void main(String[] args) {
        // Criando o vetor com 10 idades
        int[] idades = {12, 25, 17, 30, 19, 15, 40, 22, 18, 21};

        System.out.println("Idades maiores que 18:");

        // Percorrendo o vetor e exibindo idades maiores que 18
        for (int idade : idades) {
            if (idade > 18) {
                System.out.println(idade);
            }
        }
    }
}
