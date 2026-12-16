// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.OrderByFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityNameUse;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;

public interface SqlAstCreationState
{
    SqlAstCreationContext getCreationContext();
    
    SqlAstProcessingState getCurrentProcessingState();
    
    SqlExpressionResolver getSqlExpressionResolver();
    
    FromClauseAccess getFromClauseAccess();
    
    SqlAliasBaseGenerator getSqlAliasBaseGenerator();
    
    LoadQueryInfluencers getLoadQueryInfluencers();
    
    boolean applyOnlyLoadByKeyFilters();
    
    void registerLockMode(final String p0, final LockMode p1);
    
    @Internal
    default void registerEntityNameUsage(final TableGroup tableGroup, final EntityNameUse entityNameUse, final String hibernateEntityName) {
    }
    
    @Internal
    default boolean supportsEntityNameUsage() {
        return false;
    }
    
    @Internal
    default void applyOrdering(final TableGroup tableGroup, final OrderByFragment orderByFragment) {
    }
}
