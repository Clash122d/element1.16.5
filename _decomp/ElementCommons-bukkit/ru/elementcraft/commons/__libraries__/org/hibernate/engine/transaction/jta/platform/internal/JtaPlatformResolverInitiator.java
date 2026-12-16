// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatformResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class JtaPlatformResolverInitiator implements StandardServiceInitiator<JtaPlatformResolver>
{
    public static final JtaPlatformResolverInitiator INSTANCE;
    private static final Logger log;
    
    @Override
    public JtaPlatformResolver initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        final Object setting = configurationValues.get("hibernate.transaction.jta.platform_resolver");
        final JtaPlatformResolver resolver = registry.requireService(StrategySelector.class).resolveStrategy(JtaPlatformResolver.class, setting);
        if (resolver == null) {
            JtaPlatformResolverInitiator.log.debugf("No JtaPlatformResolver was specified, using default [%s]", StandardJtaPlatformResolver.class.getName());
            return StandardJtaPlatformResolver.INSTANCE;
        }
        return resolver;
    }
    
    @Override
    public Class<JtaPlatformResolver> getServiceInitiated() {
        return JtaPlatformResolver.class;
    }
    
    static {
        INSTANCE = new JtaPlatformResolverInitiator();
        log = Logger.getLogger(JtaPlatformResolverInitiator.class);
    }
}
