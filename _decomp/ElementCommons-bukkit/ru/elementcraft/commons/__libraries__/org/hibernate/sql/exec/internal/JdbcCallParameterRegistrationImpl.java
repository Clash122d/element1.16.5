// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.cursor.spi.RefCursorSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.OutputableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;

public class JdbcCallParameterRegistrationImpl implements JdbcCallParameterRegistration
{
    private final String name;
    private final int jdbcParameterPositionStart;
    private final ParameterMode parameterMode;
    private final OutputableType<?> ormType;
    private final JdbcParameterBinder parameterBinder;
    private final JdbcCallParameterExtractorImpl<?> parameterExtractor;
    private final JdbcCallRefCursorExtractorImpl refCursorExtractor;
    
    public JdbcCallParameterRegistrationImpl(final String name, final int jdbcParameterPositionStart, final ParameterMode parameterMode, final OutputableType<?> ormType, final JdbcParameterBinder parameterBinder, final JdbcCallParameterExtractorImpl<?> parameterExtractor, final JdbcCallRefCursorExtractorImpl refCursorExtractor) {
        this.name = name;
        this.jdbcParameterPositionStart = jdbcParameterPositionStart;
        this.parameterMode = parameterMode;
        this.ormType = ormType;
        this.parameterBinder = parameterBinder;
        this.parameterExtractor = parameterExtractor;
        this.refCursorExtractor = refCursorExtractor;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public JdbcParameterBinder getParameterBinder() {
        return this.parameterBinder;
    }
    
    @Override
    public JdbcCallParameterExtractor<?> getParameterExtractor() {
        return this.parameterExtractor;
    }
    
    @Override
    public JdbcCallRefCursorExtractorImpl getRefCursorExtractor() {
        return this.refCursorExtractor;
    }
    
    @Override
    public ParameterMode getParameterMode() {
        return this.parameterMode;
    }
    
    @Override
    public OutputableType<?> getParameterType() {
        return this.ormType;
    }
    
    @Override
    public void registerParameter(final CallableStatement callableStatement, final SharedSessionContractImplementor session) {
        switch (this.parameterMode) {
            case REF_CURSOR: {
                this.registerRefCursorParameter(callableStatement, session);
                break;
            }
            case IN: {
                break;
            }
            default: {
                this.registerOutputParameter(callableStatement, session);
                break;
            }
        }
    }
    
    private void registerRefCursorParameter(final CallableStatement callableStatement, final SharedSessionContractImplementor session) {
        session.getFactory().getServiceRegistry().requireService(RefCursorSupport.class).registerRefCursorParameter(callableStatement, this.jdbcParameterPositionStart);
    }
    
    private void registerOutputParameter(final CallableStatement callableStatement, final SharedSessionContractImplementor session) {
        final JdbcType sqlTypeDescriptor = this.ormType.getJdbcType();
        try {
            sqlTypeDescriptor.registerOutParameter(callableStatement, this.jdbcParameterPositionStart);
        }
        catch (final SQLException e) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(e, "Unable to register CallableStatement out parameter");
        }
    }
}
