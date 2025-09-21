package abstractfactory;

import product.BobaTea;

public interface MenuFactory {
    BobaTea createSignatureDrink();
    BobaTea createSpecialDrink();
}
