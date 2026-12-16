// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SchemaFilterProvider
{
    SchemaFilter getCreateFilter();
    
    SchemaFilter getDropFilter();
    
    SchemaFilter getTruncatorFilter();
    
    SchemaFilter getMigrateFilter();
    
    SchemaFilter getValidateFilter();
}
