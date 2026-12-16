// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.query;

public final class NumericFilterParams implements NumericFilter, NumericFilterMax, QueryFilter
{
    private final String fieldName;
    private double max;
    private double min;
    private boolean minExclusive;
    private boolean maxExclusive;
    
    NumericFilterParams(final String fieldName) {
        this.fieldName = fieldName;
    }
    
    @Override
    public NumericFilterMax min(final double value) {
        this.min = value;
        return this;
    }
    
    @Override
    public NumericFilterMax minExclusive(final double value) {
        this.min = value;
        this.minExclusive = true;
        return this;
    }
    
    @Override
    public QueryFilter max(final double value) {
        this.max = value;
        return this;
    }
    
    @Override
    public QueryFilter maxExclusive(final double value) {
        this.max = value;
        this.maxExclusive = true;
        return this;
    }
    
    public String getFieldName() {
        return this.fieldName;
    }
    
    public double getMax() {
        return this.max;
    }
    
    public double getMin() {
        return this.min;
    }
    
    public boolean isMinExclusive() {
        return this.minExclusive;
    }
    
    public boolean isMaxExclusive() {
        return this.maxExclusive;
    }
}
