package product;

public class MilkTea implements BobaTea {
    @Override
    public String getName() {
        return "Classic Milk Tea";
    }

    @Override
    public double getPrice() {
        return 4.50;
    }
}
