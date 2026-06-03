package batch_430.BookApp;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    BookDao boDao;

    // Add Book
    public boolean addBook(Book b) {

        boolean ans = boDao.addBook(b);

        return ans;
    }

    // Get All Books
    public ArrayList<Book> getAllBook() {

        return boDao.getAllBook();
    }

    // Get Programming Books
    public ArrayList<Book> getAllProgBook() {

        return boDao.getAllProgBook();
    }

    // Get Java Books
    public ArrayList<Book> alljavaBooks() {

        return boDao.alljavaBooks();
    }

    // Get Book By ID
    public Book allBooksById(int id) {

        return boDao.allBooksById(id);
    }

    // Get Book By Author
    public List<Book> bookByAuthor(String author) {

        return boDao.bookByAuthor(author);
    }

    // Highest Price Book
    public Book highPrice() {

        return boDao.highPrice();
    }

    // Highest Rating Book
    public Book highRating() {

        return boDao.highRating();
    }

    // Update Price
    public void updatePriceById(int id, int price) {

        boDao.updatePriceById(id, price);
    }

    // Update Rating
    public void updateRatingById(int id, int rating) {

        boDao.updateRatingById(id, rating);
    }
    public String updateBookCategory(int id, String category) {

        return boDao.updateBookCategory(id, category);
    }

    public String deleteBookById(int id) {

        return boDao.deleteBookById(id);
    }


    public String deleteBooksByAuthor(String author) {

        return boDao.deleteBooksByAuthor(author);
    }

  
    public List<Book> getTop3Books() {

        return boDao.getTop3Books();
    }

  
    public List<Book> getPremiumBooks() {

        return boDao.getPremiumBooks();
    }
    
    
    
}
