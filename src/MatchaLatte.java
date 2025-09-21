package product;

public class MatchaLatte implements BobaTea {
    @Override
    public String getName() {
        return "Matcha Latte";
    }

    @Override
    public double getPrice() {
        return 5.50;
    }
}
