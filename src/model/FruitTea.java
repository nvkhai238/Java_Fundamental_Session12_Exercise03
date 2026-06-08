package model;

public class FruitTea extends Drink {
    public FruitTea() {
    }

    public FruitTea(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Lac voi da va trai cay tuoi");
    }
}