// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SimpleFromClauseAccessImpl;

public class FromClauseIndex extends SimpleFromClauseAccessImpl
{
    private static final Logger log;
    private final Map<String, TableGroup> tableGroupByAliasXref;
    private Map<String, SqmAttributeJoin> fetchesByPath;
    
    public FromClauseIndex(final FromClauseIndex parent) {
        super(parent);
        this.tableGroupByAliasXref = new HashMap<String, TableGroup>();
    }
    
    public TableGroup findTableGroup(final String alias) {
        return this.tableGroupByAliasXref.get(alias);
    }
    
    public void register(final SqmPath<?> sqmPath, final TableGroup tableGroup) {
        this.register(sqmPath, tableGroup, null);
    }
    
    public void register(final SqmPath<?> sqmPath, final TableGroup tableGroup, final NavigablePath identifierForTableGroup) {
        this.registerTableGroup(sqmPath.getNavigablePath(), tableGroup);
        if (identifierForTableGroup != null) {
            this.registerTableGroup(identifierForTableGroup, tableGroup);
        }
        if (sqmPath.getExplicitAlias() != null) {
            final TableGroup previousAliasReg = this.tableGroupByAliasXref.put(sqmPath.getExplicitAlias(), tableGroup);
            if (previousAliasReg != null && FromClauseIndex.log.isDebugEnabled()) {
                FromClauseIndex.log.debugf("Encountered previous TableGroup registration [%s] for alias : %s", previousAliasReg, sqmPath.getExplicitAlias());
            }
        }
        if (sqmPath instanceof SqmAttributeJoin) {
            final SqmAttributeJoin sqmJoin = (SqmAttributeJoin)sqmPath;
            if (sqmJoin.isFetched()) {
                this.registerJoinFetch(sqmJoin, identifierForTableGroup);
            }
        }
    }
    
    private void registerJoinFetch(final SqmAttributeJoin sqmJoin, final NavigablePath identifierForTableGroup) {
        if (this.fetchesByPath == null) {
            this.fetchesByPath = new HashMap<String, SqmAttributeJoin>();
        }
        if (identifierForTableGroup != null) {
            this.fetchesByPath.put(identifierForTableGroup.getIdentifierForTableGroup(), sqmJoin);
        }
        else {
            final NavigablePath navigablePath = sqmJoin.getNavigablePath();
            this.fetchesByPath.put(navigablePath.getIdentifierForTableGroup(), sqmJoin);
        }
    }
    
    public boolean isResolved(final SqmFrom fromElement) {
        return this.tableGroupMap.containsKey(fromElement.getNavigablePath()) || (this.parent != null && ((FromClauseIndex)this.parent).isResolved(fromElement));
    }
    
    public SqmAttributeJoin findFetchedJoinByPath(final NavigablePath path) {
        return (this.fetchesByPath == null) ? null : this.fetchesByPath.get(path.getIdentifierForTableGroup());
    }
    
    static {
        log = Logger.getLogger(FromClauseIndex.class);
    }
}
