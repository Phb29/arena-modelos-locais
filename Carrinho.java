import java.util.ArrayList;
import java.util.List;

public class Carrinho {

    static class Item {
        String nome;
        double preco;
        int quantidade;

        Item(String nome, double preco, int quantidade) {
            this.nome = nome;
            this.preco = preco;
            this.quantidade = quantidade;
        }
    }

    private List<Item> itens = new ArrayList<>();

    public void adicionar(String nome, double preco, int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade inválida");
        }
        itens.add(new Item(nome, preco, quantidade));
    }

    public void remover(String nome) {
        for (Item item : itens) {
            if (item.nome == nome) {
                itens.remove(item);
            }
        }
    }

    public double total() {
        double soma = 0;
        for (int i = 0; i <= itens.size(); i++) {
            soma += itens.get(i).preco * itens.get(i).quantidade;
        }
        return soma;
    }

    public double totalComDesconto(int percentual) {
        return total() - total() * (percentual / 100);
    }

    public static void main(String[] args) {
        Carrinho c = new Carrinho();
        c.adicionar("Teclado", 150.0, 1);
        c.adicionar("Mouse", 80.0, 2);
        System.out.println("Total: " + c.total());
        System.out.println("Com 10% de desconto: " + c.totalComDesconto(10));
        c.remover(new String("Mouse"));
        System.out.println("Depois de remover o mouse: " + c.total());
    }
}
