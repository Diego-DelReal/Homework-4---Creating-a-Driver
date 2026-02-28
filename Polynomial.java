package edu.miracosta.cs113;

import java.util.LinkedList;

public class Polynomial {
    private LinkedList<Term> terms;

    // default constructor
    public Polynomial() {
        this.terms = new LinkedList<>();
    }

    // copy constructor
    public Polynomial(Polynomial other) {
        this.terms = new LinkedList<>();
        for (Term term : other.terms) {
            this.terms.add((Term) term.clone());
        }
    }

    public int getNumTerms() {
        return terms.size();
    }

    public Term getTerm(int index) {
        return terms.get(index);
    }

    public void addTerm(Term t) {
        if (t == null || t.getCoefficient() == 0) {
            return;
        }

        // Check if a term with the same exponent already exists
        for (int i = 0; i < terms.size(); i++) {
            Term existing = terms.get(i);
            if (existing.getExponent() == t.getExponent()) {
                // Combine like terms
                int newCoeff = existing.getCoefficient() + t.getCoefficient();
                if (newCoeff == 0) {
                    // Remove term if coefficient becomes 0
                    terms.remove(i);
                } else {
                    existing.setCoefficient(newCoeff);
                }
                return;
            }
        }

        // No existing term with same exponent, add in sorted order (descending by exponent)
        Term termClone = (Term) t.clone();
        int insertIndex = 0;
        for (int i = 0; i < terms.size(); i++) {
            if (termClone.compareTo(terms.get(i)) > 0) {
                insertIndex = i;
                break;
            }
            insertIndex = i + 1;
        }
        terms.add(insertIndex, termClone);
    }

    public void add(Polynomial other) {
        if (other == null) {
            return;
        }

        for (Term term : other.terms) {
            this.addTerm((Term) term.clone());
        }
    }

    public void clear() {
        terms.clear();
    }

    @Override
    public String toString() {
        if (terms.isEmpty()) {
            return "0";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < terms.size(); i++) {
            String termStr = terms.get(i).toString();
            if (i == 0) {
                // Remove leading + for first term
                if (termStr.startsWith("+")) {
                    sb.append(termStr.substring(1));
                } else {
                    sb.append(termStr);
                }
            } else {
                sb.append(" ").append(termStr);
            }
        }
        return sb.toString();
    }
}
