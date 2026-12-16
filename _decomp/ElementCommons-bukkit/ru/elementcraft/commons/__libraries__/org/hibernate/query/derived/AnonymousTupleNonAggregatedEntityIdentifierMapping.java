// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.derived;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.IdClassEmbeddable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.VirtualIdEmbeddable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.IdentifierValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;

@Incubating
public class AnonymousTupleNonAggregatedEntityIdentifierMapping extends AnonymousTupleEmbeddableValuedModelPart implements NonAggregatedIdentifierMapping
{
    private final NonAggregatedIdentifierMapping delegate;
    
    public AnonymousTupleNonAggregatedEntityIdentifierMapping(final SqmExpressible<?> sqmExpressible, final List<SqlSelection> sqlSelections, final int selectionIndex, final String selectionExpression, final Set<String> compatibleTableExpressions, final Set<Attribute<?, ?>> attributes, final DomainType<?> domainType, final String componentName, final NonAggregatedIdentifierMapping delegate) {
        super(sqmExpressible, sqlSelections, selectionIndex, selectionExpression, compatibleTableExpressions, attributes, domainType, componentName, delegate, -1);
        this.delegate = delegate;
    }
    
    @Override
    public EntityIdentifierMapping.Nature getNature() {
        return EntityIdentifierMapping.Nature.VIRTUAL;
    }
    
    @Override
    public String getAttributeName() {
        return null;
    }
    
    @Override
    public IdentifierValue getUnsavedStrategy() {
        return this.delegate.getUnsavedStrategy();
    }
    
    @Override
    public Object getIdentifier(final Object entity) {
        return this.delegate.getIdentifier(entity);
    }
    
    @Override
    public Object getIdentifier(final Object entity, final MergeContext mergeContext) {
        return this.delegate.getIdentifier(entity, mergeContext);
    }
    
    @Override
    public void setIdentifier(final Object entity, final Object id, final SharedSessionContractImplementor session) {
        this.delegate.setIdentifier(entity, id, session);
    }
    
    @Override
    public Object instantiate() {
        return this.delegate.instantiate();
    }
    
    @Override
    public boolean hasContainingClass() {
        return true;
    }
    
    @Override
    public EmbeddableMappingType getMappedIdEmbeddableTypeDescriptor() {
        return this;
    }
    
    @Override
    public EmbeddableMappingType getMappedType() {
        return this;
    }
    
    @Override
    public EmbeddableMappingType getPartMappingType() {
        return this;
    }
    
    @Override
    public VirtualIdEmbeddable getVirtualIdEmbeddable() {
        return this.delegate.getVirtualIdEmbeddable();
    }
    
    @Override
    public IdClassEmbeddable getIdClassEmbeddable() {
        return this.delegate.getIdClassEmbeddable();
    }
    
    @Override
    public IdentifierValueMapper getIdentifierValueMapper() {
        return this.delegate.getIdentifierValueMapper();
    }
    
    @Override
    public FetchStyle getStyle() {
        return FetchStyle.JOIN;
    }
    
    @Override
    public FetchTiming getTiming() {
        return FetchTiming.IMMEDIATE;
    }
    
    @Override
    public boolean areEqual(final Object one, final Object other, final SharedSessionContractImplementor session) {
        return this.delegate.areEqual(one, other, session);
    }
}
