// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmMapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SimpleDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmMappingModelHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.MetadataContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.MapPersistentAttribute;
import java.util.Map;

public class MapAttributeImpl<X, K, V> extends AbstractPluralAttribute<X, Map<K, V>, V> implements MapPersistentAttribute<X, K, V>
{
    private final SqmPathSource<K> keyPathSource;
    
    public MapAttributeImpl(final PluralAttributeBuilder<X, Map<K, V>, V, K> xceBuilder, final MetadataContext metadataContext) {
        super(xceBuilder, metadataContext);
        this.keyPathSource = SqmMappingModelHelper.resolveSqmKeyPathSource(xceBuilder.getListIndexOrMapKeyType(), Bindable.BindableType.PLURAL_ATTRIBUTE, xceBuilder.isGeneric());
    }
    
    @Override
    public PluralAttribute.CollectionType getCollectionType() {
        return PluralAttribute.CollectionType.MAP;
    }
    
    @Override
    public Class<K> getKeyJavaType() {
        return this.keyPathSource.getBindableJavaType();
    }
    
    @Override
    public SqmPathSource<K> getKeyPathSource() {
        return this.keyPathSource;
    }
    
    @Override
    public SqmPathSource<K> getIndexPathSource() {
        return this.getKeyPathSource();
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        final CollectionPart.Nature nature = CollectionPart.Nature.fromNameExact(name);
        if (nature != null) {
            switch (nature) {
                case INDEX: {
                    return this.keyPathSource;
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
                    return this.keyPathSource;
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
        return (pathName.equals(this.getElementPathSource().getPathName()) || pathName.equals(this.keyPathSource.getPathName())) ? null : this.getElementPathSource();
    }
    
    @Override
    public SimpleDomainType<K> getKeyType() {
        return (SimpleDomainType)this.keyPathSource.getSqmPathType();
    }
    
    @Override
    public SimpleDomainType<K> getKeyGraphType() {
        return this.getKeyType();
    }
    
    @Override
    public SqmAttributeJoin<X, V> createSqmJoin(final SqmFrom<?, X> lhs, final SqmJoinType joinType, final String alias, final boolean fetched, final SqmCreationState creationState) {
        return (SqmAttributeJoin<X, V>)new SqmMapJoin((SqmFrom<?, Object>)lhs, (MapPersistentAttribute<Object, Object, Object>)this, alias, joinType, fetched, creationState.getCreationContext().getNodeBuilder());
    }
}
