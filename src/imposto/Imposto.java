package imposto;

import model.Item;
import model.Produto;

public interface Imposto {
    double calcular(Item item);
}
