// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;

public class DynamicFilterAliasGenerator implements FilterAliasGenerator
{
    private final String[] tables;
    private final String rootAlias;
    
    public DynamicFilterAliasGenerator(final String[] tables, final String rootAlias) {
        this.tables = tables;
        this.rootAlias = rootAlias;
    }
    
    @Override
    public String getAlias(final String table) {
        if (table == null) {
            return this.rootAlias;
        }
        return AbstractEntityPersister.generateTableAlias(this.rootAlias, AbstractEntityPersister.getTableId(table, this.tables));
    }
}
