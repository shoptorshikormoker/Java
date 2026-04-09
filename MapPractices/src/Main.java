
void main() {
    Scanner input = new Scanner(System.in);

    Book b1 = new Book(1, "author1", "bangla");
    Book b2 = new Book(2, "author2", "english");
    Book b3 = new Book(3, "author3", "math");
    Book b4 = new Book(4, "author4", "ict");
    Book b5 = new Book(5, "author5", "physices");
    Book b6 = new Book(6, "author6", "mgt");
    Book b7 = new Book(7, "author7", "eco");
    Book b8 = new Book(8, "author8", "ete");
    Book b9 = new Book(9, "author9", "sta");
    Book b10 = new Book(10, "author10", "eee");

    Map<Integer, Book> bookMap = new HashMap<>();

    bookMap.put(b1.id, b1);
    bookMap.put(b2.id, b2);
    bookMap.put(b3.id, b3);
    bookMap.put(b4.id, b4);
    bookMap.put(b5.id, b5);
    bookMap.put(b6.id, b6);
    bookMap.put(b7.id, b7);
    bookMap.put(b8.id, b8);
    bookMap.put(b9.id, b9);
    bookMap.put(b10.id, b10);

    IO.println("Give id of the book you search: ");
    int inputid = input.nextInt();

    Book seachedBook = bookMap.get(inputid);
    IO.println("id: " + seachedBook.id + " author: " + seachedBook.author + " bookName: " + seachedBook.bookName);


}
