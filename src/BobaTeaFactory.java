package factory;

import product.*;

public class BobaTeaFactory {
    public static BobaTea createTea(TeaType type) {
        switch (type) {
            case MILK:
                return new MilkTea();
            case FRUIT:
                return new FruitTea();
            case MATCHA:
                return new MatchaLatte();
            default:
                throw new IllegalArgumentException("Unknown tea type: " + type);
        }
    }
}
