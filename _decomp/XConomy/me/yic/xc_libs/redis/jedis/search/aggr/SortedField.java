// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.aggr;

public class SortedField
{
    private final String fieldName;
    private final SortOrder sortOrder;
    
    public SortedField(final String fieldName, final SortOrder order) {
        this.fieldName = fieldName;
        this.sortOrder = order;
    }
    
    public final String getOrder() {
        return this.sortOrder.toString();
    }
    
    public final String getField() {
        return this.fieldName;
    }
    
    public static SortedField asc(final String field) {
        return new SortedField(field, SortOrder.ASC);
    }
    
    public static SortedField desc(final String field) {
        return new SortedField(field, SortOrder.DESC);
    }
    
    public enum SortOrder
    {
        ASC, 
        DESC;
    }
}
