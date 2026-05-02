public class Employee extends Person implements Sclerare{

    private int wager;

    public Employee(String name, String surname, int age, int wager) {
        super(name, surname, age);
        this.wager = wager;
    }

    
    // Getter e setter
    public int getWager() {
        return wager;
    }
    
    public void setWager(int wager) {
        this.wager = wager;
    }
    
    @Override
    public void displayInfo(){
        System.out.printf("Ciao, mi chiamo %s %s, ho %d anni e sono un impiegato\n", name,surname,age);
    }


    @Override
    public void sclerare() {
        System.out.printf("l'impiegato %s %s si arrabbia per il basso stipendo di questo mese\n", name,surname);
    }

    
    
}
