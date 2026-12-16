// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.StandardJdbcMutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcMutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcSelectExecutorStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcSelectExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.LobCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.ExtractedDatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface JdbcServices extends Service
{
    JdbcEnvironment getJdbcEnvironment();
    
    JdbcConnectionAccess getBootstrapJdbcConnectionAccess();
    
    Dialect getDialect();
    
    SqlStatementLogger getSqlStatementLogger();
    
    @Incubating
    ParameterMarkerStrategy getParameterMarkerStrategy();
    
    SqlExceptionHelper getSqlExceptionHelper();
    
    ExtractedDatabaseMetaData getExtractedMetaDataSupport();
    
    LobCreator getLobCreator(final LobCreationContext p0);
    
    default JdbcSelectExecutor getJdbcSelectExecutor() {
        return JdbcSelectExecutorStandardImpl.INSTANCE;
    }
    
    default JdbcMutationExecutor getJdbcMutationExecutor() {
        return StandardJdbcMutationExecutor.INSTANCE;
    }
}
