public class Restaurant {
    // Attributi
    public String name;
    public Dish[] dishes;
    public Drink[] drinks;

    // costruttore
    public Restaurant(String name, Dish[] dishes, Drink[] drinks){
        this.name = name;
        this.dishes = dishes;
        this.drinks = drinks;
    }

    // Metodi
    public void stampamenu(){
        for(Dish dish : dishes){
            System.out.println("Il piatto " + dish.getName() + " costa " + dish.getPrice() + " $");
        }
        for(Drink drink : drinks){
            System.out.println("Il drink " + drink.getName() + " costa " + drink.getPrice() + " $");
        }
    }
}
