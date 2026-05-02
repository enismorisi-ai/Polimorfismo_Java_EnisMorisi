public class Student extends Person implements Sclerare{
    
    private double average;
    
    public Student(String name, String surname, int age, double average) {
        super(name, surname, age);
        this.average = average;
    }
    
    public double getAverage(){
        return this.average;
    }
    
    public void setAverage(double average){
        this.average = average;
    }

    @Override
    public void displayInfo(){
        System.out.printf("Sono lo studente %s %s, ho %d anni e la mia media scolastica e' del %.2f\n", name,surname,age,average);
    }

    @Override
    public void sclerare() {
        System.out.printf("Lo studente %s %s si arrabbia per il voto della verifica\n", name,surname);
    }

    
    
}
