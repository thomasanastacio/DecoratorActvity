public class Main {
    public static void main(String[] args) {

        Bebida cafeComLeite = new LeiteExtraDecorator(new Cafe());
        System.out.println("Bebida: " + cafeComLeite.getDescricao());
        System.out.println("Preço: R$ " + cafeComLeite.getPreco());
        System.out.println();

        Bebida capuccinoCompleto = new CanelaDecorator(new ChantillyDecorator(new Capuccino()));
        System.out.println("Bebida: " + capuccinoCompleto.getDescricao());
        System.out.println("Preço: R$ " + capuccinoCompleto.getPreco());
        System.out.println();

        Bebida chocolateCompleto = new CaldaChocolateDecorator(
                new ChantillyDecorator(
                        new LeiteExtraDecorator(
                                new ChocolateQuente())));
        System.out.println("Bebida: " + chocolateCompleto.getDescricao());
        System.out.println("Preço: R$ " + chocolateCompleto.getPreco());
    }
}