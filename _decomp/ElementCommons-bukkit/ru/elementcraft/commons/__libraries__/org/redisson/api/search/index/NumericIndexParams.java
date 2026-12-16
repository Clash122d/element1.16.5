// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public final class NumericIndexParams implements NumericIndex
{
    private SortMode sortMode;
    private boolean noIndex;
    private final String fieldName;
    private String as;
    private boolean indexMissing;
    
    NumericIndexParams(final String name) {
        this.fieldName = name;
    }
    
    @Override
    public NumericIndexParams as(final String as) {
        this.as = as;
        return this;
    }
    
    @Override
    public NumericIndexParams sortMode(final SortMode sortMode) {
        this.sortMode = sortMode;
        return this;
    }
    
    @Override
    public NumericIndexParams noIndex() {
        this.noIndex = true;
        return this;
    }
    
    @Override
    public NumericIndexParams indexMissing() {
        this.indexMissing = true;
        return this;
    }
    
    public SortMode getSortMode() {
        return this.sortMode;
    }
    
    public boolean isNoIndex() {
        return this.noIndex;
    }
    
    public String getFieldName() {
        return this.fieldName;
    }
    
    public String getAs() {
        return this.as;
    }
    
    public boolean isIndexMissing() {
        return this.indexMissing;
    }
}
