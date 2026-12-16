// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.schemafields;

import me.yic.xc_libs.redis.jedis.search.SearchProtocol;
import me.yic.xc_libs.redis.jedis.params.IParams;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.search.FieldName;

public class NumericField extends SchemaField
{
    private boolean sortable;
    private boolean noIndex;
    
    public NumericField(final String fieldName) {
        super(fieldName);
    }
    
    public NumericField(final FieldName fieldName) {
        super(fieldName);
    }
    
    public static NumericField of(final String fieldName) {
        return new NumericField(fieldName);
    }
    
    public static NumericField of(final FieldName fieldName) {
        return new NumericField(fieldName);
    }
    
    @Override
    public NumericField as(final String attribute) {
        super.as(attribute);
        return this;
    }
    
    public NumericField sortable() {
        this.sortable = true;
        return this;
    }
    
    public NumericField noIndex() {
        this.noIndex = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        args.addParams(this.fieldName);
        args.add(SearchProtocol.SearchKeyword.NUMERIC);
        if (this.sortable) {
            args.add(SearchProtocol.SearchKeyword.SORTABLE);
        }
        if (this.noIndex) {
            args.add(SearchProtocol.SearchKeyword.NOINDEX);
        }
    }
}
