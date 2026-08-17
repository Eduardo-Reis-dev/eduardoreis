public class Produto {
    
    private static final double MARGEM_PADRAO = 0.2; 

    private String descricao; 
    protected double precoCusto;
    protected double margemLucro; 

    private void init(String desc, double precoCusto, double margemLucro){
        this.descricao = descricao; 
        this.precoCusto = precoCusto;
        this.margemLucro = margemLucro;
    }

    protected Produto(String descricao, double precoCusto, double margemLucro){
        init(descricao, precoCusto, margemLucro);
    }   

    protected Produto(String desc, double precoCusto){
        inti(desc, MARGEM_PADRAO);
    }

    public double valorVenda(){
        return this.precoCusto * (1 + this.margemLucro);
    }

    @Override
    public String toString() {
        return String.format("Produto: %s | Custo: R$%.2f | Margem: %.2f%% | Venda: R$%.2f", 
            descricao, precoCusto, (margemLucro * 100), valorVenda());
    }
}
