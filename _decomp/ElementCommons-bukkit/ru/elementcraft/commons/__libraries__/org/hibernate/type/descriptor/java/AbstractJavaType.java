// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.compare.ComparableComparator;
import java.util.Comparator;
import java.lang.reflect.Type;
import java.io.Serializable;

public abstract class AbstractJavaType<T> implements BasicJavaType<T>, Serializable
{
    private final Type type;
    private final MutabilityPlan<T> mutabilityPlan;
    private final Comparator<T> comparator;
    
    protected AbstractJavaType(final Type type) {
        this(type, ImmutableMutabilityPlan.instance());
    }
    
    protected AbstractJavaType(final Type type, final MutabilityPlan<T> mutabilityPlan) {
        this.type = type;
        this.mutabilityPlan = mutabilityPlan;
        this.comparator = (Comparable.class.isAssignableFrom(this.getJavaTypeClass()) ? ComparableComparator.INSTANCE : null);
    }
    
    @Override
    public MutabilityPlan<T> getMutabilityPlan() {
        return this.mutabilityPlan;
    }
    
    @Override
    public Type getJavaType() {
        return this.type;
    }
    
    @Override
    public int extractHashCode(final T value) {
        return value.hashCode();
    }
    
    @Override
    public boolean areEqual(final T one, final T another) {
        return Objects.equals(one, another);
    }
    
    @Override
    public Comparator<T> getComparator() {
        return this.comparator;
    }
    
    @Override
    public String extractLoggableRepresentation(final T value) {
        return (value == null) ? "null" : value.toString();
    }
    
    protected HibernateException unknownUnwrap(final Class<?> conversionType) {
        throw new HibernateException("Unknown unwrap conversion requested: " + this.type.getTypeName() + " to " + conversionType.getName());
    }
    
    protected HibernateException unknownWrap(final Class<?> conversionType) {
        throw new HibernateException("Unknown wrap conversion requested: " + conversionType.getName() + " to " + this.type.getTypeName());
    }
}
