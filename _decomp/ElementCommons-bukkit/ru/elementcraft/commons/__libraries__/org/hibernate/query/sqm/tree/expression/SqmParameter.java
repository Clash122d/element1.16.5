// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaParameterExpression;

public interface SqmParameter<T> extends SqmExpression<T>, JpaParameterExpression<T>, Comparable<SqmParameter<T>>
{
    String getName();
    
    Integer getPosition();
    
    boolean allowMultiValuedBinding();
    
    BindableType<T> getAnticipatedType();
    
    SqmParameter<T> copy();
    
    SqmParameter<T> copy(final SqmCopyContext p0);
    
    default int compareTo(final SqmParameter<T> anotherParameter) {
        if (this instanceof SqmNamedParameter) {
            final SqmNamedParameter<?> one = (SqmNamedParameter<?>)this;
            return (anotherParameter instanceof SqmNamedParameter) ? one.getName().compareTo(anotherParameter.getName()) : -1;
        }
        if (this instanceof SqmPositionalParameter) {
            final SqmPositionalParameter<?> one2 = (SqmPositionalParameter<?>)this;
            return (anotherParameter instanceof SqmPositionalParameter) ? one2.getPosition().compareTo(anotherParameter.getPosition()) : 1;
        }
        if (this instanceof SqmJpaCriteriaParameterWrapper && anotherParameter instanceof SqmJpaCriteriaParameterWrapper) {
            return Integer.compare(this.hashCode(), anotherParameter.hashCode());
        }
        throw new HibernateException("Unexpected SqmParameter type for comparison : " + this + " & " + anotherParameter);
    }
}
