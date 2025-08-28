import java.util.ArrayList;

public class Cliente extends Pessoa {
    
    //ATRIBUTO ADICIONAL
    private ArrayList<Venda> historicoCompras;
    
    //CONSTRUTOR
    public Cliente(String nome, String cpf, Endereco endereco){
        super(nome, cpf, endereco);
        this.historicoCompras = new
            ArrayList<Venda>();
    }
    
    //MÉTODO PARA ADICIONAR COMPRAS
    public void adicionarCompra(Venda venda){
        historicoCompras.add(venda);
    }
    
    //MÉTODO PARA LISTAR COMPRAS
    public void listarCompra(){
        System.out.println("Historico de compras de "+getNome()+":");
        if(historicoCompras.isEmpty()){
            System.out.println("Nenhuma compra registrada. ");
        }else{
            for (Venda venda : historicoCompras){
                System.out.println(venda.exibirDetalhes);
            }
        }
    }
    
    //MÉTODO PARA EXIBIR DETALHES
    
    public String exibirDetalhes(){
        return super.exibirDetalhes() + "NumDeCompras: "+historicoCompras.size();
    }
}
