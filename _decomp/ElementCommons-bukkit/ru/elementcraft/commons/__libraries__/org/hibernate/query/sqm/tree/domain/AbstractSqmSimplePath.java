// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public abstract class AbstractSqmSimplePath<T> extends AbstractSqmPath<T> implements SqmSimplePath<T>
{
    public AbstractSqmSimplePath(final NavigablePath navigablePath, final SqmPathSource<T> referencedPathSource, final SqmPath<?> lhs, final NodeBuilder nodeBuilder) {
        this(navigablePath, referencedPathSource, lhs, null, nodeBuilder);
    }
    
    public AbstractSqmSimplePath(final NavigablePath navigablePath, final SqmPathSource<T> referencedPathSource, final SqmPath<?> lhs, final String explicitAlias, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedPathSource, lhs, nodeBuilder);
        this.setExplicitAlias(explicitAlias);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        if (this.getLhs() != null) {
            this.getLhs().appendHqlString(sb);
            sb.append('.');
        }
        sb.append(this.getReferencedPathSource().getPathName());
    }
    
    @Override
    public SqmPathSource<T> getNodeType() {
        return this.getReferencedPathSource();
    }
    
    @Override
    public SqmPathSource<T> getReferencedPathSource() {
        final SqmPathSource<T> pathSource = super.getNodeType();
        if (pathSource instanceof SingularPersistentAttribute) {
            return ((SingularPersistentAttribute)pathSource).getPathSource();
        }
        return pathSource;
    }
    
    @Override
    public SqmPathSource<T> getModel() {
        return super.getNodeType();
    }
}
