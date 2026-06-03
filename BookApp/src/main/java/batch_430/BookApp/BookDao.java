package batch_430.BookApp;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class BookDao {

    @Autowired
    SessionFactory sf;

    // Add Book
    public boolean addBook(Book b) {

        Session ssn = sf.openSession();

        Transaction tr = ssn.beginTransaction();

        ssn.persist(b);

        tr.commit();

        ssn.close();

        return true;
    }

    // Get All Books
    public ArrayList<Book> getAllBook() {

        Session ssn = sf.openSession();

        Query<Book> query = ssn.createQuery("from Book", Book.class);

        ArrayList<Book> list = (ArrayList<Book>) query.list();

        ssn.close();

        return list;
    }

    // Get Programming Books
    public ArrayList<Book> getAllProgBook() {

        Session ssn = sf.openSession();

        Query<Book> query = ssn.createQuery(
                "from Book where category='Programming'",
                Book.class);

        ArrayList<Book> list = (ArrayList<Book>) query.list();

        ssn.close();

        return list;
    }

    // Get Java Books
    public ArrayList<Book> alljavaBooks() {

        Session ssn = sf.openSession();

        Query<Book> query = ssn.createQuery(
                "from Book where name like '%Java%'",
                Book.class);

        ArrayList<Book> list = (ArrayList<Book>) query.list();

        ssn.close();

        return list;
    }

    // Get Book By ID
    public Book allBooksById(int id) {

        Session ssn = sf.openSession();

        Book b = ssn.get(Book.class, id);

        ssn.close();

        return b;
    }

    // Get Book By Author
    public List<Book> bookByAuthor(String author) {

        Session ssn = sf.openSession();

        Query<Book> query = ssn.createQuery(
                "from Book where author=:auth",
                Book.class);

        query.setParameter("auth", author);

        List<Book> list = query.list();

        ssn.close();

        return list;
    }

    // Highest Price Book
    public Book highPrice() {

        Session ssn = sf.openSession();

        Query<Book> query = ssn.createQuery(
                "from Book order by price desc",
                Book.class);

        query.setMaxResults(1);

        Book b = query.uniqueResult();

        ssn.close();

        return b;
    }

    // Highest Rating Book
    public Book highRating() {

        Session ssn = sf.openSession();

        Query<Book> query = ssn.createQuery(
                "from Book order by rating desc",
                Book.class);

        query.setMaxResults(1);

        Book b = query.uniqueResult();

        ssn.close();

        return b;
    }

    // Update Price By ID
    public void updatePriceById(int id, int price) {

        Session ssn = sf.openSession();

        Transaction tr = ssn.beginTransaction();

        Book b = ssn.get(Book.class, id);

        if (b != null) {

            b.setPrice(price);

            ssn.merge(b);
        }

        tr.commit();

        ssn.close();
    }

    // Update Rating By ID
    public void updateRatingById(int id, int rating) {

        Session ssn = sf.openSession();

        Transaction tr = ssn.beginTransaction();

        Book b = ssn.get(Book.class, id);

        if (b != null) {

            b.setRating(rating);

            ssn.merge(b);
        }

        tr.commit();

        ssn.close();
    }
    

    public String updateBookCategory(int id, String category) {

        Session ssn = sf.openSession();
        Transaction tr = ssn.beginTransaction();

        Book book = ssn.get(Book.class, id);

        if (book != null) {

            book.setCategory(category);

            ssn.update(book);

            tr.commit();
            ssn.close();

            return "Category Updated Successfully";
        }

        ssn.close();
        return "Book Not Found";
    }


    public String deleteBookById(int id) {

        Session ssn = sf.openSession();
        Transaction tr = ssn.beginTransaction();

        Book book = ssn.get(Book.class, id);

        if (book != null) {

            ssn.remove(book);

            tr.commit();
            ssn.close();

            return "Book Deleted Successfully";
        }

        ssn.close();
        return "Book Not Found";
    }

    // 13. Delete Books By Author

    public String deleteBooksByAuthor(String author) {

        Session ssn = sf.openSession();
        Transaction tr = ssn.beginTransaction();

        Query query = ssn.createQuery(
                "delete from Book where author = :auth");

        query.setParameter("auth", author);

        int count = query.executeUpdate();

        tr.commit();
        ssn.close();

        return count + " Books Deleted";
    }

    // 14. Fetch Top 3 Highest Rating Books
   
    public List<Book> getTop3Books() {

        Session ssn = sf.openSession();

        Query<Book> query = ssn.createQuery(
                "from Book order by rating desc",
                Book.class);

        query.setMaxResults(3);

        List<Book> list = query.list();

        ssn.close();

        return list;
    }

    // 15. Fetch Premium Books
    public List<Book> getPremiumBooks() {

        Session ssn = sf.openSession();

        Query<Book> query = ssn.createQuery(
                "from Book where price > 1000 and rating > 4",
                Book.class);

        List<Book> list = query.list();

        ssn.close();

        return list;
    }
}