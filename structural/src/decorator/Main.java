package decorator;

public class Main {
    public static void main(String[] args) {

        Coffee coffee = new SimpleCoffee();
        System.out.println("Cost: " + coffee.getCost() + "; Ingredients: " + coffee.getIngredients());

        coffee = new MilkDecorator(coffee);
        System.out.println("Cost: " + coffee.getCost() + "; Ingredients: " + coffee.getIngredients());


        coffee = new SugarDecorator(coffee);
        System.out.println("Cost: " + coffee.getCost() + "; Ingredients: " + coffee.getIngredients());
    }
}
