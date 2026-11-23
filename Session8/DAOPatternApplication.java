package Session8;

public class DAOPatternApplication {
public static void main(String[] args) { 
BookDao bookDao = new BookDaoImpl();  
System.out.println("Book List:"); 
//print all books  
for (Book book : bookDao.getAllBooks()) { 
System.out.println("\nBookID : " + book.getBookID() + ", Name : " + book.getName() + " "); 
} 
//update book 
Book book = bookDao.getAllBooks().get(0);  
book.setName("Harry Long");  
bookDao.updateBook(book); 
//get the book 
bookDao.getBook(0); 
System.out.println("Book: [BookID : " + book.getBookID() + ", Name :" + book.getName() + " ]"); 
}
}