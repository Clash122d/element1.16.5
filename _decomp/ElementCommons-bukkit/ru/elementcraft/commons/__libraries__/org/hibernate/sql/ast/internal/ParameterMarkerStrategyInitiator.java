// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class ParameterMarkerStrategyInitiator implements StandardServiceInitiator<ParameterMarkerStrategy>
{
    public static final ParameterMarkerStrategyInitiator INSTANCE;
    
    @Override
    public ParameterMarkerStrategy initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        final boolean useNativeMarkers = ConfigurationHelper.getBoolean("hibernate.dialect.native_param_markers", configurationValues);
        if (useNativeMarkers) {
            final Dialect dialect = registry.requireService(JdbcServices.class).getDialect();
            final ParameterMarkerStrategy nativeParameterMarkerStrategy = dialect.getNativeParameterMarkerStrategy();
            if (nativeParameterMarkerStrategy != null) {
                return nativeParameterMarkerStrategy;
            }
        }
        return ParameterMarkerStrategyStandard.INSTANCE;
    }
    
    @Override
    public Class<ParameterMarkerStrategy> getServiceInitiated() {
        return ParameterMarkerStrategy.class;
    }
    
    static {
        INSTANCE = new ParameterMarkerStrategyInitiator();
    }
}
