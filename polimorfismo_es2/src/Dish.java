public class Dish {
    // Attributi
    private String name;
    private double price;
    private String[] ingredients;
    
    // Costruttore
    public Dish(String name, double price, String[] ingredients){
        this.name = name;
        this.price = price;
        this.ingredients = ingredients;
    }

    // Getter e setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String[] getIngredients() {
        return ingredients;
    }

    public void setIngredients(String[] ingredients) {
        this.ingredients = ingredients;
    }

    // Metodi
    public void stampaIngredienti(){
        System.out.println("Gli ingredienti del piatto '" + this.name + "' sono: " );
        // for(String ingredient : ingredients){
        //     System.out.println(ingredient + ", ");
        // }

        for(int i=0; i<ingredients.length; i++){
            if(i != ingredients.length-1){
                System.out.print(ingredients[i] + ", ");
            } else{
                System.out.println(ingredients[i]);
            }
        }
    } 
}
