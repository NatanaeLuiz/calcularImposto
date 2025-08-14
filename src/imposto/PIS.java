package imposto;

import model.Item;

public class PIS implements Imposto{
    @Override
    public double calcular(Item item) {
        return item.getValor() * 0.65;
    }
}
