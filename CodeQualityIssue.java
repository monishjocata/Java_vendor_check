import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Bad: No Javadoc for class
public class CodeQualityIssue {

    // Bad: Global variables
    public static String globalVar = "bad practice";
    public static final int ANOTHER_GLOBAL = 123;

    // Bad: Class name not PascalCase (simulated with inner class)
    class badClassName {
        // Bad: No spaces after commas in constructor
        public badClassName(String name, int age, String email) {
            this.name=name; // Bad: No spaces around assignment
            this.age =age;   // Bad: Inconsistent spacing
            this.email= email;
            this._private_var = "should be documented";

            // Bad: Magic number without explanation
            if (age > 65) {
                this.discount = 0.15;
            }
        }

        private String name;
        private int age;
        private String email;
        private String _private_var;
        private double discount;

        // Bad: Method name not camelCase
        public String getName() {
            return name;
        }

        // Bad: Too many parameters
        public void updateUserInfo(String name, int age, String email, String phone, String address, String city, String state, String zipCode, String country) {
            this.name = name;
            this.age = age;
            this.email = email;
            // ... and so on
        }

        // Bad: No Javadoc, unclear method purpose
        public int calc(int x, int y, Integer z) {
            if (z != null) {
                return x * y + z;
            } else {
                return x * y;
            }
        }

        // Bad: Complex nested conditions
        public boolean checkEligibility(String userType, int age, int income, int creditScore) {
            if (userType.equals("premium")) {
                if (age >= 18) {
                    if (income > 50000) {
                        if (creditScore > 700) {
                            return true;
                        } else {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
    }

    // Bad: Function name not descriptive
    public static List<Integer> func1(List<Integer> data) {
        List<Integer> result = new ArrayList<>();
        for (Integer item : data) {
            if (item > 0) {
                result.add(item * 2);
            }
        }
        return result;
    }

    // Bad: Unused variables
    public int calculateSomething() {
        int anotherUnused = 42;
        int x = 10;
        int y = 20;
        // z is calculated but never used
        int z = x + y;
        return x * y;
    }

    // Bad: Inconsistent naming conventions
    class user_manager { // Should be UserManager
        public List<String> UserList = new ArrayList<>(); // Should be userList
        public final int MAX_users = 100; // Should be MAX_USERS
        public String current_User = null; // Should be currentUser

        public void AddUser(String NewUser) { // Should be addUser, newUser
            UserList.add(NewUser);
        }
    }

    // Bad: Code duplication
    class DatabaseManager {
        public void saveUser(String name, String email, int age) throws SQLException {
            Connection conn = DriverManager.getConnection("jdbc:sqlite:database.db"); // Duplicated code
            Statement stmt = conn.createStatement(); // Duplicated code
            stmt.execute("INSERT INTO users VALUES ('" + name + "', '" + email + "', " + age + ")"); // Duplicated code
            conn.close(); // Duplicated code
        }

        public void saveProduct(String name, double price, String category) throws SQLException {
            Connection conn = DriverManager.getConnection("jdbc:sqlite:database.db"); // Duplicated code
            Statement stmt = conn.createStatement(); // Duplicated code
            stmt.execute("INSERT INTO products VALUES ('" + name + "', " + price + ", '" + category + "')"); // Duplicated code
            conn.close(); // Duplicated code
        }
    }

    // Bad: Magic numbers and strings throughout
    public double calculatePricing(double basePrice, String customerType) {
        double discount;
        if (customerType.equals("premium")) { // Magic string
            discount = basePrice * 0.15; // Magic number
        } else if (customerType.equals("gold")) { // Magic string
            discount = basePrice * 0.25; // Magic number
        } else {
            discount = 0;
        }

        double tax = (basePrice - discount) * 0.08; // Magic number
        double shipping = 15.99; // Magic number

        return basePrice - discount + tax + shipping;
    }

    // Bad: No error handling
    public int divideNumbers(int a, int b) {
        return a / b; // No check for division by zero
    }

    public String readFile(String filename) throws IOException {
        return new String(Files.readAllBytes(Paths.get(filename))); // No check if file exists
    }

    public String accessMap(Map<String, String> data, String key) {
        return data.get(key); // No check if key exists, returns null
    }

    // Bad: Commented out code left in
    public void oldFunction() {
        // Old implementation
        // List<String> result = new ArrayList<>();
        // for (Item item : data) {
        //     if (item.isValid()) {
        //         result.add(item.process());
        //     }
        // }
        // return result;
    }

    // Bad: Hardcoded file paths
    public String loadConfig() throws IOException {
        // Hardcoded path
        return new String(Files.readAllBytes(Paths.get("/home/user/config.ini")));
    }

    // Bad: Poor variable names
    public double calculate(double x, double y, double z) {
        double a = x + y;
        double b = a * z;
        double c = b / 2;
        double d = Math.sqrt(c);
        return d;
    }

    public static void main(String[] args) {
        // Bad: No proper main function structure
        CodeQualityIssue instance = new CodeQualityIssue();
        badClassName user = instance.new badClassName("John", 30, "john@example.com");
        System.out.println(user.getName());

        List<Integer> data = new ArrayList<>();
        data.add(1);
        data.add(-2);
        data.add(3);
        System.out.println(func1(data));
    }
}
