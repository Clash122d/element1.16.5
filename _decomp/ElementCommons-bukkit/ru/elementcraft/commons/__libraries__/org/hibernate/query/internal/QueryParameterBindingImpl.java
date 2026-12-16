// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.NullSqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindingValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBinding;

public class QueryParameterBindingImpl<T> implements QueryParameterBinding<T>, JavaType.CoercionContext
{
    private final QueryParameter<T> queryParameter;
    private final SessionFactoryImplementor sessionFactory;
    private boolean isBound;
    private boolean isMultiValued;
    private BindableType<? super T> bindType;
    private MappingModelExpressible<T> type;
    private TemporalType explicitTemporalPrecision;
    private Object bindValue;
    private Collection<? extends T> bindValues;
    
    protected QueryParameterBindingImpl(final QueryParameter<T> queryParameter, final SessionFactoryImplementor sessionFactory) {
        this(queryParameter, sessionFactory, queryParameter.getHibernateType());
    }
    
    public QueryParameterBindingImpl(final QueryParameter<T> queryParameter, final SessionFactoryImplementor sessionFactory, final BindableType<T> bindType) {
        this.queryParameter = queryParameter;
        this.sessionFactory = sessionFactory;
        this.bindType = bindType;
    }
    
    @Override
    public BindableType<? super T> getBindType() {
        return this.bindType;
    }
    
    @Override
    public TemporalType getExplicitTemporalPrecision() {
        return this.explicitTemporalPrecision;
    }
    
    @Override
    public boolean isBound() {
        return this.isBound;
    }
    
    @Override
    public boolean isMultiValued() {
        return this.isMultiValued;
    }
    
    @Override
    public QueryParameter<T> getQueryParameter() {
        return this.queryParameter;
    }
    
    @Override
    public T getBindValue() {
        if (this.isMultiValued) {
            throw new IllegalStateException("Binding is multi-valued; illegal call to #getBindValue");
        }
        return (T)this.bindValue;
    }
    
    @Override
    public void setBindValue(final T value, final boolean resolveJdbcTypeIfNecessary) {
        if (this.handleAsMultiValue(value, null)) {
            return;
        }
        Object coerced = null;
        Label_0127: {
            if (!this.sessionFactory.getSessionFactoryOptions().getJpaCompliance().isLoadByIdComplianceEnabled()) {
                try {
                    if (canValueBeCoerced(this.bindType)) {
                        coerced = this.coerce(value, this.bindType);
                    }
                    else if (canValueBeCoerced(this.queryParameter.getHibernateType())) {
                        coerced = this.coerce(value, this.queryParameter.getHibernateType());
                    }
                    else {
                        coerced = value;
                    }
                    break Label_0127;
                }
                catch (final HibernateException ce) {
                    throw new IllegalArgumentException(String.format("Parameter value [%s] did not match expected type [%s]", value, this.bindType), ce);
                }
            }
            coerced = value;
        }
        this.validate(coerced);
        if (value == null) {
            this.bindNull(resolveJdbcTypeIfNecessary);
        }
        else {
            this.bindValue(coerced);
        }
    }
    
    private void bindNull(final boolean resolveJdbcTypeIfNecessary) {
        this.isBound = true;
        this.bindValue = null;
        if (resolveJdbcTypeIfNecessary && this.bindType == null) {
            this.bindType = this.getTypeConfiguration().getBasicTypeRegistry().getRegisteredType("null");
        }
    }
    
    private Object coerce(final T value, final BindableType<? super T> parameterType) {
        if (value == null) {
            return null;
        }
        final SqmExpressible<? super T> sqmExpressible = parameterType.resolveExpressible(this.sessionFactory);
        assert sqmExpressible != null;
        return sqmExpressible.getExpressibleJavaType().coerce(value, this);
    }
    
    private boolean handleAsMultiValue(final T value, final BindableType<T> bindableType) {
        if (this.queryParameter.allowsMultiValuedBinding() && value instanceof Collection) {
            if (bindableType == null) {
                if (this.isRegisteredAsBasicType(value.getClass())) {
                    return false;
                }
            }
            else if (bindableType.getBindableJavaType().isInstance(value)) {
                return false;
            }
            this.setBindValues((Collection<? extends T>)value);
            return true;
        }
        return false;
    }
    
    private boolean isRegisteredAsBasicType(final Class<?> valueClass) {
        return this.getTypeConfiguration().getBasicTypeForJavaType(valueClass) != null;
    }
    
    private void bindValue(final Object value) {
        this.isBound = true;
        this.bindValue = value;
        if (canBindValueBeSet(value, this.bindType)) {
            this.bindType = this.sessionFactory.getMappingMetamodel().resolveParameterBindType(value);
        }
    }
    
    @Override
    public void setBindValue(final T value, final BindableType<T> clarifiedType) {
        if (this.handleAsMultiValue(value, clarifiedType)) {
            return;
        }
        if (clarifiedType != null) {
            this.bindType = clarifiedType;
        }
        Object coerced;
        if (canValueBeCoerced(this.bindType)) {
            coerced = this.coerce(value, this.bindType);
        }
        else if (canValueBeCoerced(this.queryParameter.getHibernateType())) {
            coerced = this.coerce(value, this.queryParameter.getHibernateType());
        }
        else {
            coerced = value;
        }
        this.validate(coerced, clarifiedType);
        this.bindValue(coerced);
    }
    
