import java.util.List;

class BurgerMeal{
    //req
    private final String buntype;
    private final String patty;

    //op
    private final String sides;
    private final List<String>toppings;
    private  final boolean hasCheese;

    private BurgerMeal(BurgerBuilder builder){
        this.buntype= builder.buntype;
        this.patty= builder.patty;
        this.sides= builder.sides;
        this.toppings= builder.toppings;
        this.hasCheese= builder.hasCheese;
    }

    @Override
    public String toString() {
       return "BurgerMean ==" + buntype + "  " + patty +"   " + sides +"  " + toppings +"  " + hasCheese;
    }

    public static class BurgerBuilder{
        // req
        private final String buntype;
        private final String patty;

        //op
        private  String sides;
        private  List<String> toppings;
        private  boolean hasCheese;

        public BurgerBuilder(String buntype,String patty){
            this.buntype= buntype;
            this.patty= patty;
        }

        public BurgerBuilder addchesse(boolean hasCheese){
              this.hasCheese= hasCheese;
              return this;

        }
        public BurgerBuilder addtoppings(List<String>toppings){
            this.toppings= toppings;
            return this;
        }
        public BurgerBuilder addisides(String sides){
            this.sides= sides;
            return this;
        }

        public BurgerMeal build(){
            return new BurgerMeal(this);
        }


        }

}
public class Builder {
    public static void main(String[] args ){
          BurgerMeal m1= new BurgerMeal.BurgerBuilder("italic","veg").addisides("fries").addchesse(true).build();
          System.out.println(m1.toString());
    }
}

