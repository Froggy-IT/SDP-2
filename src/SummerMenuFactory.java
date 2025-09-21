package abstractfactory;

import product.BobaTea;
import product.FruitTea;
import product.MatchaLatte;

public class SummerMenuFactory implements MenuFactory {
    @Override
    public BobaTea createSignatureDrink() {
        return new FruitTea(); // refreshing summer drink
    }

    @Override
    public BobaTea createSpecialDrink() {
        return new MatchaLatte();
    }
}