    @Override
    public void setBindValue(final T value, final TemporalType temporalTypePrecision) {
        if (this.handleAsMultiValue(value, null)) {
            return;
        }
        if (this.bindType == null) {
            this.bindType = this.queryParameter.getHibernateType();
        }
        Object coerced = null;
        Label_0163: {
            if (!this.sessionFactory.getSessionFactoryOptions().getJpaCompliance().isLoadByIdComplianceEnabled()) {
                if (canValueBeCoerced(this.bindType)) {
                    try {
                        coerced = this.coerce(value, this.bindType);
                        break Label_0163;
                    }
                    catch (final HibernateException ex) {
                        throw new IllegalArgumentException(String.format("Parameter value [%s] did not match expected type [%s (%s)]", value, this.bindType, (temporalTypePrecision == null) ? "n/a" : temporalTypePrecision.name()), ex);
                    }
                }
                if (canValueBeCoerced(this.queryParameter.getHibernateType())) {
                    coerced = this.coerce(value, this.queryParameter.getHibernateType());
                }
                else {
                    coerced = value;
                }
            }
            else {
                coerced = value;
            }
        }
        this.validate(coerced, temporalTypePrecision);
        this.bindValue(coerced);
        this.setExplicitTemporalPrecision(temporalTypePrecision);
    }
    
    @Override
    public Collection<? extends T> getBindValues() {
        if (!this.isMultiValued) {
            throw new IllegalStateException("Binding is not multi-valued; illegal call to #getBindValues");
        }
        return this.bindValues;
    }
    
    @Override
    public void setBindValues(final Collection<? extends T> values) {
        if (!this.queryParameter.allowsMultiValuedBinding()) {
            throw new IllegalArgumentException("Illegal attempt to bind a collection value to a single-valued parameter");
        }
        this.isBound = true;
        this.isMultiValued = true;
        this.bindValue = null;
        this.bindValues = values;
        Iterator<? extends T> iterator;
        T value;
        for (iterator = values.iterator(), value = null; value == null && iterator.hasNext(); value = (T)iterator.next()) {}
        if (canBindValueBeSet(value, this.bindType)) {
            this.bindType = this.sessionFactory.getMappingMetamodel().resolveParameterBindType(value);
        }
    }
    
    @Override
    public void setBindValues(final Collection<? extends T> values, final BindableType<T> clarifiedType) {
        if (clarifiedType != null) {
            this.bindType = clarifiedType;
        }
        this.setBindValues(values);
    }
    
    @Override
    public void setBindValues(final Collection<? extends T> values, final TemporalType temporalTypePrecision, final TypeConfiguration typeConfiguration) {
        this.setBindValues(values);
        this.setExplicitTemporalPrecision(temporalTypePrecision);
    }
    
    private void setExplicitTemporalPrecision(final TemporalType precision) {
        this.explicitTemporalPrecision = precision;
        if (this.bindType == null || JavaTypeHelper.isTemporal(this.determineJavaType(this.bindType))) {
            this.bindType = BindingTypeHelper.INSTANCE.resolveTemporalPrecision(precision, this.bindType, this.sessionFactory);
        }
    }
    
    private JavaType<? super T> determineJavaType(final BindableType<? super T> bindType) {
        final SqmExpressible<? super T> sqmExpressible = bindType.resolveExpressible(this.sessionFactory);
        assert sqmExpressible != null;
        return sqmExpressible.getExpressibleJavaType();
    }
    
    @Override
    public MappingModelExpressible<T> getType() {
        return this.type;
    }
    
    @Override
    public boolean setType(final MappingModelExpressible<T> type) {
        this.type = type;
        if (this.bindType == null || this.bindType.getBindableJavaType() == Object.class || type instanceof ModelPart) {
            if (type instanceof BindableType) {
                final boolean changed = this.bindType != null && type != this.bindType;
                this.bindType = (BindableType)type;
                return changed;
            }
            if (type instanceof BasicValuedMapping) {
                final JdbcMapping jdbcMapping = ((BasicValuedMapping)type).getJdbcMapping();
                if (jdbcMapping instanceof BindableType) {
                    final boolean changed2 = this.bindType != null && jdbcMapping != this.bindType;
                    this.bindType = (BindableType)jdbcMapping;
                    return changed2;
                }
            }
        }
        return false;
    }
    
    private void validate(final Object value) {
        QueryParameterBindingValidator.INSTANCE.validate(this.getBindType(), value, this.sessionFactory);
    }
    
    private void validate(final Object value, final BindableType<?> clarifiedType) {
        QueryParameterBindingValidator.INSTANCE.validate(clarifiedType, value, this.sessionFactory);
    }
    
    private void validate(final Object value, final TemporalType clarifiedTemporalType) {
        QueryParameterBindingValidator.INSTANCE.validate(this.getBindType(), value, clarifiedTemporalType, this.sessionFactory);
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.sessionFactory.getTypeConfiguration();
    }
    
    private static boolean canValueBeCoerced(final BindableType<?> bindType) {
        return bindType != null && !(bindType instanceof NullSqmExpressible);
    }
    
    private static boolean canBindValueBeSet(final Object value, final BindableType<?> bindType) {
        return value != null && (bindType == null || bindType instanceof NullSqmExpressible);
    }
}
