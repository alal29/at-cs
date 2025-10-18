
import java.util.*;

public class Polynomial {
    private static class Term {
        int coef;
        int exp;
        Term(int c, int e){ coef=c; exp=e; }
        public String toString(){
            if (coef==0) return "";
            if (exp==0) return ""+coef;
            if (exp==1) return coef+"x";
            return coef+"x^"+exp;
        }
    }
    private ArrayList<Term> terms;
    public Polynomial(){
        terms = new ArrayList<>();
    }
    // add term and combine like terms
    public void addTerm(int coef, int exp){
        if (coef==0) return;
        for (Term t: terms){
            if (t.exp==exp){
                t.coef += coef;
                if (t.coef==0) terms.remove(t);
                sortTerms();
                return;
            }
        }
        terms.add(new Term(coef, exp));
        sortTerms();
    }
    private void sortTerms(){
        terms.sort((a,b)->b.exp - a.exp);
    }
    public Polynomial multiply(Polynomial other){
        Polynomial res = new Polynomial();
        for (Term a: this.terms){
            for (Term b: other.terms){
                res.addTerm(a.coef*b.coef, a.exp+b.exp);
            }
        }
        return res;
    }
    public Polynomial add(Polynomial other){
            Polynomial res = new Polynomial();
            for(Term a: this.terms){
                for(Term b: other.terms){
                    if(a.exp == b.exp){
                        res.addTerm(a.coef, a.exp);
                    }
                    else if (a.exp > b.exp){
                        res.addTerm(a.coef,a.exp);
                    }
                }
            }
        return res;

    }
    public Polynomial derivative(){
        Polynomial res = new Polynomial();
        for (Term t: terms){
            if (t.exp>0){
                res.addTerm(t.coef * t.exp, t.exp-1);
            } 
        }
        return res;
    }
    public String toString(){
        if (terms.isEmpty()) return "0";
        StringBuilder sb = new StringBuilder();
        boolean first=true;
        for (Term t: terms){
            if (!first && t.coef>0) sb.append("+");
            sb.append(t.toString());
            first=false;
        }
        return sb.toString();
    }
}
