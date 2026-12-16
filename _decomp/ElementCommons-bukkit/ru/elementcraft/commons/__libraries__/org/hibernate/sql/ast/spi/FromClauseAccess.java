// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlTreeCreationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public interface FromClauseAccess
{
    TableGroup findTableGroupOnCurrentFromClause(final NavigablePath p0);
    
    TableGroup findTableGroup(final NavigablePath p0);
    
    default TableGroup findTableGroupForGetOrCreate(final NavigablePath navigablePath) {
        return this.findTableGroup(navigablePath);
    }
    
    default TableGroup getTableGroup(final NavigablePath navigablePath) throws SqlTreeCreationException {
        final TableGroup tableGroup = this.findTableGroup(navigablePath);
        if (tableGroup == null) {
            throw new SqlTreeCreationException("Could not locate TableGroup - " + navigablePath);
        }
        return tableGroup;
    }
    
    void registerTableGroup(final NavigablePath p0, final TableGroup p1);
    
    default TableGroup resolveTableGroup(final NavigablePath navigablePath, final Function<NavigablePath, TableGroup> creator) {
        TableGroup tableGroup = this.findTableGroupForGetOrCreate(navigablePath);
        if (tableGroup == null) {
            tableGroup = creator.apply(navigablePath);
            this.registerTableGroup(navigablePath, tableGroup);
        }
        return tableGroup;
    }
}
