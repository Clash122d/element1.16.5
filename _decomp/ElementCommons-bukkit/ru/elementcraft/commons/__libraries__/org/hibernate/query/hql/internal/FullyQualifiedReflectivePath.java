// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.spi.DotIdentifierSequence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;

public class FullyQualifiedReflectivePath implements SemanticPathPart, FullyQualifiedReflectivePathSource
{
    private final FullyQualifiedReflectivePathSource pathSource;
    private final String localName;
    
    public FullyQualifiedReflectivePath(final FullyQualifiedReflectivePathSource pathSource, final String localName) {
        this.pathSource = pathSource;
        this.localName = localName;
    }
    
    @Override
    public FullyQualifiedReflectivePath resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        if (isTerminal) {
            return new FullyQualifiedReflectivePathTerminal(this, name, creationState);
        }
        return new FullyQualifiedReflectivePath(this, name);
    }
    
    @Override
    public SqmPath<?> resolveIndexedAccess(final SqmExpression<?> selector, final boolean isTerminal, final SqmCreationState creationState) {
        throw new UnsupportedOperationException("Fully qualified reflective paths cannot contain indexed access");
    }
    
    @Override
    public FullyQualifiedReflectivePathSource getParent() {
        return this.pathSource;
    }
    
    @Override
    public String getLocalName() {
        return this.localName;
    }
    
    @Override
    public String getFullPath() {
        return this.pathSource.getFullPath() + "." + this.localName;
    }
    
    @Override
    public FullyQualifiedReflectivePath append(final String subPathName) {
        return new FullyQualifiedReflectivePath(this, subPathName);
    }
}
