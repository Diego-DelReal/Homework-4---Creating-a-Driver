// DriverTest.java
// JUnit test class for testing Driver polynomial addition functionality

import org.junit.Test;
import static org.junit.Assert.*;
import edu.miracosta.cs113.Polynomial;
import edu.miracosta.cs113.Term;

public class DriverTest {

    /**
     * Test case: Adding two simple polynomials with single terms.
     * Example: (5x^2) + (3x^2) = 8x^2
     */
    @Test
    public void testAddPolynomials_SimpleCase() {
        Polynomial p1 = new Polynomial();
        Polynomial p2 = new Polynomial();

        // Create p1: 5x^2
        p1.addTerm(new Term(5, 2));

        // Create p2: 3x^2
        p2.addTerm(new Term(3, 2));

        // Add polynomials
        Polynomial result = Driver.addPolynomials(p1, p2);

        // Expected: 8x^2 (one term with coefficient 8 and exponent 2)
        assertNotNull("Result should not be null", result);
        assertEquals("Result should have 1 term", 1, result.getNumTerms());
        assertEquals("Coefficient should be 8", 8, result.getTerm(0).getCoefficient());
        assertEquals("Exponent should be 2", 2, result.getTerm(0).getExponent());
    }

    /**
     * Test case: Adding polynomials with different degrees.
     * Example: (5x^3 + 2x) + (3x^2) = 5x^3 + 3x^2 + 2x
     */
    @Test
    public void testAddPolynomials_DifferentDegrees() {
        Polynomial p1 = new Polynomial();
        Polynomial p2 = new Polynomial();

        // Create p1: 5x^3 + 2x
        p1.addTerm(new Term(5, 3));
        p1.addTerm(new Term(2, 1));

        // Create p2: 3x^2
        p2.addTerm(new Term(3, 2));

        // Add polynomials
        Polynomial result = Driver.addPolynomials(p1, p2);

        // Expected: 5x^3 + 3x^2 + 2x (3 terms in descending order by exponent)
        assertNotNull("Result should not be null", result);
        assertEquals("Result should have 3 terms", 3, result.getNumTerms());

        // Verify terms are in correct order and have correct values
        assertEquals("First term should be 5x^3", 5, result.getTerm(0).getCoefficient());
        assertEquals("First term exponent should be 3", 3, result.getTerm(0).getExponent());

        assertEquals("Second term should be 3x^2", 3, result.getTerm(1).getCoefficient());
        assertEquals("Second term exponent should be 2", 2, result.getTerm(1).getExponent());

        assertEquals("Third term should be 2x", 2, result.getTerm(2).getCoefficient());
        assertEquals("Third term exponent should be 1", 1, result.getTerm(2).getExponent());
    }

    /**
     * Test case: Adding two empty polynomials.
     * Example: (empty) + (empty) = empty
     */
    @Test
    public void testAddPolynomials_EmptyPolynomials() {
        Polynomial p1 = new Polynomial();
        Polynomial p2 = new Polynomial();

        // Both are empty

        // Add polynomials
        Polynomial result = Driver.addPolynomials(p1, p2);

        // Expected: empty polynomial (0 terms)
        assertNotNull("Result should not be null", result);
        assertEquals("Result should have 0 terms", 0, result.getNumTerms());
    }

    /**
     * Test case: Adding an empty polynomial to a non-empty polynomial.
     * Example: (5x^2) + (empty) = 5x^2
     */
    @Test
    public void testAddPolynomials_EmptyAndNonEmpty() {
        Polynomial p1 = new Polynomial();
        Polynomial p2 = new Polynomial();

        // Create p1: 5x^2
        p1.addTerm(new Term(5, 2));
        // p2 is empty

        // Add polynomials
        Polynomial result = Driver.addPolynomials(p1, p2);

        // Expected: 5x^2
        assertNotNull("Result should not be null", result);
        assertEquals("Result should have 1 term", 1, result.getNumTerms());
        assertEquals("Coefficient should be 5", 5, result.getTerm(0).getCoefficient());
        assertEquals("Exponent should be 2", 2, result.getTerm(0).getExponent());
    }

