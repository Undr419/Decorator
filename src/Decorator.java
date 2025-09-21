interface Coffee {
    String getDescription();
    double getCost();
}

class Espresso implements Coffee {
    @Override
    public String getDescription() {
        return "Espresso";
    }

    @Override
    public double getCost() {
        return 2.0;
    }
}

abstract class CoffeeDecorator implements Coffee {
    protected final Coffee wrappee;
    public CoffeeDecorator(Coffee wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public String getDescription() {
        return wrappee.getDescription();
    }

    @Override
    public double getCost() {
        return wrappee.getCost();
    }
}

class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee wrappee) {
        super(wrappee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Milk";
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.5;
    }
}

class ChocolateDecorator extends CoffeeDecorator{
    public ChocolateDecorator(Coffee wrappee) {
        super(wrappee);
    }
    @Override
    public String getDescription() {
        return super.getDescription() + " + Chocolate";
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.7;
    }
}

public class Decorator {
    public static void main(String[] args) {
        Coffee espresso = new Espresso();
        System.out.println(espresso.getDescription() + ":" + espresso.getCost());

        Coffee espressoMilk = new MilkDecorator(new Espresso());
        System.out.println(espressoMilk.getDescription() + ":" + espressoMilk.getCost());

        Coffee espressoMilkChocolate = new ChocolateDecorator(
                new MilkDecorator(
                        new Espresso()));
        System.out.println(espressoMilkChocolate.getDescription() + ":" + espressoMilkChocolate.getCost());
    }
}
