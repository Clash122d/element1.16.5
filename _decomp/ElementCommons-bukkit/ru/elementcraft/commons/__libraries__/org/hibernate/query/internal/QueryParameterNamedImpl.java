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

public class QueryParameterNamedImpl<T> extends AbstractQueryParameter<T>
{
    private final String name;
    
    public static <T> QueryParameterNamedImpl<T> fromSqm(final SqmParameter<?> parameter) {
        assert parameter.getName() != null;
        assert parameter.getPosition() == null;
        return new QueryParameterNamedImpl<T>(parameter.getName(), parameter.allowMultiValuedBinding(), parameter.getAnticipatedType());
    }
    
    public static <T> QueryParameterNamedImpl<T> fromNativeQuery(final String name) {
        return new QueryParameterNamedImpl<T>(name, true, null);
    }
    
    private QueryParameterNamedImpl(final String name, final boolean allowMultiValuedBinding, final BindableType anticipatedType) {
        super(allowMultiValuedBinding, anticipatedType);
        this.name = name;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public NamedQueryMemento.ParameterMemento toMemento() {
        return session -> new QueryParameterNamedImpl(this.getName(), this.allowsMultiValuedBinding(), this.getHibernateType());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final QueryParameterNamedImpl<?> that = (QueryParameterNamedImpl<?>)o;
        return Objects.equals(this.name, that.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name);
    }
}
