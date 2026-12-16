// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;

public class FromClauseAccessImpl implements FromClauseAccess
{
    private Map<String, TableGroup> tableGroupBySqlAlias;
    private Map<NavigablePath, TableGroup> tableGroupByPath;
    
    public TableGroup getByAlias(final String alias) {
        final TableGroup byAlias = this.findByAlias(alias);
        if (byAlias == null) {
            throw new IllegalArgumentException("Could not resolve TableGroup by alias [" + alias);
        }
        return byAlias;
    }
    
    public TableGroup findByAlias(final String alias) {
        if (this.tableGroupBySqlAlias != null) {
            return this.tableGroupBySqlAlias.get(alias);
        }
        return null;
    }
    
    @Override
    public TableGroup findTableGroupOnCurrentFromClause(final NavigablePath navigablePath) {
        return null;
    }
    
    @Override
    public TableGroup findTableGroup(final NavigablePath navigablePath) {
        if (this.tableGroupByPath != null) {
            final TableGroup tableGroup = this.tableGroupByPath.get(navigablePath);
            return tableGroup;
        }
        return null;
    }
    
    @Override
    public void registerTableGroup(final NavigablePath navigablePath, final TableGroup tableGroup) {
        if (this.tableGroupByPath == null) {
            this.tableGroupByPath = new HashMap<NavigablePath, TableGroup>();
        }
        this.tableGroupByPath.put(navigablePath, tableGroup);
        if (tableGroup.getGroupAlias() != null) {
            if (this.tableGroupBySqlAlias == null) {
                this.tableGroupBySqlAlias = new HashMap<String, TableGroup>();
            }
            this.tableGroupBySqlAlias.put(tableGroup.getGroupAlias(), tableGroup);
        }
    }
}
