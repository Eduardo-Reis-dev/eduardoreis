public class ProdutoNaoPerecivel extends Produto{

    public ProdutoNaoPerecivel(String descricao, double precoCusto, double margemLucro){
        super(descricao, precoCusto, margemLucro);
    }

    public ProdutoNaoPerecivel(String desc, double precoCusto){
        super(desc, precoCusto);
    }

    @Override
    public double valorVenda(){
        return super.valorVenda();
    }
}
