// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class DialectResolverInitiator implements StandardServiceInitiator<DialectResolver>
{
    public static final DialectResolverInitiator INSTANCE;
    
    @Override
    public Class<DialectResolver> getServiceInitiated() {
        return DialectResolver.class;
    }
    
    @Override
    public DialectResolver initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        final DialectResolverSet resolverSet = new DialectResolverSet();
        this.applyCustomerResolvers(resolverSet, registry, configurationValues);
        resolverSet.addResolver(new StandardDialectResolver());
        return resolverSet;
    }
    
    private void applyCustomerResolvers(final DialectResolverSet resolverSet, final ServiceRegistryImplementor registry, final Map<?, ?> configurationValues) {
        final String resolverImplNames = (String)configurationValues.get("hibernate.dialect_resolvers");
        final ClassLoaderService classLoaderService = registry.requireService(ClassLoaderService.class);
        if (StringHelper.isNotEmpty(resolverImplNames)) {
            for (final String resolverImplName : StringHelper.split(", \n\r\f\t", resolverImplNames)) {
                try {
                    final DialectResolver dialectResolver = classLoaderService.classForName(resolverImplName).newInstance();
                    resolverSet.addResolver(dialectResolver);
                }
                catch (final HibernateException e) {
                    throw e;
                }
                catch (final Exception e2) {
                    throw new ServiceException("Unable to instantiate named dialect resolver [" + resolverImplName, (Throwable)e2);
                }
            }
        }
        final Collection<DialectResolver> resolvers = classLoaderService.loadJavaServices(DialectResolver.class);
        resolverSet.addDiscoveredResolvers(resolvers);
    }
    
    static {
        INSTANCE = new DialectResolverInitiator();
    }
}
