// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.NamedCallableQueryMemento;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcCallFunctionReturnImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcCallParameterExtractorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcCallRefCursorExtractorImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallFunctionReturn;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.OutputableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureCallImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.FunctionReturnImplementor;

public class FunctionReturnImpl<T> implements FunctionReturnImplementor<T>
{
    private final ProcedureCallImplementor<T> procedureCall;
    private final int sqlTypeCode;
    private OutputableType<T> ormType;
    
    public FunctionReturnImpl(final ProcedureCallImplementor<T> procedureCall, final int sqlTypeCode) {
        this.procedureCall = procedureCall;
        this.sqlTypeCode = sqlTypeCode;
    }
    
    public FunctionReturnImpl(final ProcedureCallImplementor<T> procedureCall, final OutputableType<T> ormType) {
        this.procedureCall = procedureCall;
        this.sqlTypeCode = ormType.getJdbcType().getDefaultSqlTypeCode();
        this.ormType = ormType;
    }
    
    @Override
    public JdbcCallFunctionReturn toJdbcFunctionReturn(final SharedSessionContractImplementor persistenceContext) {
        JdbcCallRefCursorExtractorImpl refCursorExtractor;
        OutputableType<T> ormType;
        JdbcCallParameterExtractorImpl<T> parameterExtractor;
        if (this.getJdbcTypeCode() == 2012) {
            refCursorExtractor = new JdbcCallRefCursorExtractorImpl(1);
            ormType = null;
            parameterExtractor = null;
        }
        else {
            if (this.ormType != null) {
                ormType = this.ormType;
            }
            else {
                final TypeConfiguration typeConfiguration = persistenceContext.getFactory().getTypeConfiguration();
                final JdbcType sqlTypeDescriptor = typeConfiguration.getJdbcTypeRegistry().getDescriptor(this.getJdbcTypeCode());
                final JavaType<?> javaTypeMapping = sqlTypeDescriptor.getJdbcRecommendedJavaTypeMapping(null, null, typeConfiguration);
                ormType = (OutputableType<T>)typeConfiguration.standardBasicTypeForJavaType(javaTypeMapping.getJavaTypeClass());
            }
            parameterExtractor = new JdbcCallParameterExtractorImpl<T>(this.procedureCall.getProcedureName(), null, 1, ormType);
            refCursorExtractor = null;
        }
        return new JdbcCallFunctionReturnImpl(ormType, parameterExtractor, refCursorExtractor);
    }
    
    @Override
    public int getJdbcTypeCode() {
        return this.sqlTypeCode;
    }
    
    @Override
    public BindableType<T> getHibernateType() {
        return this.ormType;
    }
    
    @Override
    public String getName() {
        return null;
    }
    
    @Override
    public Integer getPosition() {
        return 1;
    }
    
    @Override
    public ParameterMode getMode() {
        return ParameterMode.OUT;
    }
    
    @Override
    public Class getParameterType() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void disallowMultiValuedBinding() {
    }
    
    @Override
    public void applyAnticipatedType(final BindableType type) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean allowsMultiValuedBinding() {
        return false;
    }
    
    @Override
    public NamedCallableQueryMemento.ParameterMemento toMemento() {
        return session -> {
            if (this.ormType != null) {
                return new FunctionReturnImpl<Object>(this.procedureCall, this.ormType);
            }
            else {
                return new FunctionReturnImpl<Object>((ProcedureCallImplementor<Object>)this.procedureCall, this.sqlTypeCode);
            }
        };
    }
}
