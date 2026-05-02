public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Esercizio del Ristorante");

        // Creo 2 piatti
        // Forse mi conviene creare anche una classe per gli ingredienti 
        String[] ing_piatto1 = {"pasta all'uovo", "brodo di carne", "Parmigiano Reggiano", "noce moscata"};
        Dish piatto1 = new Dish("Tortellini in brodo", 13, ing_piatto1);

        String[] ing_piatto2 = {"sfoglia", "ragu'", "besciamella"};
        Dish piatto2 = new Dish("Lasagne", 15.45, ing_piatto2);

        Dish[] piatti = {piatto1,piatto2};

        // Creo dei drink
        Drink cocacola = new Drink("coca-cola", 5);
        Drink acqua = new Drink("acqua", 3.50);
        Drink vino = new Drink("vino", 8.99);
        Drink[] bibite = {acqua, cocacola, vino};

        // Creo il ristorante 
        Restaurant osteria_pozzo = new Restaurant("Osteria del Pozzo", piatti, bibite);

        osteria_pozzo.stampamenu();
        piatto1.stampaIngredienti();
    }
}
