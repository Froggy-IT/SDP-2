package product;

public class FruitTea implements BobaTea {
    @Override
    public String getName() {
        return "Fresh Fruit Tea";
    }

    @Override
    public double getPrice() {
        return 5.00;
    }
}
