public class Funcionario extends Pessoa {
    //ATRIBUTOS
    private double salario;
    private String cargo;
    
    //CONSTRUTOR
    public Funcionario(double salario, String cargo,String nome, String cpf, Endereco endereco){
        super(nome,cpf,endereco);
        this.cargo = cargo;
        this.salario = salario;
    }
    
    //GETTERS E SETTERS
    public double getSalario(){return salario;}
    public void setSalario(double salario){this.salario = salario;}
    public String getCargo(){return cargo;}
    public void setCargo(String cargo){this.cargo = cargo;}
    
    //EXIBIR DETALHES
    public String exibirDetalhes(){
        return super.exibirDetalhes()+ "Cargo :"+cargo+"Salario :"+salario;
    }
}
