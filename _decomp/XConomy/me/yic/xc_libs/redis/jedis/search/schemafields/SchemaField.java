// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.schemafields;

import me.yic.xc_libs.redis.jedis.search.FieldName;
import me.yic.xc_libs.redis.jedis.params.IParams;

public abstract class SchemaField implements IParams
{
    protected final FieldName fieldName;
    
    public SchemaField(final String fieldName) {
        this.fieldName = new FieldName(fieldName);
    }
    
    public SchemaField(final FieldName fieldName) {
        this.fieldName = fieldName;
    }
    
    public SchemaField as(final String attribute) {
        this.fieldName.as(attribute);
        return this;
    }
}
