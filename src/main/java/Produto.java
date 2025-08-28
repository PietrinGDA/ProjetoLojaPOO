public class Produto {
    
    //ATRIBUTOS - NOME, PRECO, TAMANHO E QUANTIDADE DE ESTOQUE
    protected String nome;
    protected double preco;
    protected String tamanho;
    protected int quantDeEstoque;
    
    //CONSTRUTOR
    public Produto(String nome, double preco, String tamanho, int quantDeEstoque){
        this.nome = nome;
        this.preco = preco;
        this.tamanho = tamanho;
        this.quantDeEstoque = quantDeEstoque;
    }
    
    //METODO PARA DIMINUIR ESTOQUE
    public boolean diminuirEstoque(int quantidade){
        if(quantidade>0 && quantidade <=this.getQuantDeEstoque()){
            int novoEstoque = this.getQuantDeEstoque() - quantidade;
            this.setQuantDeEstoque(novoEstoque);
        }else{
            System.out.println("Erro: Quantidade deve ser maior que zero. ");
            return false;
        }
        return false;
    }
    
    //METODO PARA REPOR ESTOQUE
    public void reporEstoque(int quantidade){
        if(quantidade>0){
            int novoEstoque = this.getQuantDeEstoque() + quantidade;
            this.setQuantDeEstoque(novoEstoque);
        }else{
            System.out.println("Erro: a quantidade deve ser maior do que zero. ");
        }
    }
    
    //METODO PARA EXIBIR DETALHES
    public String exibirDetalhes(){
        return "produtos: "+getNome()+", Preco: R$"+String.format("%.2f", getPreco())+", Tamanho: "+getTamanho()+", Estoque: "+getQuantDeEstoque();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public int getQuantDeEstoque() {
        return quantDeEstoque;
    }

    public void setQuantDeEstoque(int quantDeEstoque) {
        this.quantDeEstoque = quantDeEstoque;
    }
}
