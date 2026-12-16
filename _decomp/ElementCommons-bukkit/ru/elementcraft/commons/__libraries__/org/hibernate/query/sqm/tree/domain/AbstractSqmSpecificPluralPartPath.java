// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;

public abstract class AbstractSqmSpecificPluralPartPath<T> extends AbstractSqmPath<T> implements SqmPath<T>
{
    private final SqmPath<?> pluralDomainPath;
    private final PluralPersistentAttribute<?, ?, ?> pluralAttribute;
    
    public AbstractSqmSpecificPluralPartPath(final NavigablePath navigablePath, final SqmPath<?> pluralDomainPath, final PluralPersistentAttribute<?, ?, ?> referencedAttribute, final SqmPathSource<T> pathSource) {
        super(navigablePath, pathSource, pluralDomainPath, pluralDomainPath.nodeBuilder());
        this.pluralDomainPath = pluralDomainPath;
        this.pluralAttribute = referencedAttribute;
    }
    
    public SqmPath<?> getPluralDomainPath() {
        return this.pluralDomainPath;
    }
    
    public PluralPersistentAttribute<?, ?, ?> getPluralAttribute() {
        return this.pluralAttribute;
    }
    
    @Override
    public SqmPath<?> getLhs() {
        return this.pluralDomainPath;
    }
    
    @Override
    public <S extends T> SqmTreatedPath<T, S> treatAs(final Class<S> treatJavaType) throws PathException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <S extends T> SqmTreatedPath<T, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        return null;
    }
}
