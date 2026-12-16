// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;

public abstract class AbstractQueryParameter<T> implements QueryParameterImplementor<T>
{
    private boolean allowMultiValuedBinding;
    private BindableType<T> anticipatedType;
    
    public AbstractQueryParameter(final boolean allowMultiValuedBinding, final BindableType<T> anticipatedType) {
        this.allowMultiValuedBinding = allowMultiValuedBinding;
        this.anticipatedType = anticipatedType;
    }
    
    @Override
    public void disallowMultiValuedBinding() {
        QueryLogging.QUERY_MESSAGE_LOGGER.debugf("QueryParameter#disallowMultiValuedBinding() called : %s", this);
        this.allowMultiValuedBinding = true;
    }
    
    @Override
    public boolean allowsMultiValuedBinding() {
        return this.allowMultiValuedBinding;
    }
    
    @Override
    public BindableType<T> getHibernateType() {
        return this.anticipatedType;
    }
    
    @Override
    public void applyAnticipatedType(final BindableType type) {
        this.anticipatedType = type;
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
        return (this.anticipatedType == null) ? null : this.anticipatedType.getBindableJavaType();
    }
}
