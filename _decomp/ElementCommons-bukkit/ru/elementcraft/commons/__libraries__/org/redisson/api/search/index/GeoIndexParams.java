// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

public final class GeoIndexParams implements GeoIndex
{
    private SortMode sortMode;
    private boolean noIndex;
    private String fieldName;
    private String as;
    private boolean indexMissing;
    
    GeoIndexParams(final String name) {
        this.fieldName = name;
    }
    
    @Override
    public GeoIndexParams as(final String as) {
        this.as = as;
        return this;
    }
    
    @Override
    public GeoIndexParams sortMode(final SortMode sortMode) {
        this.sortMode = sortMode;
        return this;
    }
    
    @Override
    public GeoIndexParams noIndex() {
        this.noIndex = true;
        return this;
    }
    
    @Override
    public GeoIndexParams indexMissing() {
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
