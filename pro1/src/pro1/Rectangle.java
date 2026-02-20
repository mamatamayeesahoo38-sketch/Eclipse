package pro1;

public class Rectangle {

    
    private int length, breadth;

    public Rectangle() {
        super();
    }

  
    void show() {
        System.out.println("Length = " + length);
        System.out.println("Breadth = " + breadth);
    }

   
    void update(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    // Getter and Setter
    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getBreadth() {
        return breadth;
    }

    public void setBreadth(int breadth) {
        this.breadth = breadth;
    }

    // Area method
    void area() {
        System.out.println("Area of Rectangle = " + (length * breadth));
    }

    
    int perimeter() {
        return 2 * (length + breadth);
    }

  
    public static void main(String[] args) {

        Rectangle r = new Rectangle();

        r.setLength(10);
        r.setBreadth(5);

        r.show();
        r.area();

        System.out.println("Perimeter = " + r.perimeter());
    }
}
