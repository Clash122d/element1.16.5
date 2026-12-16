// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.AbstractQueryParameter;

public class QueryParameterPositionalImpl<T> extends AbstractQueryParameter<T>
{
    private final int position;
    
    public static <T> QueryParameterPositionalImpl<T> fromSqm(final SqmParameter<T> parameter) {
        assert parameter.getPosition() != null;
        assert parameter.getName() == null;
        return new QueryParameterPositionalImpl<T>(parameter.getPosition(), parameter.allowMultiValuedBinding(), parameter.getAnticipatedType());
    }
    
    public static <T> QueryParameterPositionalImpl<T> fromNativeQuery(final int position) {
        return new QueryParameterPositionalImpl<T>(position, true, null);
    }
    
    public QueryParameterPositionalImpl(final Integer position, final boolean allowMultiValuedBinding, final BindableType<T> anticipatedType) {
        super(allowMultiValuedBinding, anticipatedType);
        this.position = position;
    }
    
    @Override
    public Integer getPosition() {
        return this.position;
    }
    
    @Override
    public NamedQueryMemento.ParameterMemento toMemento() {
        return session -> new QueryParameterPositionalImpl(this.getPosition(), this.allowsMultiValuedBinding(), this.getHibernateType());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final QueryParameterPositionalImpl<?> that = (QueryParameterPositionalImpl<?>)o;
        return this.position == that.position;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.position);
    }
}
