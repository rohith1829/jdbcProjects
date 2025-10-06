package library_management_system;


import java.sql.*;
import java.util.*;

public class LibraryDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String USER = "root";
    private static final String PASSWORD = "1829";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }


    public boolean issueBook(int studentId, int bookId) throws SQLException {
        String checkQuery = "SELECT available_copies FROM Book WHERE book_id=?";
        String updateBook = "UPDATE Book SET available_copies=available_copies-1 WHERE book_id=?";
        String insertIssue = "INSERT INTO Issue(student_id, book_id, issue_date) VALUES(?,?,CURDATE())";

        try (Connection con = getConnection();
             PreparedStatement psCheck = con.prepareStatement(checkQuery);
             PreparedStatement psUpdate = con.prepareStatement(updateBook);
             PreparedStatement psInsert = con.prepareStatement(insertIssue)) {

            psCheck.setInt(1, bookId);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next() && rs.getInt("available_copies") > 0) {
                con.setAutoCommit(false);

                psUpdate.setInt(1, bookId);
                psUpdate.executeUpdate();

                psInsert.setInt(1, studentId);
                psInsert.setInt(2, bookId);
                psInsert.executeUpdate();

                con.commit();
                return true;
            }
        }
        return false;
    }

    public boolean returnBook(int issueId) throws SQLException {
        String getBook = "SELECT book_id FROM Issue WHERE issue_id=?";
        String updateBook = "UPDATE Book SET available_copies=available_copies+1 WHERE book_id=?";
        String updateIssue = "UPDATE Issue SET return_date=CURDATE() WHERE issue_id=?";

        try (Connection con = getConnection();
             PreparedStatement psGet = con.prepareStatement(getBook);
             PreparedStatement psBook = con.prepareStatement(updateBook);
             PreparedStatement psIssue = con.prepareStatement(updateIssue)) {

            psGet.setInt(1, issueId);
            ResultSet rs = psGet.executeQuery();

            if (rs.next()) {
                int bookId = rs.getInt("book_id");

                con.setAutoCommit(false);

                psBook.setInt(1, bookId);
                psBook.executeUpdate();

                psIssue.setInt(1, issueId);
                psIssue.executeUpdate();

                con.commit();
                return true;
            }
        }
        return false;
    }

    public List<String> searchBook(String keyword) throws SQLException {
        String query = "SELECT title, author, available_copies FROM Book WHERE title LIKE ? OR author LIKE ?";
        List<String> books = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                books.add(rs.getString("title") + " by " + rs.getString("author") +
                        " | Available: " + rs.getInt("available_copies"));
            }
        }
        return books;
    }

    public List<String> studentIssueHistory(int studentId) throws SQLException {
        String query = "SELECT b.title, i.issue_date, i.return_date " +
                       "FROM Issue i JOIN Book b ON i.book_id=b.book_id " +
                       "WHERE i.student_id=?";
        List<String> history = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                history.add(rs.getString("title") + " | Issued: " + rs.getDate("issue_date") +
                        " | Returned: " + rs.getDate("return_date"));
            }
        }
        return history;
    }
}
