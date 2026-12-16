// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatformResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class JtaPlatformInitiator implements StandardServiceInitiator<JtaPlatform>
{
    public static final JtaPlatformInitiator INSTANCE;
    private static final CoreMessageLogger LOG;
    
    @Override
    public Class<JtaPlatform> getServiceInitiated() {
        return JtaPlatform.class;
    }
    
    @Override
    public JtaPlatform initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        final Object setting = configurationValues.get("hibernate.transaction.jta.platform");
        JtaPlatform platform = registry.requireService(StrategySelector.class).resolveStrategy(JtaPlatform.class, setting);
        if (platform == null) {
            JtaPlatformInitiator.LOG.debug("No JtaPlatform was specified, checking resolver");
            platform = registry.requireService(JtaPlatformResolver.class).resolveJtaPlatform(configurationValues, registry);
        }
        if (platform == null) {
            JtaPlatformInitiator.LOG.debug("No JtaPlatform was specified, checking fallback provider");
            platform = this.getFallbackProvider(configurationValues, registry);
        }
        if (platform != null && !(platform instanceof NoJtaPlatform)) {
            JtaPlatformInitiator.LOG.usingJtaPlatform(platform.getClass().getName());
        }
        else {
            JtaPlatformInitiator.LOG.noJtaPlatform();
        }
        return platform;
    }
    
    protected JtaPlatform getFallbackProvider(final Map<?, ?> configurationValues, final ServiceRegistryImplementor registry) {
        return null;
    }
    
    static {
        INSTANCE = new JtaPlatformInitiator();
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, JtaPlatformInitiator.class.getName());
    }
}
