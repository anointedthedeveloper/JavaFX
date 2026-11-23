package Session8;

class BookDaoImpl implements BookDao {
    // list is working as a database
    java.util.List<Book> booksList;

    public BookDaoImpl() {
        booksList = new java.util.ArrayList<Book>();
        Book bookObj1 = new Book("Anna", 1);
        Book bookObj2 = new Book("John", 2);
        booksList.add(bookObj1);
        booksList.add(bookObj2);
    }

    @Override
    public void deleteBook(Book book) {
        booksList.remove(book.getBookID());
        System.out.println("Book: Book ID " + book.getBookID()
                + ", deleted from database");
    }

    // retrieve list of booksList from the database
    @Override
    public java.util.List<Book> getAllBooks() {
        return booksList;
    }

    @Override
    public Book getBook(int BookID) {
        return booksList.get(BookID);
    }

    @Override
    public void updateBook(Book book) {
        booksList.get(book.getBookID()).setName(book.getName());
        System.out.println("Book: Book ID " + book.getBookID() + ", updated in the database");
    }
}