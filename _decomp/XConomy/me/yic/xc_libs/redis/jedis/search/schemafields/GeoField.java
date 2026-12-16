// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.schemafields;

import me.yic.xc_libs.redis.jedis.search.SearchProtocol;
import me.yic.xc_libs.redis.jedis.params.IParams;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.search.FieldName;

public class GeoField extends SchemaField
{
    public GeoField(final String fieldName) {
        super(fieldName);
    }
    
    public GeoField(final FieldName fieldName) {
        super(fieldName);
    }
    
    public static GeoField of(final String fieldName) {
        return new GeoField(fieldName);
    }
    
    public static GeoField of(final FieldName fieldName) {
        return new GeoField(fieldName);
    }
    
    @Override
    public GeoField as(final String attribute) {
        super.as(attribute);
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        args.addParams(this.fieldName);
        args.add(SearchProtocol.SearchKeyword.GEO);
    }
}
