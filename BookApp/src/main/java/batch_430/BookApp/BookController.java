package batch_430.BookApp;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class BookController {

    @Autowired
    BookService boService;

    @GetMapping("/")
    public String getindexPage() {
        return "HELLO WELCOME TO INDEX PAGE";
    }

    @PostMapping("/add-book")
    public void addBook(@RequestBody Book b) {

        boolean ans = boService.addBook(b);

        if (ans) {
            System.out.println("well done object saved");
        } else {
            System.out.println("method run but object not created");
        }
    }

    @GetMapping("/get-all")
    public ArrayList<Book> getAllEmployee() {
        return boService.getAllBook();
    }

    @GetMapping("/get-allProgBook")
    public ArrayList<Book> allProgrammingBooks() {
        return boService.getAllProgBook();
    }

    @GetMapping("/get-alljavabook")
    public ArrayList<Book> alljavaBooks() {
        return boService.alljavaBooks();
    }

    @GetMapping("/get-allBookbyId")
    public Book allBookByID(@RequestParam int id) {
        return boService.allBooksById(id);
    }

    @GetMapping("/get-bookByAuthor")
    public List<Book> bookByAuthor(@RequestParam String autho) {
        return boService.bookByAuthor(autho);
    }

    @GetMapping("/get-highPrice")
    public Book highPrice() {
        return boService.highPrice();
    }

    @GetMapping("/get-highRating")
    public Book highRating() {
        return boService.highRating();
    }

    @PutMapping("/updatePriceById")
    public void updatePriceById(@RequestParam int id,
                                @RequestParam int price) {

        boService.updatePriceById(id, price);
    }

    @PutMapping("/updateRatingById")
    public void updateRatingById(@RequestParam int id,
                                 @RequestParam int rating) {

        boService.updatePriceById(id, rating);
    }


    // 11. Update Book Category By Id
    @PutMapping("/update-category/{id}/{category}")
    public String updateBookCategory(@PathVariable int id,
                                     @PathVariable String category) {

        return boService.updateBookCategory(id, category);
    }

    // 12. Delete Book By Id
    @DeleteMapping("/delete-book/{id}")
    public String deleteBookById(@PathVariable int id) {

        return boService.deleteBookById(id);
    }

    // 13. Delete Books By Author
    @DeleteMapping("/delete-books-author/{author}")
    public String deleteBooksByAuthor(@PathVariable String author) {

        return boService.deleteBooksByAuthor(author);
    }

    // 14. Fetch Top 3 Highest Rating Books
    @GetMapping("/top3-books")
    public List<Book> getTop3Books() {

        return boService.getTop3Books();
    }

    // 15. Fetch Premium Books
    @GetMapping("/premium-books")
    public List<Book> getPremiumBooks() {

        return boService.getPremiumBooks();
    }
	
	
	
	
	
	
	
	
	
	
	
	
	
}
