public class Variables {
    public static void main(String[] args) {
        String nome = "Thomas";
        char sexo = 'M';
        int age = 8;
        double dinheiro = 20.67;
        boolean bocozidade = true;

        if (!bocozidade) {
            System.out.println("O usuário se chama " + nome + ", tem " + age + " anos e não é bocó");
        }
        else {
            System.out.println("O usuário se chama " + nome + ", tem " + age + " anos e é bocó");
        }

        System.out.println(nome + " tem " + dinheiro + " reais");
    }
}
