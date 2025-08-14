package imposto;

import model.Item;
import model.Produto;

public class IPI implements Imposto{
    @Override
    public double calcular(Item item) {
        Produto produto = (Produto) item;
        if (produto.isIndustrial())
            return item.getValor() * 0.12;
        else
            return 0;
    }
}
