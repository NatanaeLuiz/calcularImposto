package model;

public class Servico extends Item{

    @Override
    public void calcularTotal() {
        double total = super.getValor() + super.getImpostoCalculado();
        super.setTotal(total);
    }
}
