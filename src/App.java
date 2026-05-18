//Miguel José
// 1261944632

public class App {
    public static void main(String[] args) throws Exception {
        Produto produto = new Produto();

        produto.nome = "Controle" ; 
        produto.preco = 249.99;
        produto.quantidadeEstoque = 100 ; 

        produto.vender(100);
        produto.vender(50);
        produto.repor(100);

        produto.exibirInformacoes();
        
    }
}
