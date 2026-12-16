// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Sequence;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaFilter;

public class DefaultSchemaFilter implements SchemaFilter
{
    public static final DefaultSchemaFilter INSTANCE;
    
    @Override
    public boolean includeNamespace(final Namespace namespace) {
        return true;
    }
    
    @Override
    public boolean includeTable(final Table table) {
        return true;
    }
    
    @Override
    public boolean includeSequence(final Sequence sequence) {
        return true;
    }
    
    static {
        INSTANCE = new DefaultSchemaFilter();
    }
}
