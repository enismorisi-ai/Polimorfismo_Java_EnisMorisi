public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Esercizio sul polimorfismo numero 1");

        // Employee enis = new Employee("Enis","Morisi", 22, 1200);
        // enis.displayInfo();
        
        // int enisPaga = enis.getWager();
        // System.out.println(enis.getName() +  " " + enis.getSurname() + " percepisce " + enisPaga + " $ di stipendio questo mese");
        // enis.sclerare();

        // enis.setName("Azelio");
        // System.out.println(enis.getName() +  " " + enis.getSurname() + " percepisce " + enisPaga + " $ di stipendio questo mese");

        // Teacher prandi = new Teacher("Angela", "Prandi", 55, 1800, "filosofia");

        // prandi.displayInfo();

        // prandi.setName("Francesca");
        // prandi.setSurname("Piccinini");
        // prandi.displayInfo();
        // prandi.sclerare();

        Student adrian = new Student("Adrian", "Stabile", 25, 9.99);

        adrian.displayInfo();
        adrian.sclerare();

        adrian.setSurname("Ajderi");
        
    }
}
