class Book_inventory

{

void add_book(int book_id,String title)

{

System.out.println("book id="+book_id);

System.out.println("title="+title);

}

void add_book(int book_id,String title,String author)

{

System.out.println("book id="+book_id);

System.out.println("title="+title);

System.out.println("author="+author);

}

void add_book(int book_id,String title,String author,double price)

{

System.out.println("book id="+book_id);

System.out.println("title="+title);

System.out.println("author="+author);

System.out.println("price="+price);

}

public static void main(String[]args)

{

Book_inventory Book=new Book_inventory();

Book.add_book(2345,"c++");

Book.add_book(2345,"c++","Bjarne stroustrup");

Book.add_book(2345,"c++","Bjarne stroustrup",300.

 }

}
