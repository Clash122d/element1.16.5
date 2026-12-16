// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.compare.ComparableComparator;
import java.util.Comparator;
import java.io.Serializable;

public abstract class AbstractClassJavaType<T> implements BasicJavaType<T>, Serializable
{
    private final Class<T> type;
    private final MutabilityPlan<T> mutabilityPlan;
    private final Comparator<T> comparator;
    
    protected AbstractClassJavaType(final Class<? extends T> type) {
        this(type, (MutabilityPlan)ImmutableMutabilityPlan.instance());
    }
    
    protected AbstractClassJavaType(final Class<? extends T> type, final MutabilityPlan<? extends T> mutabilityPlan) {
        this(type, mutabilityPlan, Comparable.class.isAssignableFrom(type) ? ComparableComparator.INSTANCE : null);
    }
    
    protected AbstractClassJavaType(final Class<? extends T> type, final MutabilityPlan<? extends T> mutabilityPlan, final Comparator<? extends T> comparator) {
        this.type = (Class<T>)type;
        this.mutabilityPlan = (MutabilityPlan<T>)mutabilityPlan;
        this.comparator = (Comparator<T>)comparator;
    }
    
    @Override
    public MutabilityPlan<T> getMutabilityPlan() {
        return this.mutabilityPlan;
    }
    
    @Override
    public Class<T> getJavaType() {
        return this.type;
    }
    
    @Override
    public Class<T> getJavaTypeClass() {
        return this.getJavaType();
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
        return JavaTypeHelper.unknownUnwrap(this.type, conversionType, this);
    }
    
    protected HibernateException unknownWrap(final Class<?> conversionType) {
        return JavaTypeHelper.unknownWrap(conversionType, this.type, this);
    }
}
