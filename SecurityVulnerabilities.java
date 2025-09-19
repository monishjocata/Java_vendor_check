import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Random;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;

public class SecurityVulnerabilities {

    // SQL Injection Vulnerability
    public void sqlInjection(String userId) throws SQLException {
        // VULNERABLE: Direct string interpolation
        String query = "SELECT * FROM users WHERE id = " + userId;
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:users.db");
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            // process result set
        }
    }

    // Command Injection Vulnerability
    public void commandInjection(String hostname) throws IOException {
        // VULNERABLE: Direct execution without sanitization
        Process process = Runtime.getRuntime().exec("ping -c 1 " + hostname);
        // process output
    }

    // Path Traversal Vulnerability
    public String pathTraversal(String filename) throws IOException {
        // VULNERABLE: No path validation
        String filePath = "/var/www/uploads/" + filename;
        return new String(Files.readAllBytes(Paths.get(filePath)));
    }

    // Insecure Deserialization
    public Object insecureDeserialization(byte[] serializedData) throws IOException, ClassNotFoundException {
        // VULNERABLE: Unpickling untrusted data
        try (ObjectInputStream ois = new ObjectInputStream(new java.io.ByteArrayInputStream(serializedData))) {
            return ois.readObject();
        }
    }

    // Weak Cryptography
    public String weakHashing(String password) throws NoSuchAlgorithmException {
        // VULNERABLE: MD5 is cryptographically broken
        MessageDigest md5 = MessageDigest.getInstance("MD5");
        byte[] digest = md5.digest(password.getBytes());
        return new String(digest);
    }

    // Hard-coded Credentials
    public Connection hardcodedCredentials() throws SQLException {
        // VULNERABLE: Hard-coded secrets
        String dbUser = "admin";
        String dbPassword = "admin123";
        String apiKey = "sk-1234567890abcdef";
        String url = "jdbc:postgresql://localhost/mydb";
        return DriverManager.getConnection(url, dbUser, dbPassword);
    }

    // Insecure Random Number Generation
    public String insecureRandomToken() {
        // VULNERABLE: Using predictable random for security-critical operations
        Random rand = new Random();
        StringBuilder token = new StringBuilder();
        for (int i = 0; i < 32; i++) {
            token.append(rand.nextInt(10));
        }
        return token.toString();
    }

    // Information Disclosure
    public void informationDisclosure(Exception e) {
        // VULNERABLE: Exposing stack traces and sensitive info
        System.err.println("Database error: " + e.getMessage() + "\nConnection string: jdbc:postgresql://admin:admin123@localhost/mydb");
    }

    // Insecure File Upload
    public void insecureFileUpload(byte[] fileContent, String filename) throws IOException {
        // VULNERABLE: No file type validation
        Files.write(Paths.get("/var/www/uploads/" + filename), fileContent);
    }

    // XML External Entity (XXE) Vulnerability
    public Document xxe(String xmlData) throws Exception {
        // VULNERABLE: XML parser allows external entities
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        return builder.parse(new java.io.ByteArrayInputStream(xmlData.getBytes()));
    }

    // Insecure Direct Object Reference
    public String insecureDirectObjectReference(int userId, int requestingUserId) throws SQLException {
        // VULNERABLE: No authorization check
        String query = "SELECT profile FROM users WHERE id = " + userId;
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:users.db");
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            return rs.next() ? rs.getString("profile") : null;
        }
    }
}
