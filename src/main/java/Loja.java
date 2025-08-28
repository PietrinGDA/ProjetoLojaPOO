public class Loja implements ICadastro {
    //ATRIBUTOS
    private ArrayList<Cliente> clientes;
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Venda> vendas;
    private Estoque estoque;
    
    //CONSTRUTOR
    public Loja(){
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.vendas = new ArrayList<>();
    }

    @Override
    public void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep) {
        
    }

    @Override
    public void cadastrarFuncionario(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep, String cargo, double salario) {
        
    }

    @Override
    public void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadedeEstoque) {
        
    }

    @Override
    public void cadastrarCalca(String nome, double preco, String tamanho, int quantidadedeEstoque) {
        //INSTANCIAR CALCA
        Calca calca = new Calca(nome, preco, tamanho, quantidadedeEstoque);
        //ADICIONAR A CALCA NO ESTOQUE USANDO O METODO ADICIONARCALCA
        estoque.adicionarCalca(calca);
    }
    
    //METODO REALIZAR VENDA
    public void realizarVenda(Venda v){
        v.finalizarVenda(); //primeiro finalizamos a venda
        
        //VERIFICAR SE A VENDA É VALIDA
        if(v.getTotal()>0){
            //Adicionar a venda ao hitorico geral da loja
            
            this.vendas.add(v);
            //Conectamos a venda ao cliente
            Cliente clienteDaVenda = v.getCliente();
            //Obtem o cliente de venda/compra
            if(clienteDaVenda!=null){
                clienteDaVenda.adicionarCompra(v);
                //Adicionando a venda ao historico do cliente
            }
            System.out.println("Venda registrada com sucesso no historico da loja e do cliente.");
            System.out.println(v.exibirDetalhes());
        }
    }
            //METODO PARA LISTAR CLIENTES
        public void listarClientes(){
            System.out.println("----Lista de Clientes----");
            if(clientes.isEmpty()){
                System.out.println("Nenhum cliente cadastrado.");
            }else{
                for(Cliente c : clientes){
                    System.out.println(c.exibirDetalhes());
                }
            }
    }
        
        //METODO PARA LISTAR FUNCIONARIOS
        public void listarFuncionarios(){
            System.out.println("----Lista de Funcionarios----");
            if(funcionarios.isEmpty()){
                System.out.println("Nenhum funcionario cadastrado.");
            }else{
                for(Funcionario f : funcionarios){
                    System.out.println(f.exibirDetalhes());
                }
            }
    }
        
        //METODO PARA LISTAR VENDAS
        public void listarVendas(){
            System.out.println("----Historico de Vendas da Loja----");
            if(vendas.isEmpty()){
                System.out.println("Nenhuma venda registrada.");
            }else{
                for(Venda v : vendas){
                    System.out.println(v.exibirDetalhes());
                }
            }
        }
}
