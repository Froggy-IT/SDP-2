package abstractfactory;

import product.BobaTea;
import product.MilkTea;
import product.MatchaLatte;

public class WinterMenuFactory implements MenuFactory {
    @Override
    public BobaTea createSignatureDrink() {
        return new MilkTea();
    }

    @Override
    public BobaTea createSpecialDrink() {
        return new MatchaLatte();
    }
}
