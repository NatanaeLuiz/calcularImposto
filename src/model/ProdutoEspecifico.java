package model;

public class ProdutoEspecifico extends Item{

    private int desconto;

    public int getDesconto() {
        return desconto;
    }

    public void setDesconto(int desconto) {
        this.desconto = desconto;
    }

    @Override
    public void calcularTotal() {
        double total = ( super.getValor() + super.getImpostoCalculado() ) - getDesconto();
        super.setTotal(total);
    }

}
