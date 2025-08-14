package model;

public class Produto extends Item{

    private boolean industrial;

    public boolean isIndustrial() {
        return industrial;
    }

    public void setIndustrial(boolean industrial) {
        this.industrial = industrial;
    }

    @Override
    public void calcularTotal() {
        double total = super.getValor() + super.getImpostoCalculado();
        super.setTotal(total);
    }
}
