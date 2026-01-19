public class OperadoresAritmeticos {
    public static void main(String[] args) {
        double pao = 10.50;
        double queijo = 7.00;
        double acucar = 1.50;

        double desconto = 5.00;

        double valorTotal = pao + queijo + acucar;
        double valorDesconto = valorTotal - desconto;

        System.out.println("Valor Total = R$ " + valorTotal);
        System.out.println("Valor Total = R$ " + valorDesconto);
    }
}
