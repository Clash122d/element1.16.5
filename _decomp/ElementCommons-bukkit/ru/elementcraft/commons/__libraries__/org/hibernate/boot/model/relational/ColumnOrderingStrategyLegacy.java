// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UserDefinedObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Constraint;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;

public class ColumnOrderingStrategyLegacy implements ColumnOrderingStrategy
{
    public static final ColumnOrderingStrategyLegacy INSTANCE;
    
    @Override
    public List<Column> orderTableColumns(final Table table, final Metadata metadata) {
        return null;
    }
    
    @Override
    public List<Column> orderConstraintColumns(final Constraint constraint, final Metadata metadata) {
        return null;
    }
    
    @Override
    public List<Column> orderUserDefinedTypeColumns(final UserDefinedObjectType userDefinedType, final Metadata metadata) {
        return null;
    }
    
    @Override
    public void orderTemporaryTableColumns(final List<TemporaryTableColumn> temporaryTableColumns, final Metadata metadata) {
    }
    
    static {
        INSTANCE = new ColumnOrderingStrategyLegacy();
    }
}
