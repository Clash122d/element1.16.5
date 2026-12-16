// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.intervaltree;

public class DoubleInterval<S> extends Interval<Double, S>
{
    private static final int OFFSET = 1000;
    
    public DoubleInterval(final S value) {
        super(value);
    }
    
    public DoubleInterval(final Double start, final Double end, final S value, final Bounded type) {
        super(0.0 + start, 0.0 + end, value, type);
    }
    
    public DoubleInterval(final Double se, final S value, final Unbounded type) {
        super(0.0 + se, value, type);
    }
    
    @Override
    protected Interval<Double, S> create(final S value) {
        return new DoubleInterval(value);
    }
    
    @Override
    public boolean isEmpty() {
        if (this.getStart() != null && this.getStart().isNaN()) {
            return true;
        }
        if (this.getEnd() != null && this.getEnd().isNaN()) {
            return true;
        }
        if (this.getStart() != null && this.getEnd() != null) {
            if (this.getStart() == Double.POSITIVE_INFINITY && this.getEnd() == Double.POSITIVE_INFINITY) {
                return true;
            }
            if (this.getStart() == Double.NEGATIVE_INFINITY && this.getEnd() == Double.NEGATIVE_INFINITY) {
                return true;
            }
        }
        return super.isEmpty();
    }
    
    @Override
    public Double getMidpoint() {
        if (this.isEmpty()) {
            return null;
        }
        if (this.getStart() == null && this.getEnd() == null) {
            return 0.0;
        }
        if (this.getStart() == null) {
            return this.getEnd() - 1000.0;
        }
        if (this.getEnd() == null) {
            return this.getStart() + 1000.0;
        }
        if (this.getStart() == Double.NEGATIVE_INFINITY && this.getEnd() == Double.POSITIVE_INFINITY) {
            return 0.0;
        }
        if (this.getStart() == Double.NEGATIVE_INFINITY) {
            return this.getEnd() - 1000.0;
        }
        if (this.getEnd() == Double.POSITIVE_INFINITY) {
            return this.getStart() + 1000.0;
        }
        return this.getStart() + (this.getEnd() - this.getStart()) / 2.0;
    }
}
