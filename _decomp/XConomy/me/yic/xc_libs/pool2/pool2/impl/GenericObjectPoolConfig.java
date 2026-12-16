// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

public class GenericObjectPoolConfig<T> extends BaseObjectPoolConfig<T>
{
    public static final int DEFAULT_MAX_TOTAL = 8;
    public static final int DEFAULT_MAX_IDLE = 8;
    public static final int DEFAULT_MIN_IDLE = 0;
    private int maxTotal;
    private int maxIdle;
    private int minIdle;
    
    public GenericObjectPoolConfig() {
        this.maxTotal = 8;
        this.maxIdle = 8;
        this.minIdle = 0;
    }
    
    public GenericObjectPoolConfig<T> clone() {
        try {
            return (GenericObjectPoolConfig)super.clone();
        }
        catch (final CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
    
    public int getMaxIdle() {
        return this.maxIdle;
    }
    
    public int getMaxTotal() {
        return this.maxTotal;
    }
    
    public int getMinIdle() {
        return this.minIdle;
    }
    
    public void setMaxIdle(final int maxIdle) {
        this.maxIdle = maxIdle;
    }
    
    public void setMaxTotal(final int maxTotal) {
        this.maxTotal = maxTotal;
    }
    
    public void setMinIdle(final int minIdle) {
        this.minIdle = minIdle;
    }
    
    @Override
    protected void toStringAppendFields(final StringBuilder builder) {
        super.toStringAppendFields(builder);
        builder.append(", maxTotal=");
        builder.append(this.maxTotal);
        builder.append(", maxIdle=");
        builder.append(this.maxIdle);
        builder.append(", minIdle=");
        builder.append(this.minIdle);
    }
}