    /**
     * Test case: Adding polynomials with negative coefficients.
     * Example: (5x^2 - 3x) + (-2x^2 + 4x) = 3x^2 + x
     */
    @Test
    public void testAddPolynomials_NegativeCoefficients() {
        Polynomial p1 = new Polynomial();
        Polynomial p2 = new Polynomial();

        // Create p1: 5x^2 - 3x
        p1.addTerm(new Term(5, 2));
        p1.addTerm(new Term(-3, 1));

        // Create p2: -2x^2 + 4x
        p2.addTerm(new Term(-2, 2));
        p2.addTerm(new Term(4, 1));

        // Add polynomials
        Polynomial result = Driver.addPolynomials(p1, p2);

        // Expected: 3x^2 + x
        assertNotNull("Result should not be null", result);
        assertEquals("Result should have 2 terms", 2, result.getNumTerms());

        assertEquals("First term should be 3x^2", 3, result.getTerm(0).getCoefficient());
        assertEquals("First term exponent should be 2", 2, result.getTerm(0).getExponent());

        assertEquals("Second term should be x (coefficient 1)", 1, result.getTerm(1).getCoefficient());
        assertEquals("Second term exponent should be 1", 1, result.getTerm(1).getExponent());
    }

    /**
     * Test case: Adding polynomials correctly combines like terms.
     * Example: (3x^2 + 2x^2 + 5) + (x^2 + 2) = 6x^2 + 7
     */
    @Test
    public void testAddPolynomials_CombineLikeTerms() {
        Polynomial p1 = new Polynomial();
        Polynomial p2 = new Polynomial();

        // Create p1: 3x^2 + 2x^2 + 5
        // (Note: addTerm will combine 3x^2 and 2x^2 into 5x^2)
        p1.addTerm(new Term(5, 2));
        p1.addTerm(new Term(5, 0));

        // Create p2: x^2 + 2
        p2.addTerm(new Term(1, 2));
        p2.addTerm(new Term(2, 0));

        // Add polynomials
        Polynomial result = Driver.addPolynomials(p1, p2);

        // Expected: 6x^2 + 7
        assertNotNull("Result should not be null", result);
        assertEquals("Result should have 2 terms", 2, result.getNumTerms());

        assertEquals("First term should be 6x^2", 6, result.getTerm(0).getCoefficient());
        assertEquals("First term exponent should be 2", 2, result.getTerm(0).getExponent());

        assertEquals("Second term should be 7 (constant)", 7, result.getTerm(1).getCoefficient());
        assertEquals("Second term exponent should be 0", 0, result.getTerm(1).getExponent());
    }

    /**
     * Test case: Adding polynomials with higher degree terms.
     * Example: (x^5 + 2x^3) + (3x^4 + x) = x^5 + 3x^4 + 2x^3 + x
     */
    @Test
    public void testAddPolynomials_HigherDegrees() {
        Polynomial p1 = new Polynomial();
        Polynomial p2 = new Polynomial();

        // Create p1: x^5 + 2x^3
        p1.addTerm(new Term(1, 5));
        p1.addTerm(new Term(2, 3));

        // Create p2: 3x^4 + x
        p2.addTerm(new Term(3, 4));
        p2.addTerm(new Term(1, 1));

        // Add polynomials
        Polynomial result = Driver.addPolynomials(p1, p2);

        // Expected: x^5 + 3x^4 + 2x^3 + x
        assertNotNull("Result should not be null", result);
        assertEquals("Result should have 4 terms", 4, result.getNumTerms());

        assertEquals("Result[0] should be x^5", 1, result.getTerm(0).getCoefficient());
        assertEquals("Result[0] exponent should be 5", 5, result.getTerm(0).getExponent());

        assertEquals("Result[1] should be 3x^4", 3, result.getTerm(1).getCoefficient());
        assertEquals("Result[1] exponent should be 4", 4, result.getTerm(1).getExponent());

        assertEquals("Result[2] should be 2x^3", 2, result.getTerm(2).getCoefficient());
        assertEquals("Result[2] exponent should be 3", 3, result.getTerm(2).getExponent());

        assertEquals("Result[3] should be x", 1, result.getTerm(3).getCoefficient());
        assertEquals("Result[3] exponent should be 1", 1, result.getTerm(3).getExponent());
    }

    /**
     * Test case: Adding polynomials with negative exponents.
     * Example: (5x^2 + 3x^-1) + (2x^2 + x^-1) = 7x^2 + 4x^-1
     */
    @Test
    public void testAddPolynomials_NegativeExponents() {
        Polynomial p1 = new Polynomial();
        Polynomial p2 = new Polynomial();

        // Create p1: 5x^2 + 3x^-1
        p1.addTerm(new Term(5, 2));
        p1.addTerm(new Term(3, -1));

        // Create p2: 2x^2 + x^-1
        p2.addTerm(new Term(2, 2));
        p2.addTerm(new Term(1, -1));

        // Add polynomials
        Polynomial result = Driver.addPolynomials(p1, p2);

        // Expected: 7x^2 + 4x^-1
        assertNotNull("Result should not be null", result);
        assertEquals("Result should have 2 terms", 2, result.getNumTerms());

        assertEquals("First term should be 7x^2", 7, result.getTerm(0).getCoefficient());
        assertEquals("First term exponent should be 2", 2, result.getTerm(0).getExponent());

        assertEquals("Second term should be 4x^-1", 4, result.getTerm(1).getCoefficient());
        assertEquals("Second term exponent should be -1", -1, result.getTerm(1).getExponent());
    }

