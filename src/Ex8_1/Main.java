package Ex8_1;

public class Main {
    static void main(String[] args) {
        Animals[] animals = {
                new Dog("Buddy",3,"Golden Retriever"),
                new Cat("Whiskers",2,"Ghi")
        };
        for (Animals animal :animals){
            animal.displayInfo();
            System.out.print("Am thanh: ");
            animal.makeSound();
            System.out.println("--------------");
        }
    }
}
