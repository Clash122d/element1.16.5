// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.derived;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.IdentifierValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicEntityIdentifierMapping;

@Incubating
public class AnonymousTupleBasicEntityIdentifierMapping extends AnonymousTupleBasicValuedModelPart implements BasicEntityIdentifierMapping
{
    private final BasicEntityIdentifierMapping delegate;
    
    public AnonymousTupleBasicEntityIdentifierMapping(final MappingType declaringType, final String selectionExpression, final SqmExpressible<?> expressible, final JdbcMapping jdbcMapping, final BasicEntityIdentifierMapping delegate) {
        super(declaringType, delegate.getAttributeName(), selectionExpression, expressible, jdbcMapping, -1);
        this.delegate = delegate;
    }
    
    @Override
    public EntityIdentifierMapping.Nature getNature() {
        return EntityIdentifierMapping.Nature.SIMPLE;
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
        return this.delegate.getPropertyAccess();
    }
    
    @Override
    public String getAttributeName() {
        return this.getPartName();
    }
    
    @Override
    public ManagedMappingType getDeclaringType() {
        return (ManagedMappingType)super.getDeclaringType();
    }
}
