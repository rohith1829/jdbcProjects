package library_management_system;


import java.sql.SQLException;
import java.util.List;

public class LibraryService {
    private final LibraryDAO dao = new LibraryDAO();

    public boolean issueBook(int studentId, int bookId) {
        try {
            return dao.issueBook(studentId, bookId);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean returnBook(int issueId) {
        try {
            return dao.returnBook(issueId);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void searchBook(String keyword) {
        try {
            List<String> books = dao.searchBook(keyword);
            books.forEach(System.out::println);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void showStudentHistory(int studentId) {
        try {
            List<String> history = dao.studentIssueHistory(studentId);
            history.forEach(System.out::println);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
