// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ProcedureParameterNamedBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ParameterTypeException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.ExtractedDatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcCallParameterRegistrationImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcCallParameterExtractorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcCallRefCursorExtractorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.BindingTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.OutputableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ParameterStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureCallImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.AbstractQueryParameter;

public class ProcedureParameterImpl<T> extends AbstractQueryParameter<T> implements ProcedureParameterImplementor<T>
{
    private final String name;
    private final Integer position;
    private final ParameterMode mode;
    private final Class<T> javaType;
    
    public ProcedureParameterImpl(final String name, final ParameterMode mode, final Class<T> javaType, final BindableType<T> hibernateType) {
        super(false, hibernateType);
        this.name = name;
        this.position = null;
        this.mode = mode;
        this.javaType = javaType;
    }
    
    public ProcedureParameterImpl(final Integer position, final ParameterMode mode, final Class<T> javaType, final BindableType<T> hibernateType) {
        super(false, hibernateType);
        this.name = null;
        this.position = position;
        this.mode = mode;
        this.javaType = javaType;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public Integer getPosition() {
        return this.position;
    }
    
    @Override
    public ParameterMode getMode() {
        return this.mode;
    }
    
    @Override
    public Class<T> getParameterType() {
        return this.javaType;
    }
    
    @Override
    public NamedCallableQueryMemento.ParameterMemento toMemento() {
        return session -> {
            if (this.getName() != null) {
                return new ProcedureParameterImpl<Object>(this.getName(), this.getMode(), this.javaType, this.getHibernateType());
            }
            else {
                return new ProcedureParameterImpl<Object>(this.getPosition(), this.getMode(), (Class<Object>)this.javaType, this.getHibernateType());
            }
        };
    }
    
    @Override
    public JdbcCallParameterRegistration toJdbcParameterRegistration(final int startIndex, final ProcedureCallImplementor<?> procedureCall) {
        final QueryParameterBinding<T> binding = procedureCall.getParameterBindings().getBinding((QueryParameterImplementor<T>)this);
        final boolean isNamed = procedureCall.getParameterStrategy() == ParameterStrategy.NAMED && this.name != null;
        BindableType<T> bindableType;
        if (this.getHibernateType() != null) {
            bindableType = this.getHibernateType();
        }
        else if (binding != null) {
            bindableType = (BindableType<T>)binding.getBindType();
        }
        else {
            bindableType = null;
        }
        final SharedSessionContractImplementor session = procedureCall.getSession();
        final OutputableType<T> typeToUse = (OutputableType)BindingTypeHelper.INSTANCE.resolveTemporalPrecision((binding == null) ? null : binding.getExplicitTemporalPrecision(), bindableType, session.getFactory());
        final ExtractedDatabaseMetaData databaseMetaData = session.getFactory().getJdbcServices().getJdbcEnvironment().getExtractedDatabaseMetaData();
        final boolean passProcedureParameterNames = session.getFactory().getSessionFactoryOptions().isPassProcedureParameterNames();
        String jdbcParamName = null;
        JdbcCallRefCursorExtractorImpl refCursorExtractor = null;
        JdbcParameterBinder parameterBinder = null;
        JdbcCallParameterExtractorImpl<T> parameterExtractor = null;
        switch (this.mode) {
            case REF_CURSOR: {
                jdbcParamName = ((this.name != null && databaseMetaData.supportsNamedParameters() && passProcedureParameterNames) ? this.name : null);
                refCursorExtractor = new JdbcCallRefCursorExtractorImpl(startIndex);
                parameterBinder = null;
                parameterExtractor = null;
                break;
            }
            case IN: {
                jdbcParamName = this.getJdbcParamName(procedureCall, isNamed, passProcedureParameterNames, typeToUse, databaseMetaData);
                this.validateBindableType(typeToUse, startIndex);
                parameterBinder = this.getParameterBinder(typeToUse, jdbcParamName);
                parameterExtractor = null;
                refCursorExtractor = null;
                break;
            }
            case INOUT: {
                jdbcParamName = this.getJdbcParamName(procedureCall, isNamed, passProcedureParameterNames, typeToUse, databaseMetaData);
                this.validateBindableType(typeToUse, startIndex);
                parameterBinder = this.getParameterBinder(typeToUse, jdbcParamName);
                parameterExtractor = new JdbcCallParameterExtractorImpl<T>(procedureCall.getProcedureName(), jdbcParamName, startIndex, typeToUse);
                refCursorExtractor = null;
                break;
            }
            default: {
                jdbcParamName = this.getJdbcParamName(procedureCall, isNamed, passProcedureParameterNames, typeToUse, databaseMetaData);
                this.validateBindableType(typeToUse, startIndex);
                parameterBinder = null;
                parameterExtractor = new JdbcCallParameterExtractorImpl<T>(procedureCall.getProcedureName(), jdbcParamName, startIndex, typeToUse);
                refCursorExtractor = null;
                break;
            }
        }
        return new JdbcCallParameterRegistrationImpl(jdbcParamName, startIndex, this.mode, typeToUse, parameterBinder, parameterExtractor, refCursorExtractor);
    }
    
    private String getJdbcParamName(final ProcedureCallImplementor<?> procedureCall, final boolean isNamed, final boolean passProcedureParameterNames, final OutputableType<T> typeToUse, final ExtractedDatabaseMetaData databaseMetaData) {
        return (isNamed && passProcedureParameterNames && this.canDoNameParameterBinding(typeToUse, procedureCall, databaseMetaData)) ? this.name : null;
    }
    
    private void validateBindableType(final BindableType<T> bindableType, final int startIndex) {
        if (bindableType == null) {
            throw new ParameterTypeException(String.format(Locale.ROOT, "Could not determine ProcedureCall parameter bind type - %s (%s)", (this.name != null) ? this.name : this.position, startIndex));
        }
    }
    
    private JdbcParameterBinder getParameterBinder(final BindableType<T> typeToUse, final String name) {
        if (typeToUse == null) {
            throw new ParameterTypeException(String.format(Locale.ROOT, "Cannot determine the bindable type for procedure parameter %s (%s)", (this.name != null) ? this.name : this.position, name));
        }
        if (typeToUse instanceof BasicType) {
            return new JdbcParameterImpl((BasicType)typeToUse);
        }
        throw new UnsupportedOperationException();
    }
    
    private boolean canDoNameParameterBinding(final BindableType<?> hibernateType, final ProcedureCallImplementor<?> procedureCall, final ExtractedDatabaseMetaData databaseMetaData) {
        return procedureCall.getFunctionReturn() == null && databaseMetaData.supportsNamedParameters() && hibernateType instanceof ProcedureParameterNamedBinder && ((ProcedureParameterNamedBinder)hibernateType).canDoSetting();
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.position, this.mode);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ProcedureParameterImpl<?> that = (ProcedureParameterImpl<?>)o;
        return Objects.equals(this.name, that.name) && Objects.equals(this.position, that.position) && this.mode == that.mode;
    }
    
    @Override
    public String toString() {
        if (this.position == null) {
            return this.name;
        }
        return this.position.toString();
    }
}
