package Ex8_3;

public class Rectangle implements Colorable{
    private int width;
    private int length;
    private String color;

    public Rectangle() {
    }

    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }

    public void displayInfo(){
        System.out.println("Chieu dai: "+length);
        System.out.println("Chieu rong: "+width);
        System.out.println("Rectangle color: "+color);
    }
}
