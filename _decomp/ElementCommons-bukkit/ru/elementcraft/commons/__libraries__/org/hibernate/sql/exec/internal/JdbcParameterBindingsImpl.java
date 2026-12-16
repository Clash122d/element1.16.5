// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import java.util.function.BiConsumer;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.internal.NativeQueryImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicTypeReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.ParameterOccurrence;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import java.util.IdentityHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;

public class JdbcParameterBindingsImpl implements JdbcParameterBindings
{
    private Map<JdbcParameter, JdbcParameterBinding> bindingMap;
    
    public JdbcParameterBindingsImpl(final int expectedParameterCount) {
        if (expectedParameterCount > 0) {
            this.bindingMap = new IdentityHashMap<JdbcParameter, JdbcParameterBinding>(expectedParameterCount);
        }
    }
    
    public JdbcParameterBindingsImpl(final QueryParameterBindings queryParameterBindings, final List<ParameterOccurrence> parameterOccurrences, final List<JdbcParameterBinder> jdbcParameterBinders, final SessionFactoryImplementor factory) {
        if (!parameterOccurrences.isEmpty()) {
            this.bindingMap = new IdentityHashMap<JdbcParameter, JdbcParameterBinding>(parameterOccurrences.size());
            final Dialect dialect = factory.getJdbcServices().getDialect();
            final boolean paddingEnabled = factory.getSessionFactoryOptions().inClauseParameterPaddingEnabled();
            final int inExprLimit = dialect.getParameterCountLimit();
            for (final ParameterOccurrence occurrence : parameterOccurrences) {
                final QueryParameterImplementor<?> param = occurrence.getParameter();
                final QueryParameterBinding<?> binding = queryParameterBindings.getBinding(param);
                final BindableType<?> type = this.determineParamType(param, binding);
                JdbcMapping jdbcMapping;
                if (type == null) {
                    jdbcMapping = factory.getTypeConfiguration().getBasicTypeForJavaType(Object.class);
                }
                else if (type instanceof BasicTypeReference) {
                    jdbcMapping = factory.getTypeConfiguration().getBasicTypeRegistry().resolve((BasicTypeReference<Object>)(BasicTypeReference)type);
                }
                else {
                    if (!(type instanceof BasicValuedMapping)) {
                        throw new IllegalArgumentException("Could not resolve NativeQuery parameter type : `" + param);
                    }
                    jdbcMapping = ((BasicValuedMapping)type).getJdbcMapping();
                }
                final BasicValueConverter valueConverter = (jdbcMapping == null) ? null : jdbcMapping.getValueConverter();
                if (binding.isMultiValued()) {
                    final Collection<?> bindValues = binding.getBindValues();
                    final int bindValueCount = bindValues.size();
                    final int bindValueMaxCount = NativeQueryImpl.determineBindValueMaxCount(paddingEnabled, inExprLimit, bindValueCount);
                    Object lastBindValue = null;
                    if (valueConverter != null) {
                        for (final Object bindValue : bindValues) {
                            final JdbcParameterImpl jdbcParameter = new JdbcParameterImpl(jdbcMapping);
                            jdbcParameterBinders.add(jdbcParameter);
                            lastBindValue = valueConverter.toRelationalValue(bindValue);
                            this.addBinding(jdbcParameter, new JdbcParameterBindingImpl(jdbcMapping, lastBindValue));
                        }
                        if (bindValueMaxCount == bindValueCount) {
                            continue;
                        }
                        for (int i = bindValueCount; i < bindValueMaxCount; ++i) {
                            final JdbcParameterImpl jdbcParameter2 = new JdbcParameterImpl(jdbcMapping);
                            jdbcParameterBinders.add(jdbcParameter2);
                            this.addBinding(jdbcParameter2, new JdbcParameterBindingImpl(jdbcMapping, lastBindValue));
                        }
                    }
                    else {
                        for (final Object bindValue : bindValues) {
                            final JdbcParameterImpl jdbcParameter = new JdbcParameterImpl(jdbcMapping);
                            jdbcParameterBinders.add(jdbcParameter);
                            this.addBinding(jdbcParameter, new JdbcParameterBindingImpl(jdbcMapping, bindValue));
                            lastBindValue = bindValue;
                        }
                        if (bindValueMaxCount == bindValueCount) {
                            continue;
                        }
                        for (int i = bindValueCount; i < bindValueMaxCount; ++i) {
                            final JdbcParameterImpl jdbcParameter2 = new JdbcParameterImpl(jdbcMapping);
                            jdbcParameterBinders.add(jdbcParameter2);
                            this.addBinding(jdbcParameter2, new JdbcParameterBindingImpl(jdbcMapping, lastBindValue));
                        }
                    }
                }
                else {
                    Object bindValue2;
                    if (valueConverter != null && binding.getBindValue() != null) {
                        bindValue2 = valueConverter.toRelationalValue(binding.getBindValue());
                    }
                    else {
                        bindValue2 = binding.getBindValue();
                    }
                    final JdbcParameterImpl jdbcParameter3 = new JdbcParameterImpl(jdbcMapping);
                    jdbcParameterBinders.add(jdbcParameter3);
                    this.addBinding(jdbcParameter3, new JdbcParameterBindingImpl(jdbcMapping, bindValue2));
                }
            }
        }
    }
    
    private BindableType<?> determineParamType(final QueryParameterImplementor<?> param, final QueryParameterBinding<?> binding) {
        BindableType<?> type = binding.getBindType();
        if (type == null) {
            type = param.getHibernateType();
        }
        return type;
    }
    
    @Override
    public void addBinding(final JdbcParameter parameter, final JdbcParameterBinding binding) {
        if (this.bindingMap == null) {
            this.bindingMap = new IdentityHashMap<JdbcParameter, JdbcParameterBinding>();
        }
        this.bindingMap.put(parameter, binding);
    }
    
    @Override
    public Collection<JdbcParameterBinding> getBindings() {
        return (Collection<JdbcParameterBinding>)((this.bindingMap == null) ? Collections.emptyList() : this.bindingMap.values());
    }
    
    @Override
    public JdbcParameterBinding getBinding(final JdbcParameter parameter) {
        if (this.bindingMap == null) {
            return null;
        }
        return this.bindingMap.get(parameter);
    }
    
    @Override
    public void visitBindings(final BiConsumer<JdbcParameter, JdbcParameterBinding> action) {
        if (this.bindingMap == null) {
            return;
        }
        for (final Map.Entry<JdbcParameter, JdbcParameterBinding> entry : this.bindingMap.entrySet()) {
            action.accept(entry.getKey(), entry.getValue());
        }
    }
    
    public void clear() {
        if (this.bindingMap != null) {
            this.bindingMap.clear();
        }
    }
}
