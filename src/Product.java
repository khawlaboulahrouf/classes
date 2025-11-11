public class Product {

    String id;
    String name;
    double price;

    public Product(String id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }
    public void DispalyProduct(){
        System.out.println(this.id + " "+ this.name + " "+ this.price);
    }
    public static void main(String[]args){
        Product p1 = new Product("101","Laptop",8500.0);
        p1.DispalyProduct();
    }
}
