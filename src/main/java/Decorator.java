
interface Pizza{
    String getDescription();
    double getCost();
}

//concrete class
class Margherita implements Pizza {
    @Override
    public String getDescription(){
        return " Margherita ";
    }
    @Override
    public double getCost(){
        return 100.0;
    }

}

abstract class PizzaDecorator implements Pizza {
    protected Pizza pizza;
    public PizzaDecorator(Pizza pizza){
        this.pizza= pizza;
    }
}


class ExtraCheese extends PizzaDecorator{
    public ExtraCheese(Pizza pizza){
        super(pizza);
    }
    @Override
    public  String getDescription(){
        return pizza.getDescription() + "    extrachees  ";
    }

    public  double getCost(){
        return pizza.getCost() + 40.0;
    }

}

class ExtraOlive extends PizzaDecorator{
    public ExtraOlive (Pizza pizza){
        super(pizza);
    }
    @Override
    public  String getDescription(){
        return pizza.getDescription() + "    ExtraOlive   ";
    }

    public  double getCost(){
        return pizza.getCost() + 30.0;
    }

}


public class Decorator {
    public static void main(String[] args){
        Pizza p1= new ExtraOlive(new ExtraCheese(new Margherita()));

        System.out.println(p1.getCost());
        System.out.println(p1.getDescription());
    }

}
