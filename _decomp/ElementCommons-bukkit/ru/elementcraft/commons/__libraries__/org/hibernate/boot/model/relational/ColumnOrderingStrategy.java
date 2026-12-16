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
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ColumnOrderingStrategy
{
    List<Column> orderTableColumns(final Table p0, final Metadata p1);
    
    List<Column> orderConstraintColumns(final Constraint p0, final Metadata p1);
    
    List<Column> orderUserDefinedTypeColumns(final UserDefinedObjectType p0, final Metadata p1);
    
    void orderTemporaryTableColumns(final List<TemporaryTableColumn> p0, final Metadata p1);
}
