// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.analysis.solvers;

import ia.sh.org.apache.commons.math3.exception.MaxCountExceededException;
import ia.sh.org.apache.commons.math3.exception.TooManyEvaluationsException;
import ia.sh.org.apache.commons.math3.util.MathUtils;
import ia.sh.org.apache.commons.math3.util.IntegerSequence$Incrementor;
import ia.sh.org.apache.commons.math3.analysis.UnivariateFunction;

public abstract class BaseAbstractUnivariateSolver<FUNC extends UnivariateFunction> implements BaseUnivariateSolver<FUNC>
{
    private static final double DEFAULT_RELATIVE_ACCURACY = 1.0E-14;
    private static final double DEFAULT_FUNCTION_VALUE_ACCURACY = 1.0E-15;
    private final double functionValueAccuracy;
    private final double absoluteAccuracy;
    private final double relativeAccuracy;
    private IntegerSequence$Incrementor evaluations;
    private double searchMin;
    private double searchMax;
    private double searchStart;
    private FUNC function;
    
    protected BaseAbstractUnivariateSolver(final double n) {
        this(1.0E-14, n, 1.0E-15);
    }
    
    protected BaseAbstractUnivariateSolver(final double n, final double n2) {
        this(n, n2, 1.0E-15);
    }
    
    protected BaseAbstractUnivariateSolver(final double relativeAccuracy, final double absoluteAccuracy, final double functionValueAccuracy) {
        this.absoluteAccuracy = absoluteAccuracy;
        this.relativeAccuracy = relativeAccuracy;
        this.functionValueAccuracy = functionValueAccuracy;
        this.evaluations = IntegerSequence$Incrementor.create();
    }
    
    public int getMaxEvaluations() {
        return this.evaluations.getMaximalCount();
    }
    
    public int getEvaluations() {
        return this.evaluations.getCount();
    }
    
    public double getMin() {
        return this.searchMin;
    }
    
    public double getMax() {
        return this.searchMax;
    }
    
    public double getStartValue() {
        return this.searchStart;
    }
    
    public double getAbsoluteAccuracy() {
        return this.absoluteAccuracy;
    }
    
    public double getRelativeAccuracy() {
        return this.relativeAccuracy;
    }
    
    public double getFunctionValueAccuracy() {
        return this.functionValueAccuracy;
    }
    
    protected double computeObjectiveValue(final double n) {
        this.incrementEvaluationCount();
        return this.function.value(n);
    }
    
    protected void setup(final int n, final FUNC function, final double searchMin, final double searchMax, final double searchStart) {
        MathUtils.checkNotNull(function);
        this.searchMin = searchMin;
        this.searchMax = searchMax;
        this.searchStart = searchStart;
        this.function = function;
        this.evaluations = this.evaluations.withMaximalCount(n).withStart(0);
    }
    
    public double solve(final int n, final FUNC func, final double n2, final double n3, final double n4) {
        this.setup(n, func, n2, n3, n4);
        return this.doSolve();
    }
    
    public double solve(final int n, final FUNC func, final double n2, final double n3) {
        return this.solve(n, func, n2, n3, n2 + 0.5 * (n3 - n2));
    }
    
    public double solve(final int n, final FUNC func, final double n2) {
        return this.solve(n, func, Double.NaN, Double.NaN, n2);
    }
    
    protected abstract double doSolve();
    
    protected boolean isBracketing(final double n, final double n2) {
        return UnivariateSolverUtils.isBracketing(this.function, n, n2);
    }
    
    protected boolean isSequence(final double n, final double n2, final double n3) {
        return UnivariateSolverUtils.isSequence(n, n2, n3);
    }
    
    protected void verifyInterval(final double n, final double n2) {
        UnivariateSolverUtils.verifyInterval(n, n2);
    }
    
    protected void verifySequence(final double n, final double n2, final double n3) {
        UnivariateSolverUtils.verifySequence(n, n2, n3);
    }
    
    protected void verifyBracketing(final double n, final double n2) {
        UnivariateSolverUtils.verifyBracketing(this.function, n, n2);
    }
    
    protected void incrementEvaluationCount() {
        try {
            this.evaluations.increment();
        }
        catch (final MaxCountExceededException ex) {
            throw new TooManyEvaluationsException(ex.getMax());
        }
    }
}
