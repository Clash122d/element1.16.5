// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.OutputableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterExtractor;

public class JdbcCallParameterExtractorImpl<T> implements JdbcCallParameterExtractor<T>
{
    private final String callableName;
    private final String parameterName;
    private final int parameterPosition;
    private final OutputableType<T> ormType;
    
    public JdbcCallParameterExtractorImpl(final String callableName, final String parameterName, final int parameterPosition, final OutputableType<T> ormType) {
        this.callableName = callableName;
        this.parameterName = parameterName;
        this.parameterPosition = parameterPosition;
        this.ormType = ormType;
    }
    
    @Override
    public String getParameterName() {
        return this.parameterName;
    }
    
    @Override
    public int getParameterPosition() {
        return this.parameterPosition;
    }
    
    @Override
    public T extractValue(final CallableStatement callableStatement, final boolean shouldUseJdbcNamedParameters, final SharedSessionContractImplementor session) {
        try {
            return this.ormType.extract(callableStatement, this.parameterPosition, session);
        }
        catch (final SQLException e) {
            throw session.getJdbcServices().getSqlExceptionHelper().convert(e, "Unable to extract OUT/INOUT parameter value");
        }
    }
}
