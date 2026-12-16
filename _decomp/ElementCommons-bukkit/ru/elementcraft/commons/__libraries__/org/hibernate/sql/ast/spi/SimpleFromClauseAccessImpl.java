// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlTreeCreationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.CorrelatedTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.Map;

public class SimpleFromClauseAccessImpl implements FromClauseAccess
{
    protected final FromClauseAccess parent;
    protected final Map<NavigablePath, TableGroup> tableGroupMap;
    
    public SimpleFromClauseAccessImpl() {
        this(null);
    }
    
    public SimpleFromClauseAccessImpl(final FromClauseAccess parent) {
        this.tableGroupMap = new HashMap<NavigablePath, TableGroup>();
        this.parent = parent;
    }
    
    @Override
    public TableGroup findTableGroupOnCurrentFromClause(final NavigablePath navigablePath) {
        return this.tableGroupMap.get(navigablePath);
    }
    
    @Override
    public TableGroup findTableGroup(final NavigablePath navigablePath) {
        final TableGroup tableGroup = this.tableGroupMap.get(navigablePath);
        if (tableGroup != null || this.parent == null) {
            return tableGroup;
        }
        return this.parent.findTableGroup(navigablePath);
    }
    
    @Override
    public TableGroup findTableGroupForGetOrCreate(final NavigablePath navigablePath) {
        final TableGroup localTableGroup = this.tableGroupMap.get(navigablePath);
        if (localTableGroup != null || this.parent == null) {
            return localTableGroup;
        }
        final TableGroup tableGroup = this.parent.findTableGroup(navigablePath);
        if (tableGroup != null && navigablePath.getParent() != null) {
            final NavigableRole navigableRole = tableGroup.getModelPart().getNavigableRole();
            if (navigableRole.getParent() != null) {
                NavigableRole parentRole;
                NavigablePath parentPath;
                for (parentRole = navigableRole.getParent(), parentPath = navigablePath.getParent(); parentRole.getParent() != null; parentRole = parentRole.getParent(), parentPath = parentPath.getParent()) {}
                final TableGroup parentFound = this.parent.findTableGroup(parentPath);
                if (parentFound == null || this.getCorrelatedTableGroup(parentFound) == this.getCorrelatedTableGroup(this.tableGroupMap.get(parentPath))) {
                    return tableGroup;
                }
                return null;
            }
        }
        return tableGroup;
    }
    
    public TableGroup findTableGroupForGetOrCreate(final NavigablePath navigablePath, final boolean allowLeftJoins) {
        final TableGroup tableGroup = this.findTableGroupForGetOrCreate(navigablePath);
        if (!allowLeftJoins && tableGroup != null && navigablePath.getParent() != null && CollectionPart.Nature.fromNameExact(navigablePath.getLocalName()) == null) {
            final TableGroupJoin join = this.findTableGroup(navigablePath.getParent()).findTableGroupJoin(tableGroup);
            return (join != null && join.getJoinType() == SqlAstJoinType.LEFT) ? null : tableGroup;
        }
        return tableGroup;
    }
    
    private TableGroup getCorrelatedTableGroup(final TableGroup tableGroup) {
        if (tableGroup instanceof CorrelatedTableGroup) {
            return this.getCorrelatedTableGroup(((CorrelatedTableGroup)tableGroup).getCorrelatedTableGroup());
        }
        return tableGroup;
    }
    
    @Override
    public void registerTableGroup(final NavigablePath navigablePath, final TableGroup tableGroup) {
        final Logger logger = SqlTreeCreationLogger.LOGGER;
        final boolean debugEnabled = logger.isDebugEnabled();
        if (debugEnabled) {
            logger.debugf("Registration of TableGroup [%s] with identifierForTableGroup [%s] for NavigablePath [%s] ", tableGroup, tableGroup.getNavigablePath().getIdentifierForTableGroup(), navigablePath.getIdentifierForTableGroup());
        }
        final TableGroup previous = this.tableGroupMap.put(navigablePath, tableGroup);
        if (debugEnabled && previous != null) {
            logger.debugf("Registration of TableGroup [%s] for NavigablePath [%s] overrode previous registration : %s", tableGroup, navigablePath, previous);
        }
    }
}
