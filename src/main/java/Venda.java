
import java.time.LocalDateTime;

public class Venda {
    
    //ATRIBUTOS
    private Cliente cliente;
    private Funcionario funcionario;
    private LocalDateTime data;
    private double total;
    boolean exibirDetalhes;
    
    //CONSTRUTOR
    public Venda(Cliente cliente, Funcionario funcionario){
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.data = LocalDateTime.now();
        this.total = 0.0;
    }
    
    //MÉTODOS GETTER PARA TOTAL CLIENTE E FUNCIONARIO
    public double getTotal(){
        return this.total;
    }
    public Cliente getCliente(){
        return this.cliente;
    }
    public Funcionario getFuncionario(){
        return this.funcionario;
    }
    
    //CRIAR DEPOIS METODOS PARA ADICIONAR PRODUTOS
    
    //METODO PARA FINALIZAR A VENDA
    
    //METODO EXIBIR DETALHES
    
    
}
