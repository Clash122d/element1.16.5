// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

public class GenericKeyedObjectPoolConfig<T> extends BaseObjectPoolConfig<T>
{
    public static final int DEFAULT_MAX_TOTAL_PER_KEY = 8;
    public static final int DEFAULT_MAX_TOTAL = -1;
    public static final int DEFAULT_MIN_IDLE_PER_KEY = 0;
    public static final int DEFAULT_MAX_IDLE_PER_KEY = 8;
    private int minIdlePerKey;
    private int maxIdlePerKey;
    private int maxTotalPerKey;
    private int maxTotal;
    
    public GenericKeyedObjectPoolConfig() {
        this.minIdlePerKey = 0;
        this.maxIdlePerKey = 8;
        this.maxTotalPerKey = 8;
        this.maxTotal = -1;
    }
    
    public GenericKeyedObjectPoolConfig<T> clone() {
        try {
            return (GenericKeyedObjectPoolConfig)super.clone();
        }
        catch (final CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
    
    public int getMaxIdlePerKey() {
        return this.maxIdlePerKey;
    }
    
    public int getMaxTotal() {
        return this.maxTotal;
    }
    
    public int getMaxTotalPerKey() {
        return this.maxTotalPerKey;
    }
    
    public int getMinIdlePerKey() {
        return this.minIdlePerKey;
    }
    
    public void setMaxIdlePerKey(final int maxIdlePerKey) {
        this.maxIdlePerKey = maxIdlePerKey;
    }
    
    public void setMaxTotal(final int maxTotal) {
        this.maxTotal = maxTotal;
    }
    
    public void setMaxTotalPerKey(final int maxTotalPerKey) {
        this.maxTotalPerKey = maxTotalPerKey;
    }
    
    public void setMinIdlePerKey(final int minIdlePerKey) {
        this.minIdlePerKey = minIdlePerKey;
    }
    
    @Override
    protected void toStringAppendFields(final StringBuilder builder) {
        super.toStringAppendFields(builder);
        builder.append(", minIdlePerKey=");
        builder.append(this.minIdlePerKey);
        builder.append(", maxIdlePerKey=");
        builder.append(this.maxIdlePerKey);
        builder.append(", maxTotalPerKey=");
        builder.append(this.maxTotalPerKey);
        builder.append(", maxTotal=");
        builder.append(this.maxTotal);
    }
}
