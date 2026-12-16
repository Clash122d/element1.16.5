// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.internal;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.EnhancedUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Immutable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlanExposer;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;

public class UserTypeJavaTypeWrapper<J> implements BasicJavaType<J>
{
    protected final UserType<J> userType;
    private final MutabilityPlan<J> mutabilityPlan;
    private final Comparator<J> comparator;
    
    public UserTypeJavaTypeWrapper(final UserType<J> userType) {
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
        final UserType<J> userType = this.userType;
        Objects.requireNonNull(userType);
        return Comparator.comparing((Function<? super Object, ? extends Comparable>)userType::hashCode).compare(first, second);
    }
    
    @Override
    public MutabilityPlan<J> getMutabilityPlan() {
        return this.mutabilityPlan;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return context.getJdbcType(this.userType.getSqlType());
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return this.userType.getDefaultSqlLength(dialect, jdbcType);
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return this.userType.getDefaultSqlPrecision(dialect, jdbcType);
    }
    
    @Override
    public int getDefaultSqlScale(final Dialect dialect, final JdbcType jdbcType) {
        return this.userType.getDefaultSqlScale(dialect, jdbcType);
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
        if (this.userType instanceof EnhancedUserType) {
            return ((EnhancedUserType)this.userType).fromStringValue(string);
        }
        throw new UnsupportedOperationException("No support for parsing UserType values from String: " + this.userType);
    }
    
    @Override
    public String toString(final J value) {
        if (this.userType.returnedClass().isInstance(value) && this.userType instanceof EnhancedUserType) {
            return ((EnhancedUserType)this.userType).toString(value);
        }
        return (value == null) ? "null" : value.toString();
    }
    
    @Override
    public <X> X unwrap(final J value, final Class<X> type, final WrapperOptions options) {
        final BasicValueConverter<J, Object> valueConverter = this.userType.getValueConverter();
        if (value != null && !type.isInstance(value) && valueConverter != null) {
            final Object relationalValue = valueConverter.toRelationalValue(value);
            return valueConverter.getRelationalJavaType().unwrap(relationalValue, type, options);
        }
        return (X)value;
    }
    
    @Override
    public <X> J wrap(final X value, final WrapperOptions options) {
        final BasicValueConverter<J, Object> valueConverter = this.userType.getValueConverter();
        if (value != null && !this.userType.returnedClass().isInstance(value) && valueConverter != null) {
            final J domainValue = valueConverter.toDomainValue(value);
            return valueConverter.getDomainJavaType().wrap(domainValue, options);
        }
        return (J)value;
    }
    
    @Override
    public Class<J> getJavaTypeClass() {
        return this.userType.returnedClass();
    }
    
    public static class MutabilityPlanWrapper<J> implements MutabilityPlan<J>
    {
        private final UserType<J> userType;
        
        public MutabilityPlanWrapper(final UserType<J> userType) {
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
            final Serializable disassembled = this.userType.disassemble(value);
            if (disassembled != null || value == null) {
                return disassembled;
            }
            final BasicValueConverter<J, Object> valueConverter = this.userType.getValueConverter();
            if (valueConverter == null) {
                return (Serializable)value;
            }
            return valueConverter.getRelationalJavaType().getMutabilityPlan().disassemble(valueConverter.toRelationalValue(value), session);
        }
        
        @Override
        public J assemble(final Serializable cached, final SharedSessionContract session) {
            final J assembled = this.userType.assemble(cached, null);
            if (assembled != null || cached == null) {
                return assembled;
            }
            final BasicValueConverter<J, Object> valueConverter = this.userType.getValueConverter();
            if (valueConverter == null) {
                return (J)cached;
            }
            return valueConverter.toDomainValue(cached);
        }
    }
}
