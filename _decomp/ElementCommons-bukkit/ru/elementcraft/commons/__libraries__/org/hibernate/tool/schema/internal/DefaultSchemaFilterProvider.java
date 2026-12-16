// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaFilter;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaFilterProvider;

public class DefaultSchemaFilterProvider implements SchemaFilterProvider
{
    public static final DefaultSchemaFilterProvider INSTANCE;
    
    @Override
    public SchemaFilter getCreateFilter() {
        return DefaultSchemaFilter.INSTANCE;
    }
    
    @Override
    public SchemaFilter getDropFilter() {
        return DefaultSchemaFilter.INSTANCE;
    }
    
    @Override
    public SchemaFilter getMigrateFilter() {
        return DefaultSchemaFilter.INSTANCE;
    }
    
    @Override
    public SchemaFilter getValidateFilter() {
        return DefaultSchemaFilter.INSTANCE;
    }
    
    @Override
    public SchemaFilter getTruncatorFilter() {
        return DefaultSchemaFilter.INSTANCE;
    }
    
    static {
        INSTANCE = new DefaultSchemaFilterProvider();
    }
}
