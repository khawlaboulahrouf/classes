public class Book {

        String title;
        String author;
        double price;

        public Book(String title, String author, double price) {
            this.title = title;
            this.author = author;
            this.price = price;
        }

        public void display() {
            System.out.println("Title: " + title);
            System.out.println("Author: " + author);
            System.out.println("Price: " + price + " DH");
            System.out.println("-----------------------");
        }

        public static void main(String[] args) {
            Book b1 = new Book("The Alchemist", "Paulo Coelho", 120.0);
            Book b2 = new Book("1984", "George Orwell", 95.0);
            Book b3 = new Book("Le Petit Prince", "Antoine de Saint-Exupéry", 80.0);

            b1.display();
            b2.display();
            b3.display();
        }


}
