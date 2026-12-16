// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.internal;

import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelectionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DialectLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfoSource;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryAwareService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectFactory;

public class DialectFactoryImpl implements DialectFactory, ServiceRegistryAwareService
{
    private static final Set<String> LEGACY_DIALECTS;
    private StrategySelector strategySelector;
    private DialectResolver dialectResolver;
    
    @Override
    public void injectServices(final ServiceRegistryImplementor serviceRegistry) {
        this.strategySelector = serviceRegistry.getService(StrategySelector.class);
        this.dialectResolver = serviceRegistry.getService(DialectResolver.class);
    }
    
    public void setDialectResolver(final DialectResolver dialectResolver) {
        this.dialectResolver = dialectResolver;
    }
    
    @Override
    public Dialect buildDialect(final Map<String, Object> configValues, final DialectResolutionInfoSource resolutionInfoSource) throws HibernateException {
        final Object dialectReference = configValues.get("hibernate.dialect");
        final Dialect dialect = this.isEmpty(dialectReference) ? this.determineDialect(resolutionInfoSource) : this.constructDialect(dialectReference, resolutionInfoSource);
        logSelectedDialect(dialect);
        return dialect;
    }
    
    private static void logSelectedDialect(final Dialect dialect) {
        DialectLogging.DIALECT_MESSAGE_LOGGER.usingDialect(dialect);
        final Class<? extends Dialect> dialectClass = dialect.getClass();
        if (dialectClass.isAnnotationPresent(Deprecated.class)) {
            final Class<?> superDialectClass = dialectClass.getSuperclass();
            if (!superDialectClass.isAnnotationPresent(Deprecated.class) && !superDialectClass.equals(Dialect.class)) {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedDialect(dialectClass.getSimpleName(), superDialectClass.getName());
            }
            else {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedDialect(dialectClass.getSimpleName());
            }
        }
    }
    
    private boolean isEmpty(final Object dialectReference) {
        return dialectReference == null || (dialectReference instanceof String && StringHelper.isEmpty((String)dialectReference));
    }
    
    private Dialect constructDialect(final Object dialectReference, final DialectResolutionInfoSource resolutionInfoSource) {
        try {
            final Dialect dialect = this.strategySelector.resolveStrategy(Dialect.class, dialectReference, (Dialect)null, dialectClass -> {
                try {
                    try {
                        if (resolutionInfoSource != null) {
                            return dialectClass.getConstructor(DialectResolutionInfo.class).newInstance(resolutionInfoSource.getDialectResolutionInfo());
                        }
                    }
                    catch (final NoSuchMethodException ex) {}
                    return dialectClass.newInstance();
                }
                catch (final InstantiationException | IllegalAccessException | InvocationTargetException e4) {
                    new StrategySelectionException(String.format("Could not instantiate named dialect class [%s]", dialectClass.getName()), e4);
                    throw;
                }
            });
            if (dialect == null) {
                throw new HibernateException("Unable to construct requested dialect [" + dialectReference);
            }
            if (Dialect.class.getPackage() == dialect.getClass().getPackage()) {
                DeprecationLogger.DEPRECATION_LOGGER.automaticDialect(dialect.getClass().getSimpleName());
            }
            return dialect;
        }
        catch (final StrategySelectionException e) {
            final String dialectFqn = dialectReference.toString();
            if (DialectFactoryImpl.LEGACY_DIALECTS.contains(dialectFqn)) {
                throw new StrategySelectionException("Couldn't load the dialect class for the 'hibernate.dialect' [" + dialectFqn + "], because the application is missing a dependency on the hibernate-community-dialects module. Hibernate 6.2 dropped support for database versions that are unsupported by vendors  and code for old versions was moved to the hibernate-community-dialects module. For further information, read https://in.relation.to/2023/02/15/hibernate-orm-62-db-version-support/", (Throwable)e);
            }
            throw e;
        }
        catch (final HibernateException e2) {
            throw e2;
        }
        catch (final Exception e3) {
            throw new HibernateException("Unable to construct requested dialect [" + dialectReference, (Throwable)e3);
        }
    }
    
    private Dialect determineDialect(final DialectResolutionInfoSource resolutionInfoSource) {
        if (resolutionInfoSource == null) {
            throw new HibernateException("Unable to determine Dialect without JDBC metadata (please set 'jakarta.persistence.jdbc.url' for common cases or 'hibernate.dialect' when a custom Dialect implementation must be provided)");
        }
        final DialectResolutionInfo info = resolutionInfoSource.getDialectResolutionInfo();
        final Dialect dialect = this.dialectResolver.resolveDialect(info);
        if (dialect == null) {
            throw new HibernateException("Unable to determine Dialect for " + info.getDatabaseName() + " " + info.getDatabaseMajorVersion() + "." + info.getDatabaseMinorVersion() + " (please set 'hibernate.dialect' or register a Dialect resolver)");
        }
        return dialect;
    }
    
    static {
        LEGACY_DIALECTS = Set.of(new String[] { "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.DB297Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.DB2390Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.DB2390V8Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.DerbyTenFiveDialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.DerbyTenSevenDialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.DerbyTenSixDialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.MariaDB10Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.MariaDB53Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.MariaDB102Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.MySQL5Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.MySQL55Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.Oracle8iDialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.Oracle9iDialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.Oracle10gDialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.PostgreSQL9Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.PostgreSQL81Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.PostgreSQL82Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.PostgreSQL91Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.PostgreSQL92Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.PostgreSQL93Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.PostgreSQL94Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.PostgreSQL95Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.SQLServer2005Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.Sybase11Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.SybaseASE15Dialect", "ru.elementcraft.commons.__libraries__.org.hibernate.community.dialect.SybaseASE157Dialect" });
    }
}
