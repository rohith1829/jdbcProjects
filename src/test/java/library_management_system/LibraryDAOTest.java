package library_management_system;

import org.junit.jupiter.api.*;
import java.sql.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class LibraryDAOTest {
    private static LibraryDAO dao;

    @BeforeAll
    static void setup() {
        dao = new LibraryDAO();
    }

    @Test
    void testIssueBook() throws SQLException {
        boolean issued = dao.issueBook(1, 1);
        assertTrue(issued, "Book should be issued successfully");
    }

    @Test
    void testReturnBook() throws SQLException {
        boolean returned = dao.returnBook(1);
        assertTrue(returned, "Book should be returned successfully");
    }

    @Test
    void testSearchBook() throws SQLException {
        List<String> result = dao.searchBook("Harry");
        assertNotNull(result);
    }

    @Test
    void testStudentHistory() throws SQLException {
        List<String> history = dao.studentIssueHistory(1);
        assertNotNull(history);
    }
}
