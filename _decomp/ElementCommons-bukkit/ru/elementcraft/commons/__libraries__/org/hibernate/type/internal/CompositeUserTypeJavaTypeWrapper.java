// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.internal;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Immutable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlanExposer;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class CompositeUserTypeJavaTypeWrapper<J> implements JavaType<J>
{
    protected final CompositeUserType<J> userType;
    private final MutabilityPlan<J> mutabilityPlan;
    private final Comparator<J> comparator;
    
    public CompositeUserTypeJavaTypeWrapper(final CompositeUserType<J> userType) {
        this.userType = userType;
        MutabilityPlan<J> resolvedMutabilityPlan = null;
        if (userType instanceof MutabilityPlanExposer) {
            resolvedMutabilityPlan = ((MutabilityPlanExposer)userType).getExposedMutabilityPlan();
        }
        if (resolvedMutabilityPlan == null) {
            final Class<J> jClass = userType.returnedClass();
            if (jClass != null && jClass.getAnnotation(Immutable.class) != null) {
                resolvedMutabilityPlan = (MutabilityPlan<J>)ImmutableMutabilityPlan.instance();
            }
        }
        if (resolvedMutabilityPlan == null) {
            resolvedMutabilityPlan = new MutabilityPlanWrapper<J>(userType);
        }
        this.mutabilityPlan = resolvedMutabilityPlan;
        if (userType instanceof Comparator) {
            this.comparator = (Comparator)userType;
        }
        else {
            this.comparator = this::compare;
        }
    }
    
    private int compare(final J first, final J second) {
        if (this.userType.equals(first, second)) {
            return 0;
        }
        final CompositeUserType<J> userType = this.userType;
        Objects.requireNonNull(userType);
        return Comparator.comparing((Function<? super Object, ? extends Comparable>)userType::hashCode).compare(first, second);
    }
    
    @Override
    public MutabilityPlan<J> getMutabilityPlan() {
        return this.mutabilityPlan;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return null;
    }
    
    @Override
    public Comparator<J> getComparator() {
        return this.comparator;
    }
    
    @Override
    public int extractHashCode(final J value) {
        return this.userType.hashCode(value);
    }
    
    @Override
    public boolean areEqual(final J one, final J another) {
        return this.userType.equals(one, another);
    }
    
    @Override
    public J fromString(final CharSequence string) {
        throw new UnsupportedOperationException("No support for parsing UserType values from String: " + this.userType);
    }
    
    @Override
    public <X> X unwrap(final J value, final Class<X> type, final WrapperOptions options) {
        assert !(!this.userType.returnedClass().isInstance(value));
        return (X)value;
    }
    
    @Override
    public <X> J wrap(final X value, final WrapperOptions options) {
        return (J)value;
    }
    
    @Override
    public Class<J> getJavaTypeClass() {
        return this.userType.returnedClass();
    }
    
    public static class MutabilityPlanWrapper<J> implements MutabilityPlan<J>
    {
        private final CompositeUserType<J> userType;
        
        public MutabilityPlanWrapper(final CompositeUserType<J> userType) {
            this.userType = userType;
        }
        
        @Override
        public boolean isMutable() {
            return this.userType.isMutable();
        }
        
        @Override
        public J deepCopy(final J value) {
            return this.userType.deepCopy(value);
        }
        
        @Override
        public Serializable disassemble(final J value, final SharedSessionContract session) {
            return this.userType.disassemble(value);
        }
        
        @Override
        public J assemble(final Serializable cached, final SharedSessionContract session) {
            return this.userType.assemble(cached, null);
        }
    }
}
