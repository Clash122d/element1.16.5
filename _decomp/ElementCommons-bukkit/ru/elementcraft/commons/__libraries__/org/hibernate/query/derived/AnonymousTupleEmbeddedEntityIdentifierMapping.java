// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.derived;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SingleAttributeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CompositeIdentifierMapping;

@Incubating
public class AnonymousTupleEmbeddedEntityIdentifierMapping extends AnonymousTupleEmbeddableValuedModelPart implements CompositeIdentifierMapping, SingleAttributeIdentifierMapping
{
    private final CompositeIdentifierMapping delegate;
    
    public AnonymousTupleEmbeddedEntityIdentifierMapping(final SqmExpressible<?> sqmExpressible, final List<SqlSelection> sqlSelections, final int selectionIndex, final String selectionExpression, final Set<String> compatibleTableExpressions, final Set<Attribute<?, ?>> attributes, final DomainType<?> domainType, final CompositeIdentifierMapping delegate) {
        super(sqmExpressible, sqlSelections, selectionIndex, selectionExpression, compatibleTableExpressions, attributes, domainType, delegate.getAttributeName(), delegate, -1);
        this.delegate = delegate;
    }
    
    @Override
    public EntityIdentifierMapping.Nature getNature() {
        return this.delegate.getNature();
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
    public PropertyAccess getPropertyAccess() {
        return ((SingleAttributeIdentifierMapping)this.delegate).getPropertyAccess();
    }
    
    @Override
    public EmbeddableMappingType getPartMappingType() {
        return this;
    }
    
    @Override
    public int compare(final Object value1, final Object value2) {
        return super.compare(value1, value2);
    }
    
    @Override
    public String getAttributeName() {
        return this.getPartName();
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
}
