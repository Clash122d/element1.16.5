// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.BindingTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import java.util.function.BiConsumer;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;

public interface JdbcParameterBindings
{
    public static final JdbcParameterBindings NO_BINDINGS = new JdbcParameterBindings() {
        @Override
        public void addBinding(final JdbcParameter parameter, final JdbcParameterBinding binding) {
        }
        
        @Override
        public Collection<JdbcParameterBinding> getBindings() {
            return (Collection<JdbcParameterBinding>)Collections.emptyList();
        }
        
        @Override
        public JdbcParameterBinding getBinding(final JdbcParameter parameter) {
            return null;
        }
        
        @Override
        public void visitBindings(final BiConsumer<JdbcParameter, JdbcParameterBinding> action) {
        }
    };
    
    void addBinding(final JdbcParameter p0, final JdbcParameterBinding p1);
    
    Collection<JdbcParameterBinding> getBindings();
    
    JdbcParameterBinding getBinding(final JdbcParameter p0);
    
    void visitBindings(final BiConsumer<JdbcParameter, JdbcParameterBinding> p0);
    
    default int registerParametersForEachJdbcValue(final Object value, final Bindable bindable, final JdbcParametersList jdbcParameters, final SharedSessionContractImplementor session) {
        return this.registerParametersForEachJdbcValue(value, 0, bindable, jdbcParameters, session);
    }
    
    default int registerParametersForEachJdbcValue(final Object value, final int offset, final Bindable bindable, final JdbcParametersList jdbcParameters, final SharedSessionContractImplementor session) {
        Object valueToBind;
        if (bindable instanceof BasicValuedMapping) {
            valueToBind = ((BasicValuedMapping)bindable).getJdbcMapping().getMappedJavaType().wrap(value, session);
        }
        else {
            valueToBind = value;
        }
        return bindable.forEachJdbcValue(valueToBind, offset, jdbcParameters, session.getFactory().getTypeConfiguration(), this::createAndAddBinding, session);
    }
    
    default void createAndAddBinding(final int selectionIndex, final JdbcParametersList params, final TypeConfiguration typeConfiguration, final Object jdbcValue, final JdbcMapping type) {
        this.addBinding(params.get(selectionIndex), new JdbcParameterBindingImpl(BindingTypeHelper.INSTANCE.resolveBindType(jdbcValue, type, typeConfiguration), jdbcValue));
    }
}
