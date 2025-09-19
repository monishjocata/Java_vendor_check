import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.net.URL;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

public class InsecureCode {

    // SQL Injection Vulnerability
    public void sqlInjection(String userId) throws SQLException {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/db", "user", "password");
        Statement stmt = con.createStatement();
        // VULNERABLE: Direct string concatenation
        ResultSet rs = stmt.executeQuery("SELECT * FROM users WHERE id = '" + userId + "'");
    }

    // Command Injection Vulnerability
    public void commandInjection(String command) throws IOException {
        // VULNERABLE: Direct execution without sanitization
        Runtime.getRuntime().exec("cmd.exe /c " + command);
    }

    // Path Traversal Vulnerability
    public void pathTraversal(String filename) throws IOException {
        // VULNERABLE: No path validation
        File file = new File("/var/www/uploads/" + filename);
        new FileInputStream(file);
    }

    // Insecure Deserialization
    public void insecureDeserialization(InputStream in) throws IOException, ClassNotFoundException {
        // VULNERABLE: Unpickling untrusted data
        ObjectInputStream ois = new ObjectInputStream(in);
        ois.readObject();
    }

    // Weak Cryptography
    public String weakCryptography(String password) throws NoSuchAlgorithmException {
        // VULNERABLE: MD5 is cryptographically broken
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(password.getBytes());
        return new String(digest);
    }

    // Hard-coded Credentials
    public void hardcodedCredentials() {
        // VULNERABLE: Hard-coded secrets
        String dbPassword = "password123";
        String apiKey = "abcdef123456";
    }

    // Insecure Random Number Generation
    public int insecureRandom() {
        // VULNERABLE: Using predictable random for security-critical operations
        return (int) (Math.random() * 1000);
    }

    // Information Disclosure
    public void informationDisclosure(Exception e) {
        // VULNERABLE: Exposing stack traces and sensitive info
        e.printStackTrace();
    }

    // Insecure File Upload
    public void insecureFileUpload(InputStream in, String filename) throws IOException {
        // VULNERABLE: No file type validation
        File file = new File("/var/www/uploads/" + filename);
        new FileOutputStream(file).write(in.readAllBytes());
    }

    // XML External Entity (XXE) Vulnerability
    public void xxe(InputStream in) throws ParserConfigurationException, SAXException, IOException {
        // VULNERABLE: XML parser allows external entities
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.parse(in);
    }

    // Cross-Site Scripting (XSS)
    public void xss(HttpServletRequest request) {
        String query = request.getParameter("query");
        // VULNERABLE: Directly printing user input to output
        System.out.println(query);
    }

    // Missing Authentication
    public void missingAuthentication() {
        // VULNERABLE: No authentication check
        System.out.println("Admin page access granted.");
    }

    // Missing Authorization
    public void missingAuthorization(String userRole) {
        // VULNERABLE: No authorization check
        System.out.println("Performing admin action.");
    }

    // Use of HTTP instead of HTTPS
    public void insecureCommunication(String url) throws IOException {
        // VULNERABLE: Using HTTP
        new URL(url).openConnection().connect();
    }

    // Insecure Logging
    public void insecureLogging(String username, String password) {
        // VULNERABLE: Logging sensitive information
        System.out.println("User '" + username + "' with password '" + password + "' logged in.");
    }

    // Insecure Cookies
    public Cookie insecureCookie() {
        // VULNERABLE: Cookie not marked as secure or HttpOnly
        Cookie cookie = new Cookie("session_id", "12345");
        return cookie;
    }
}
