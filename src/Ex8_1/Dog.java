package Ex8_1;

public class Dog extends Animals {
    private String breed;

    public Dog(String name,int age,String breed){
        super(name, age);
        this.breed = breed;
    }

    @Override
    public void makeSound() {
        System.out.println("Gau Gau");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Giong cho: " + breed);
    }

}
