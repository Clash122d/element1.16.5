// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.cursor.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.cursor.spi.RefCursorSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class RefCursorSupportInitiator implements StandardServiceInitiator<RefCursorSupport>
{
    public static final RefCursorSupportInitiator INSTANCE;
    
    @Override
    public RefCursorSupport initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        final JdbcServices jdbcServices = registry.requireService(JdbcServices.class);
        final boolean supportsRefCursors = this.useRefCursorSupport(jdbcServices);
        return supportsRefCursors ? new StandardRefCursorSupport(jdbcServices) : new FallbackRefCursorSupport(jdbcServices);
    }
    
    private boolean useRefCursorSupport(final JdbcServices jdbcServices) {
        final Boolean dialectAnswer = jdbcServices.getDialect().supportsRefCursors();
        if (dialectAnswer != null) {
            return dialectAnswer;
        }
        return jdbcServices.getJdbcEnvironment().getExtractedDatabaseMetaData().supportsRefCursors();
    }
    
    @Override
    public Class<RefCursorSupport> getServiceInitiated() {
        return RefCursorSupport.class;
    }
    
    static {
        INSTANCE = new RefCursorSupportInitiator();
    }
}
