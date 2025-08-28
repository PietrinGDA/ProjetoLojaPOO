import java.util.ArrayList;

public class Estoque {
    //ATRIBUTOS
    private ArrayList<Camiseta> estoqueCamisetas;
    private ArrayList<Calca> estoqueCalcas;
    
    //CONSTRUTOR
    public Estoque(){
        this.estoqueCamisetas = new ArrayList<Camiseta>();
        this.estoqueCalcas = new ArrayList<Calca>();
    }
    
    //MÉTODO PARA ADICIONAR CAMISETA
    public void adicionarCamiseta(Camiseta camiseta){
        estoqueCamisetas.add(camiseta);
        System.out.println("Camiseta "+camiseta.getNome()+" adicionada ao estoque.");
    }
    
    //MÉTODO PARA BUSCAR CAMISETA POR NOME
    public Camiseta buscarCamisetaPorNome(String nome){
        for(Camiseta c : estoqueCamisetas){
            if(c.getNome().equalsIgnoreCase(nome)){
                return c:
            }
        }
    }
    
    //MÉTODO PARA CONSULTAR ESTOQUE CAMISETAS
    public void consultarEstoqueCamisetas(){
        System.out.println("------ Estoque de Camisetas ------");
        if(estoqueCamisetas.isEmpty()){
            System.out.println("Nenhuma camiseta em estoque.");
        }else{
            for(Camiseta c : estoqueCamisetas){
                System.out.println(c.exibirDetalhes);
            }
        }
    }
    
    //MÉTODO PARA REPOR ESTOQUE CAMISETA
    public void reporEstoqueCamiseta(String nome, int quantidade){
        Camiseta c = buscarCamisetaPorNome();
        if(c!=null){
            c.reporEstoque(quantidade);
        }else{
            System.out.println("Camiseta nao encontrada no estoque.");
        }
    }
    
    //MÉTODO PARA ADICIONAR CALÇA
    public void adicionarCalca(Calca calca){
        estoqueCalcas.add(calca);
        System.out.println("Calça "+calca.getNome()+" adicionada ao estoque.");
    }
    
    //MÉTODO PARA BUSCAR CALÇA POR NOME
    public Calca buscarCalcaPorNome(String nome){
        for(Calca c : estoqueCalcas){
            if(c.getNome().equalsIgnoreCase(nome)){
                return c:
            }
        }
    }
    
    //MÉTODO PARA CONSULTAR ESTOQUE CALÇAS
    public void consultarEstoqueCalcas(){
        System.out.println("------ Estoque de Calças ------");
        if(estoqueCalcas.isEmpty()){
            System.out.println("Nenhuma calça em estoque.");
        }else{
            for(Calca c : estoqueCalcas){
                System.out.println(c.exibirDetalhes);
            }
        }
    }
    
    //MÉTODO PARA REPOR ESTOQUE CALÇA
    public void reporEstoqueCalca(String nome, int quantidade){
        Calca c = buscarCalçaPorNome();
        if(c!=null){
            c.reporEstoque(quantidade);
        }else{
            System.out.println("Calça nao encontrada no estoque.");
        }
    }
}
