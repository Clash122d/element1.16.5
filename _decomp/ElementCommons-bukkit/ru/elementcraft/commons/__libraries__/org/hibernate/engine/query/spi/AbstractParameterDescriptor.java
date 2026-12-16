// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EntityTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;

@Incubating
public abstract class AbstractParameterDescriptor<T> implements QueryParameter<T>
{
    private final int[] sourceLocations;
    private BindableType<T> expectedType;
    
    public AbstractParameterDescriptor(final int[] sourceLocations, final BindableType<T> expectedType) {
        this.sourceLocations = sourceLocations;
        this.expectedType = expectedType;
    }
    
    @Override
    public String getName() {
        return null;
    }
    
    @Override
    public Integer getPosition() {
        return null;
    }
    
    @Override
    public Class<T> getParameterType() {
        return (this.expectedType == null) ? null : this.expectedType.getBindableJavaType();
    }
    
    @Override
    public BindableType<T> getHibernateType() {
        return this.getExpectedType();
    }
    
    public BindableType<T> getExpectedType() {
        return this.expectedType;
    }
    
    public void resetExpectedType(final BindableType<T> expectedType) {
        this.expectedType = expectedType;
    }
    
    @Override
    public boolean allowsMultiValuedBinding() {
        if (this.expectedType instanceof EntityTypeImpl) {
            return ((EntityTypeImpl)this.expectedType).getIdType() instanceof EmbeddableDomainType;
        }
        return this.expectedType instanceof EmbeddableDomainType;
    }
}
