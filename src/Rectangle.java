public class Rectangle {
    double length;
    double width;

    public Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }
    public double CalculateArea(){
        return length * width;
    }
    public void Display(){
        System.out.println("length: "+length);
        System.out.println("width: "+width);
        System.out.println("Area: "+CalculateArea());
    }
    public static void main(String[]args){
        Rectangle r1 = new Rectangle(10,15);
        r1.Display();
    }
}
