// Driver.java
// Driver class for interactive polynomial addition

import java.util.Scanner;
import edu.miracosta.cs113.Polynomial;
import edu.miracosta.cs113.Term;

public class Driver {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Polynomial poly1 = new Polynomial();
        Polynomial poly2 = new Polynomial();
        Polynomial result = null;
        boolean running = true;

        while (running) {
            System.out.println("\n--- Polynomial Adder Menu ---");
            System.out.println("1. Enter first polynomial");
            System.out.println("2. Enter second polynomial");
            System.out.println("3. Add polynomials");
            System.out.println("4. Display result");
            System.out.println("5. Display polynomials");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    poly1 = inputPolynomial("first");
                    break;
                case 2:
                    poly2 = inputPolynomial("second");
                    break;
                case 3:
                    result = addPolynomials(poly1, poly2);
                    System.out.println("Polynomials added successfully.");
                    break;
                case 4:
                    displayResult(result);
                    break;
                case 5:
                    displayPolynomials(poly1, poly2);
                    break;
                case 6:
                    running = false;
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-6.");
            }
        }
        scanner.close();
    }

    /**
     * Prompts user to input a polynomial.
     * User enters terms one at a time in the format: coefficient exponent
     * For example: 5 3 for 5x^3, or 7 0 for constant 7
     * 
     * @param polynomialName the name of the polynomial being input (e.g., "first", "second")
     * @return the constructed Polynomial
     */
    private static Polynomial inputPolynomial(String polynomialName) {
        Polynomial polynomial = new Polynomial();
        System.out.println("\nEnter " + polynomialName + " polynomial:");
        System.out.println("Enter terms as 'coefficient exponent' (e.g., '5 3' for 5x^3)");
        System.out.println("Enter 'done' when finished:");

        while (true) {
            System.out.print("Enter term (or 'done'): ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("done")) {
                break;
            }

            try {
                String[] parts = input.split("\\s+");
                if (parts.length != 2) {
                    System.out.println("Invalid format. Please enter 'coefficient exponent'");
                    continue;
                }

                int coefficient = Integer.parseInt(parts[0]);
                int exponent = Integer.parseInt(parts[1]);
                Term term = new Term(coefficient, exponent);
                polynomial.addTerm(term);
                System.out.println("Term added: " + term.toString());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter integers for coefficient and exponent.");
            }
        }

        if (polynomial.getNumTerms() == 0) {
            System.out.println("No terms entered. Creating empty polynomial.");
        } else {
            System.out.println("Polynomial: " + polynomial.toString());
        }

        return polynomial;
    }

    /**
     * Adds two polynomials together and returns the result.
     * This method creates a copy of the first polynomial and adds the second to it.
     * This method follows polynomial addition rules: combining like terms (same exponent).
     * 
     * @param p1 the first polynomial
     * @param p2 the second polynomial
     * @return a new Polynomial representing the sum of p1 and p2
     * @throws IllegalArgumentException if either polynomial is null
     */
    public static Polynomial addPolynomials(Polynomial p1, Polynomial p2) {
        if (p1 == null || p2 == null) {
            throw new IllegalArgumentException("Polynomials cannot be null");
        }

        // Create a copy of the first polynomial to avoid modifying the original
        Polynomial result = new Polynomial(p1);
        // Add the second polynomial to the result
        result.add(p2);
        return result;
    }

    /**
     * Displays the result polynomial to the user.
     * 
     * @param result the result polynomial to display
     */
    private static void displayResult(Polynomial result) {
        if (result == null) {
            System.out.println("\nNo result yet. Please add polynomials first.");
        } else {
            System.out.println("\nResult: " + result.toString());
            System.out.println("Number of terms: " + result.getNumTerms());
        }
    }

    /**
     * Displays both input polynomials to the user.
     * 
     * @param poly1 the first polynomial
     * @param poly2 the second polynomial
     */
    private static void displayPolynomials(Polynomial poly1, Polynomial poly2) {
        System.out.println("\nFirst polynomial: " + poly1.toString());
        System.out.println("Number of terms: " + poly1.getNumTerms());
        System.out.println("\nSecond polynomial: " + poly2.toString());
        System.out.println("Number of terms: " + poly2.getNumTerms());
    }
}

