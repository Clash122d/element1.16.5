// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;

public class DomainPathPart implements SemanticPathPart
{
    private SqmPath<?> currentPath;
    
    public DomainPathPart(final SqmPath<?> basePath) {
        this.currentPath = basePath;
        assert this.currentPath != null;
    }
    
    SqmExpression<?> getSqmExpression() {
        return this.currentPath;
    }
    
    @Override
    public SemanticPathPart resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        HqlLogging.QUERY_LOGGER.tracef("Resolving DomainPathPart(%s) sub-part : %s", this.currentPath, name);
        this.currentPath = this.currentPath.resolvePathPart(name, isTerminal, creationState);
        if (isTerminal) {
            return this.currentPath;
        }
        return this;
    }
    
    @Override
    public SqmPath<?> resolveIndexedAccess(final SqmExpression<?> selector, final boolean isTerminal, final SqmCreationState creationState) {
        return this.currentPath.resolveIndexedAccess(selector, isTerminal, creationState);
    }
}
