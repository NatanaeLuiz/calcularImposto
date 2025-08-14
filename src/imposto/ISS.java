package imposto;

import model.Item;
import model.Produto;

public class ISS implements Imposto{

    @Override
    public double calcular(Item item) {
        return item.getValor() * 0.22;
    }
}