    /**
     * Test case: Adding polynomials results in canceling terms.
     * Example: (5x^2 + 3x) + (-5x^2 - 3x) = 0
     */
    @Test
    public void testAddPolynomials_CancelingTerms() {
        Polynomial p1 = new Polynomial();
        Polynomial p2 = new Polynomial();

        // Create p1: 5x^2 + 3x
        p1.addTerm(new Term(5, 2));
        p1.addTerm(new Term(3, 1));

        // Create p2: -5x^2 - 3x
        p2.addTerm(new Term(-5, 2));
        p2.addTerm(new Term(-3, 1));

        // Add polynomials
        Polynomial result = Driver.addPolynomials(p1, p2);

        // Expected: 0 (empty polynomial)
        assertNotNull("Result should not be null", result);
        assertEquals("Result should have 0 terms", 0, result.getNumTerms());
    }

    /**
     * Test case: Verify that original polynomials are not modified by addition.
     */
    @Test
    public void testAddPolynomials_OriginalPolynomialsUnchanged() {
        Polynomial p1 = new Polynomial();
        Polynomial p2 = new Polynomial();

        // Create p1: 5x^2
        p1.addTerm(new Term(5, 2));

        // Create p2: 3x^2
        p2.addTerm(new Term(3, 2));

        // Store original values
        int p1OriginalCoeff = p1.getTerm(0).getCoefficient();
        int p2OriginalCoeff = p2.getTerm(0).getCoefficient();

        // Add polynomials
        Polynomial result = Driver.addPolynomials(p1, p2);

        // Verify original polynomials are unchanged
        assertEquals("First polynomial should not be modified", p1OriginalCoeff, p1.getTerm(0).getCoefficient());
        assertEquals("Second polynomial should not be modified", p2OriginalCoeff, p2.getTerm(0).getCoefficient());
    }

    /**
     * Test case: Adding null polynomial should throw exception.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testAddPolynomials_NullFirstPolynomial() {
        Polynomial p2 = new Polynomial();
        p2.addTerm(new Term(5, 2));

        // This should throw IllegalArgumentException
        Driver.addPolynomials(null, p2);
    }

    /**
     * Test case: Adding to null polynomial should throw exception.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testAddPolynomials_NullSecondPolynomial() {
        Polynomial p1 = new Polynomial();
        p1.addTerm(new Term(5, 2));

        // This should throw IllegalArgumentException
        Driver.addPolynomials(p1, null);
    }

    /**
     * Test case: Adding complex polynomials with many terms.
     * Example: (7x^4 + 5x^3 - 2x + 8) + (3x^4 + 2x^2 + x - 3)
     *          = 10x^4 + 5x^3 + 2x^2 - x + 5
     */
    @Test
    public void testAddPolynomials_ComplexPolynomials() {
        Polynomial p1 = new Polynomial();
        Polynomial p2 = new Polynomial();

        // Create p1: 7x^4 + 5x^3 - 2x + 8
        p1.addTerm(new Term(7, 4));
        p1.addTerm(new Term(5, 3));
        p1.addTerm(new Term(-2, 1));
        p1.addTerm(new Term(8, 0));

        // Create p2: 3x^4 + 2x^2 + x - 3
        p2.addTerm(new Term(3, 4));
        p2.addTerm(new Term(2, 2));
        p2.addTerm(new Term(1, 1));
        p2.addTerm(new Term(-3, 0));

        // Add polynomials
        Polynomial result = Driver.addPolynomials(p1, p2);

        // Expected: 10x^4 + 5x^3 + 2x^2 - x + 5
        assertNotNull("Result should not be null", result);
        assertEquals("Result should have 5 terms", 5, result.getNumTerms());

        assertEquals("Result[0] should be 10x^4", 10, result.getTerm(0).getCoefficient());
        assertEquals("Result[1] should be 5x^3", 5, result.getTerm(1).getCoefficient());
        assertEquals("Result[2] should be 2x^2", 2, result.getTerm(2).getCoefficient());
        assertEquals("Result[3] should be -x", -1, result.getTerm(3).getCoefficient());
        assertEquals("Result[4] should be 5", 5, result.getTerm(4).getCoefficient());
    }
}

