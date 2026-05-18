public class Produto{
    public String nome;
    public int quantidadeEstoque;
    public Double preco;

    public void vender(int quantidade){
        if (quantidadeEstoque >= quantidade) {

            quantidadeEstoque -= quantidade;
            System.out.println("Venda recusada excedeu o estoque");
        }
        else{

            System.out.println("Venda foi efetuada");
        }
    }

    public void repor(int quantidade){

        quantidadeEstoque += quantidade;
        System.out.println("Reposição efetuada com sucesso Quantidade atual: " + quantidadeEstoque);
    }

    public Double calcularValorTotal(int quantidadeEstoque , double preco){

        return preco * quantidadeEstoque ; 
    }

    public void exibirInformacoes(){

        System.out.println("Produto: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("Estoque: " + quantidadeEstoque);
        System.out.println("Valor Total no Estoque: " + calcularValorTotal(quantidadeEstoque , preco) );
    }


}