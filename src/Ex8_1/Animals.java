package Ex8_1;

public class Animals {
    private String name;
    private int age;

    public Animals() {
    }

    public Animals(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null) {
            this.name = "Unknown";
        }else {
            this.name = name;
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            this.age = 0;
        }else {
            this.age = age;
        }
    }
    public void displayInfo(){
        System.out.println("Ten: "+name+", Tuoi: "+age);
    }
    public void makeSound(){
        System.out.println("Some generic sound");
    }
}

