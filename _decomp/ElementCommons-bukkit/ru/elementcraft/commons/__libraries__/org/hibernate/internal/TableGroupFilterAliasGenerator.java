// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;

public class TableGroupFilterAliasGenerator implements FilterAliasGenerator
{
    private final String defaultTable;
    private final TableGroup tableGroup;
    
    public TableGroupFilterAliasGenerator(final String defaultTable, final TableGroup tableGroup) {
        this.defaultTable = defaultTable;
        this.tableGroup = tableGroup;
    }
    
    @Override
    public String getAlias(String table) {
        if (table == null) {
            table = this.defaultTable;
        }
        final TableReference tableReference = this.tableGroup.getTableReference(null, table, true);
        return (tableReference == null) ? null : tableReference.getIdentificationVariable();
    }
}
