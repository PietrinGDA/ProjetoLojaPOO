public class Calca extends Produto{
    //CONSTRUTOR
    public Calca(String nome, double preco, String tamanho, int quantidadeEstoque) {
        super(nome, preco, tamanho, quantidadeEstoque);
    }
    
    //EXIBIR DETALHES
    public String exibirDetalhes(){
        return "Calca: "+super.exibirDetlhes();
    }

    String getEstoque() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    boolean diminuirEstoque(int quant) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
