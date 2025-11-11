public class Movie {
        String title;
        double rating;

        public Movie(String title, double rating) {
            this.title = title;
            this.rating = rating;
        }

        public void displayRating() {
            System.out.println("Movie: " + title);
            System.out.println("Rating: " + rating);

            if (rating > 8) {
                System.out.println("Review: Excellent ");
            } else if (rating >= 5) {
                System.out.println("Review: Good ");
            } else {
                System.out.println("Review: Poor ");
            }
        }

        public static void main(String[] args) {
            Movie m1 = new Movie("Inception", 9.0);
            Movie m2 = new Movie("Avatar", 7.5);
            Movie m3 = new Movie("Random Movie", 3.5);

            m1.displayRating();
            System.out.println();
            m2.displayRating();
            System.out.println();
            m3.displayRating();
        }
    }


