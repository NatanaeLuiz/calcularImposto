package imposto;

import model.Item;
import model.Produto;

public class ICMS implements Imposto{

    @Override
    public double calcular(Item item) {
        return item.getValor() * 0.18;
    }
}
