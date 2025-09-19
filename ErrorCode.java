import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;
import java.util.NoSuchElementException;

public class ErrorCode {

    public static void main(String[] args) {
        runAllDemonstrations();
    }

    // ==================== COMPILE-TIME ERRORS ====================
    // These would prevent the code from compiling (commented out)
    public void demonstrateSyntaxErrors() {
        // if (true) // Missing braces
        // System.out.println("Hello"); // Missing semicolon
        // int x = 1 = 2; // Invalid assignment
    }

    // ==================== RUNTIME EXCEPTIONS ====================

    public static List<String> demonstrateArithmeticExceptions() {
        List<String> errors = new ArrayList<>();
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            errors.add("ArithmeticException: " + e.getMessage());
        }
        return errors;
    }

    public static List<String> demonstrateNullPointerExceptions() {
        List<String> errors = new ArrayList<>();
        try {
            String s = null;
            s.length();
        } catch (NullPointerException e) {
            errors.add("NullPointerException: Cannot invoke method on a null object");
        }
        return errors;
    }

    public static List<String> demonstrateIndexOutOfBoundsExceptions() {
        List<String> errors = new ArrayList<>();
        try {
            new ArrayList<>().get(0);
        } catch (IndexOutOfBoundsException e) {
            errors.add("IndexOutOfBoundsException: " + e.getMessage());
        }
        try {
            new int[1][-1] = 0;
        } catch (ArrayIndexOutOfBoundsException e) {
            errors.add("ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
        return errors;
    }

    public static List<String> demonstrateClassCastExceptions() {
        List<String> errors = new ArrayList<>();
        try {
            Object i = Integer.valueOf(42);
            String s = (String) i;
        } catch (ClassCastException e) {
            errors.add("ClassCastException: " + e.getMessage());
        }
        return errors;
    }

    public static List<String> demonstrateIllegalArgumentExceptions() {
        List<String> errors = new ArrayList<>();
        try {
            Integer.parseInt("not a number");
        } catch (IllegalArgumentException e) {
            errors.add("IllegalArgumentException: " + e.getMessage());
        }
        return errors;
    }

    public static List<String> demonstrateIOExceptions() {
        List<String> errors = new ArrayList<>();
        try {
            new java.io.FileInputStream("non_existent_file.txt");
        } catch (FileNotFoundException e) {
            errors.add("FileNotFoundException: " + e.getMessage());
        }
        return errors;
    }

    public static List<String> demonstrateNoSuchElementExceptions() {
        List<String> errors = new ArrayList<>();
        try {
            new ArrayList<>().iterator().next();
        } catch (NoSuchElementException e) {
            errors.add("NoSuchElementException: " + e.getMessage());
        }
        return errors;
    }

    public static List<String> demonstrateUnsupportedOperationExceptions() {
        List<String> errors = new ArrayList<>();
        try {
            java.util.List<String> list = java.util.Collections.unmodifiableList(new ArrayList<>());
            list.add("one");
        } catch (UnsupportedOperationException e) {
            errors.add("UnsupportedOperationException: " + e.getMessage());
        }
        return errors;
    }

    // ==================== ERRORS (UNCHECKED) ====================

    public static List<String> demonstrateStackOverflowErrors() {
        List<String> errors = new ArrayList<>();
        try {
            demonstrateStackOverflowErrors();
        } catch (StackOverflowError e) {
            errors.add("StackOverflowError: Infinite recursion");
        }
        return errors;
    }

    public static List<String> demonstrateOutOfMemoryErrors() {
        List<String> errors = new ArrayList<>();
        try {
            List<Object> list = new ArrayList<>();
            while (true) {
                list.add(new byte[1_000_000]);
            }
        } catch (OutOfMemoryError e) {
            errors.add("OutOfMemoryError: Java heap space");
        }
        return errors;
    }

    public static void runAllDemonstrations() {
        System.out.println("Java Error Demonstrations:");
        System.out.println("============================");

        demonstrateAndPrint("ArithmeticExceptions", demonstrateArithmeticExceptions());
        demonstrateAndPrint("NullPointerExceptions", demonstrateNullPointerExceptions());
        demonstrateAndPrint("IndexOutOfBoundsExceptions", demonstrateIndexOutOfBoundsExceptions());
        demonstrateAndPrint("ClassCastExceptions", demonstrateClassCastExceptions());
        demonstrateAndPrint("IllegalArgumentExceptions", demonstrateIllegalArgumentExceptions());
        demonstrateAndPrint("IOExceptions", demonstrateIOExceptions());
        demonstrateAndPrint("NoSuchElementExceptions", demonstrateNoSuchElementExceptions());
        demonstrateAndPrint("UnsupportedOperationExceptions", demonstrateUnsupportedOperationExceptions());

        // Note: Running these error demonstrations can be unstable
        // demonstrateAndPrint("StackOverflowErrors", demonstrateStackOverflowErrors());
        // demonstrateAndPrint("OutOfMemoryErrors", demonstrateOutOfMemoryErrors());
    }

    private static void demonstrateAndPrint(String category, List<String> errors) {
        System.out.println("\n[" + category + "]");
        for (String error : errors) {
            System.out.println("  " + error);
        }
    }
}
