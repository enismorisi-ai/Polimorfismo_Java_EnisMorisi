public class Teacher extends Employee{
    
    private String subject;
    
    //costruttore
    public Teacher(String name, String surname, int age, int wager, String subject) {
        super(name, surname, age, wager);
        this.subject = subject;
    }

    public String getSubject(){
        return this.subject;
    }
    public void setSubject(String subject){
        this.subject = subject;
    }
    
    @Override
    public void displayInfo(){
        System.out.printf("Ciao, mi chiamo %s %s, ho %d anni e sono un insegnante di %s\n", name,surname,age,subject);
    }
    
    @Override
    public void sclerare(){
        System.out.printf("Il prof %s si arrabbia con gli studenti\n",surname);
    }
}
