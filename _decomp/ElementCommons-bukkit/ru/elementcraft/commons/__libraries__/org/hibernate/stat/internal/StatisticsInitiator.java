// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceInitiatorContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceInitiator;

public class StatisticsInitiator implements SessionFactoryServiceInitiator<StatisticsImplementor>
{
    private static final CoreMessageLogger LOG;
    public static final StatisticsInitiator INSTANCE;
    
    @Override
    public Class<StatisticsImplementor> getServiceInitiated() {
        return StatisticsImplementor.class;
    }
    
    @Override
    public StatisticsImplementor initiateService(final SessionFactoryServiceInitiatorContext context) {
        final Object configValue = context.getServiceRegistry().requireService(ConfigurationService.class).getSettings().get("hibernate.stats.factory");
        return this.initiateServiceInternal(context.getSessionFactory(), configValue, context.getServiceRegistry());
    }
    
    private StatisticsImplementor initiateServiceInternal(final SessionFactoryImplementor sessionFactory, final Object configValue, final ServiceRegistryImplementor registry) {
        StatisticsFactory statisticsFactory;
        if (configValue == null) {
            statisticsFactory = null;
        }
        else if (configValue instanceof StatisticsFactory) {
            statisticsFactory = (StatisticsFactory)configValue;
        }
        else {
            final ClassLoaderService classLoaderService = registry.requireService(ClassLoaderService.class);
            try {
                statisticsFactory = classLoaderService.classForName(configValue.toString()).newInstance();
            }
            catch (final HibernateException e) {
                throw e;
            }
            catch (final Exception e2) {
                throw new HibernateException("Unable to instantiate specified StatisticsFactory implementation [" + configValue, (Throwable)e2);
            }
        }
        StatisticsImplementor statistics;
        if (statisticsFactory == null) {
            statistics = new StatisticsImpl(sessionFactory);
        }
        else {
            statistics = statisticsFactory.buildStatistics(sessionFactory);
        }
        final boolean enabled = sessionFactory.getSessionFactoryOptions().isStatisticsEnabled();
        statistics.setStatisticsEnabled(enabled);
        StatisticsInitiator.LOG.debugf("Statistics initialized [enabled=%s]", (Object)enabled);
        return statistics;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, StatisticsInitiator.class.getName());
        INSTANCE = new StatisticsInitiator();
    }
}
