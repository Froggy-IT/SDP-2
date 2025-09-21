package client;

import abstractfactory.MenuFactory;
import abstractfactory.SummerMenuFactory;
import abstractfactory.WinterMenuFactory;
import factory.BobaTeaFactory;
import product.BobaTea;
import product.TeaType;

public class Main {
    public static void main(String[] args) {
        BobaTea milkTea = BobaTeaFactory.createTea(TeaType.MILK);
        printOrder("Factory Order", milkTea);

        MenuFactory summerMenu = new SummerMenuFactory();
        MenuFactory winterMenu = new WinterMenuFactory();

        printOrder("Summer Signature", summerMenu.createSignatureDrink());
        printOrder("Summer Special", summerMenu.createSpecialDrink());

        printOrder("Winter Signature", winterMenu.createSignatureDrink());
        printOrder("Winter Special", winterMenu.createSpecialDrink());
    }

    private static void printOrder(String label, BobaTea tea) {
        System.out.printf("%s: %s - $%.2f%n", label, tea.getName(), tea.getPrice());
    }
}
