package edu.miracosta.cs113;

public class Term implements Comparable<Term>, Cloneable {
    private int coefficient;
    private int exponent;

    // default constructor
    public Term() {
        this.coefficient = 1;
        this.exponent = 1;
    }

    // full constructor
    public Term(int coefficient, int exponent) {
        this.coefficient = coefficient;
        this.exponent = exponent;
    }

    // copy constructor
    public Term(Term other) {
        this.coefficient = other.coefficient;
        this.exponent = other.exponent;
    }

    // string constructor
    public Term(String term) {
        // Parse string like "+5", "-3", "+x", "+6x", "+x^3", "-x^-2"
        term = term.trim();
        
        // Extract coefficient
        int caretIndex = term.indexOf('^');
        int xIndex = term.indexOf('x');
        
        if (xIndex == -1) {
            // No x, just a constant
            this.coefficient = Integer.parseInt(term);
            this.exponent = 0;
        } else {
            // Has x
            String coeffStr = term.substring(0, xIndex);
            if (coeffStr.isEmpty() || coeffStr.equals("+")) {
                this.coefficient = 1;
            } else if (coeffStr.equals("-")) {
                this.coefficient = -1;
            } else {
                this.coefficient = Integer.parseInt(coeffStr);
            }
            
            if (caretIndex == -1) {
                // No exponent specified, exponent is 1
                this.exponent = 1;
            } else {
                // Has exponent
                String expStr = term.substring(caretIndex + 1);
                this.exponent = Integer.parseInt(expStr);
            }
        }
    }

    public int getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(int coefficient) {
        this.coefficient = coefficient;
    }

    public int getExponent() {
        return exponent;
    }

    public void setExponent(int exponent) {
        this.exponent = exponent;
    }

    public void setAll(int coefficient, int exponent) {
        this.coefficient = coefficient;
        this.exponent = exponent;
    }

    @Override
    public String toString() {
        if (coefficient == 0) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        
        // Add sign and coefficient
        if (coefficient > 0) {
            sb.append("+").append(coefficient);
        } else {
            sb.append(coefficient);
        }
        
        // Add x and exponent if exponent > 0
        if (exponent > 0) {
            sb.append("x");
            if (exponent != 1) {
                sb.append("^").append(exponent);
            }
        } else if (exponent < 0) {
            sb.append("x^").append(exponent);
        }
        
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Term)) {
            return false;
        }
        Term other = (Term) obj;
        return this.coefficient == other.coefficient && this.exponent == other.exponent;
    }

    @Override
    public Object clone() {
        return new Term(this);
    }

    @Override
    public int compareTo(Term other) {
        // Compare by exponent in descending order
        return Integer.compare(other.exponent, this.exponent);
    }
}
