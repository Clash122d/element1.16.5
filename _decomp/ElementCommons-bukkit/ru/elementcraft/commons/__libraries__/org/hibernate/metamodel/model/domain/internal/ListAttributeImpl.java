// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmMappingModelHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.MetadataContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ListPersistentAttribute;
import java.util.List;

public class ListAttributeImpl<X, E> extends AbstractPluralAttribute<X, List<E>, E> implements ListPersistentAttribute<X, E>
{
    private final SqmPathSource<Integer> indexPathSource;
    
    public ListAttributeImpl(final PluralAttributeBuilder<X, List<E>, E, ?> builder, final MetadataContext metadataContext) {
        super(builder, metadataContext);
        this.indexPathSource = SqmMappingModelHelper.resolveSqmKeyPathSource(builder.getListIndexOrMapKeyType(), Bindable.BindableType.PLURAL_ATTRIBUTE, false);
    }
    
    @Override
    public PluralAttribute.CollectionType getCollectionType() {
        return PluralAttribute.CollectionType.LIST;
    }
    
    @Override
    public SqmPathSource<Integer> getIndexPathSource() {
        return this.indexPathSource;
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        final CollectionPart.Nature nature = CollectionPart.Nature.fromNameExact(name);
        if (nature != null) {
            switch (nature) {
                case INDEX: {
                    return this.indexPathSource;
                }
                case ELEMENT: {
                    return this.getElementPathSource();
                }
            }
        }
        return this.getElementPathSource().findSubPathSource(name);
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name, final JpaMetamodelImplementor metamodel) {
        final CollectionPart.Nature nature = CollectionPart.Nature.fromNameExact(name);
        if (nature != null) {
            switch (nature) {
                case INDEX: {
                    return this.indexPathSource;
                }
                case ELEMENT: {
                    return this.getElementPathSource();
                }
            }
        }
        return this.getElementPathSource().findSubPathSource(name, metamodel);
    }
    
    @Override
    public SqmPathSource<?> getIntermediatePathSource(final SqmPathSource<?> pathSource) {
        final String pathName = pathSource.getPathName();
        return (pathName.equals(this.getElementPathSource().getPathName()) || pathName.equals(this.indexPathSource.getPathName())) ? null : this.getElementPathSource();
    }
    
    @Override
    public SqmAttributeJoin<X, E> createSqmJoin(final SqmFrom<?, X> lhs, final SqmJoinType joinType, final String alias, final boolean fetched, final SqmCreationState creationState) {
        return (SqmAttributeJoin<X, E>)new SqmListJoin((SqmFrom<?, Object>)lhs, (ListPersistentAttribute<Object, Object>)this, alias, joinType, fetched, creationState.getCreationContext().getNodeBuilder());
    }
}
