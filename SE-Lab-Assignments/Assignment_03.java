class Book_inventory {

    void add_book(int book_id, String title) {
        System.out.println("Book ID = " + book_id);
        System.out.println("Title = " + title);
    }

    void add_book(int book_id, String title, String author) {
        System.out.println("Book ID = " + book_id);
        System.out.println("Title = " + title);
        System.out.println("Author = " + author);
    }

    void add_book(int book_id, String title, String author, double price) {
        System.out.println("Book ID = " + book_id);
        System.out.println("Title = " + title);
        System.out.println("Author = " + author);
        System.out.println("Price = " + price);
    }

    public static void main(String[] args) {

        Book_inventory Book = new Book_inventory();

        Book.add_book(2345, "C++");

        Book.add_book(2345, "C++", "Bjarne Stroustrup");

        Book.add_book(2345, "C++", "Bjarne Stroustrup", 300.0);
    }
}