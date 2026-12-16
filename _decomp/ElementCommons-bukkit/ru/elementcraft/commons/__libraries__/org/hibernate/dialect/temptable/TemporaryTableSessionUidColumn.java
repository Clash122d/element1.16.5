// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;

public class TemporaryTableSessionUidColumn extends TemporaryTableColumn
{
    public TemporaryTableSessionUidColumn(final TemporaryTable containingTable, final JdbcMapping jdbcMapping, final String sqlTypeName, final Size size) {
        super(containingTable, "hib_sess_id", jdbcMapping, sqlTypeName, size, false, true);
    }
}
