public class Camiseta extends Produto {
    //CONSTRUTOR

    public Camiseta(String nome, double preco, String tamanho, int quantidadeEstoque) {
        super(nome, preco, tamanho, quantidadeEstoque);
    }
    //EXIBIR DETALHES
    public String exibirDetalhes(){
        return "Camiseta: "+super.exibirDetalhes();
    } 

    boolean diminuirEstoque(int quant) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String getEstoque() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}