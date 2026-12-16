// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmTreatedPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;

public interface DiscriminatorSqmPath<T> extends SqmPath<T>
{
    default void appendHqlString(final StringBuilder sb) {
        sb.append("type(");
        this.getLhs().appendHqlString(sb);
        sb.append(')');
    }
    
    default SqmPath<?> resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        throw new IllegalStateException("Discriminator cannot be de-referenced");
    }
    
    default SqmTreatedPath treatAs(final Class treatJavaType) throws PathException {
        throw new UnsupportedMappingException("Cannot apply TREAT operator to discriminator path");
    }
    
    default SqmTreatedPath treatAs(final EntityDomainType treatTarget) throws PathException {
        throw new UnsupportedMappingException("Cannot apply TREAT operator to discriminator path");
    }
}
