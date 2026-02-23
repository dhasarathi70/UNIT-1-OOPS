class Movie {

    int movieId;
    String movieName;
    String time;
    int price;
    boolean available;

    Movie(int a, String b, String c, int d) {
        this.movieId = a;
        this.movieName = b;
        this.time = c;
        this.price = d;
        this.available = true;
    }

    void display() {
        System.out.println("Movie ID : " + movieId);
        System.out.println("Movie Name : " + movieName);
        System.out.println("Show Time : " + time);
        System.out.println("Ticket Price : " + price);
        
    }
}
