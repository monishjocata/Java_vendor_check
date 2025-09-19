
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class BuggyCode {

    // Simulating global state bug
    private static int counter = 0;

    public static void main(String[] args) {
        demonstrateBugs();
    }

    static class BuggyCalculator {
        private List<Double> history = new ArrayList<>();
        private double memory = 0;

        // Division by zero bug
        public double divide(double a, double b) {
            // BUG: No division by zero check
            return a / b; // Will throw ArithmeticException if b is 0
        }

        // Index out of bounds bug
        public List<Double> getLastNResults(int n) {
            // BUG: No bounds checking
            List<Double> results = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                // Will throw IndexOutOfBoundsException if n > history.size()
                results.add(history.get(history.size() - 1 - i));
            }
            return results;
        }

        // Type error bug
        public void addToMemory(Object value) {
            // BUG: No type checking
            // Will throw ClassCastException if value is not a Number
            this.memory += (Double) value;
        }

        // Logic error in conditional
        public double calculateDiscount(double price, String customerType) {
            // BUG: Logic error in conditions
            double discount = 0.0; // Must be initialized
            if (customerType.equals("premium")) {
                discount = 0.2;
            } else if (customerType.equals("regular")) {
                discount = 0.1;
            } else if (customerType.equals("vip")) {
                discount = 0.3;
            }
            // BUG: No else clause - discount remains 0.0 for other types
            return price * (1 - discount);
        }
    }

    static class BuggyDataProcessor {
        private List<String> data = new ArrayList<>();
        // Simulating mutable default argument with a static list
        private static List<String> sharedItems = new ArrayList<>();

        // Mutable default argument bug simulation
        public void addItems(List<String> items) {
            if (items == null) {
                items = sharedItems; // BUG: Multiple instances will share and modify the same list
            }
            items.add("default_item");
            this.data.addAll(items);
        }

        // Off-by-one error
        public List<Object> getMiddleElements(List<Object> lst) {
            // BUG: Off-by-one error
            if (lst.size() <= 2) {
                return lst;
            }
            int start = lst.size() / 2 - 1;
            int end = lst.size() / 2 + 1;
            // BUG: subList's end index is exclusive, and can go out of bounds
            return lst.subList(start, end + 1);
        }

        // Infinite loop bug
        public List<Integer> countdown(int start) {
            // BUG: Potential infinite loop
            List<Integer> result = new ArrayList<>();
            int current = start;
            while (current >= 0) {
                result.add(current);
                // BUG: Forgot to decrement current - infinite loop!
            }
            return result;
        }

        // Variable shadowing bug
        public int processNumbers(List<Integer> numbers) {
            // BUG: Variable shadowing
            int total = 0;
            for (int total_shadow : numbers) { // Renamed to compile, but logic is the same
                total_shadow += 1; // This doesn't accumulate correctly
                total = total_shadow;
            }
            return total; // Returns last number + 1, not sum
        }

        // Resource leak bug
        public void readConfigFile(String filename) throws IOException {
            // BUG: Resource leak - file not properly closed
            FileReader f = new FileReader(filename); // BUG: No try-with-resources
            // ... processing ...
            // BUG: File never closed if an exception occurs before close()
            f.close();
        }
    }

    static class BuggyStringProcessor {
        // Encoding/Unicode bug
        public void saveText(String text, String filename) throws IOException {
            // BUG: Encoding issues
            try (FileWriter f = new FileWriter(filename)) {
                // BUG: No encoding specified, may fail with Unicode on some platforms
                f.write(text);
            }
        }

        // String comparison bug
        public boolean validatePassword(String password) {
            // BUG: Case-sensitive comparison
            String[] forbidden = {"password", "admin", "123456"};
            for (String p : forbidden) {
                if (p.equals(password)) { // BUG: Case-sensitive check misses "Password", "ADMIN", etc.
                    return false;
                }
            }
            return true;
        }
    }

    static class BuggyDateTimeHandler {
        // Timezone bug
        public String getCurrentTimestamp() {
            // BUG: No timezone handling
            // BUG: Uses local timezone, inconsistent across systems
            return LocalDateTime.now().toString();
        }

        // Date calculation bug
        public LocalDate addBusinessDays(LocalDate startDate, int days) {
            // BUG: Incorrect business day calculation
            LocalDate current = startDate;
            int added = 0;
            while (added < days) {
                current = current.plusDays(1);
                // BUG: DayOfWeek is an enum, not integer 0-6
                if (current.getDayOfWeek() != DayOfWeek.SATURDAY && current.getDayOfWeek() != DayOfWeek.SUNDAY) {
                    added += 1;
                }
            }
            return current;
        }

        // Leap year bug
        public boolean isLeapYear(int year) {
            // BUG: Incorrect leap year logic
            // BUG: Incomplete leap year calculation
            return year % 4 == 0; // Missing century year rules
        }
    }

    static class BuggyCollections {
        // Dictionary key error
        public String getUserInfo(Map<Integer, Map<String, String>> users, int userId) {
            // BUG: No key existence check
            // BUG: Will throw NullPointerException if userId doesn't exist
            Map<String, String> user = users.get(userId);
            return user.get("name") + " - " + user.get("email");
        }

        // List modification during iteration
        public List<Integer> removeEvenNumbers(List<Integer> numbers) {
            // BUG: Modifying list during iteration
            for (Integer num : numbers) {
                if (num % 2 == 0) {
                    // BUG: Modifying list while iterating over it, throws ConcurrentModificationException
                    numbers.remove(num);
                }
            }
            return numbers;
        }

        // Set/List confusion
        public List<Object> findUniqueItems(List<Object> items) {
            // BUG: Incorrect data structure usage
            List<Object> unique = new ArrayList<>();
            for (Object item : items) {
                // BUG: Inefficient O(n) lookup instead of using set
                if (!unique.contains(item)) {
                    unique.add(item);
                }
            }
            return unique;
        }
    }

    // Global state bug
    public static int incrementCounter() {
        // BUG: Global state modification
        counter++;
        // BUG: Not thread-safe
        return counter;
    }

    // Memory leak simulation
    static class MemoryLeakExample {
        private static List<Object> data = new ArrayList<>();

        public int processLargeData(Object newData) {
            // BUG: Accumulating data without cleanup
            data.add(newData);
            return data.size();
        }
    }

    public static void demonstrateBugs() {
        BuggyCalculator calc = new BuggyCalculator();
        BuggyDataProcessor processor = new BuggyDataProcessor();
        BuggyCollections collections = new BuggyCollections();
        Map<Integer, Map<String, String>> users = new HashMap<>();
        Map<String, String> user1 = new HashMap<>();
        user1.put("name", "John Doe");
        user1.put("email", "john.doe@example.com");
        users.put(1, user1);


        // These will cause various errors:
        try {
            calc.divide(10, 0); // Division by zero
        } catch (ArithmeticException e) {
            System.out.println("Caught division by zero");
        }

        try {
            calc.getLastNResults(5); // Index error
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Caught index error");
        }

        try {
            calc.addToMemory("not a number"); // Type error
        } catch (ClassCastException e) {
            System.out.println("Caught type error");
        }

        try {
            collections.getUserInfo(users, 2); // Key error
        } catch (NullPointerException e) {
            System.out.println("Caught key error (NullPointerException)");
        }

        try {
            List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4));
            collections.removeEvenNumbers(numbers);
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("Caught ConcurrentModificationException");
        }
    }
}
