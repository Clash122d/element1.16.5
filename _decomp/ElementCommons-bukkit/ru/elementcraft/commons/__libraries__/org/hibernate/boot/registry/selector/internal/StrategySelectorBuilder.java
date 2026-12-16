// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.jaxb.JaxbXmlFormatMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.jackson.JacksonXmlFormatMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.jakartajson.JsonBJsonFormatMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.jackson.JacksonJsonFormatMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.internal.SimpleCacheKeysFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.internal.DefaultCacheKeysFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.CacheKeysFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ColumnOrderingStrategyLegacy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ColumnOrderingStrategyStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ColumnOrderingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.LegacyNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.SingleNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.StandardNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.ImplicitDatabaseObjectNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategyComponentPathImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategyLegacyHbmImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategyLegacyJpaImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategyJpaCompliantImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitNamingStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.PersistentTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.LocalTemporaryTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.GlobalTemporaryTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.cte.CteMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.PersistentTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.LocalTemporaryTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable.GlobalTemporaryTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.cte.CteInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jta.internal.JtaTransactionCoordinatorBuilderImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.internal.JdbcResourceLocalTransactionCoordinatorBuilderImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.TransactionCoordinatorBuilder;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.StrategyRegistrationProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.DialectSelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelectionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.SimpleStrategyRegistrationImpl;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.StrategyRegistration;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class StrategySelectorBuilder
{
    private static final Logger log;
    private final List<StrategyRegistration<?>> explicitStrategyRegistrations;
    
    public StrategySelectorBuilder() {
        this.explicitStrategyRegistrations = new ArrayList<StrategyRegistration<?>>();
    }
    
    public <T> void addExplicitStrategyRegistration(final Class<T> strategy, final Class<? extends T> implementation, final String name) {
        this.addExplicitStrategyRegistration(new SimpleStrategyRegistrationImpl<Object>((Class<Object>)strategy, implementation, new String[] { name }));
    }
    
    public <T> void addExplicitStrategyRegistration(final StrategyRegistration<T> strategyRegistration) {
        if (!strategyRegistration.getStrategyRole().isInterface() && StrategySelectorBuilder.log.isDebugEnabled()) {
            StrategySelectorBuilder.log.debugf("Registering non-interface strategy : %s", strategyRegistration.getStrategyRole().getName());
        }
        if (!strategyRegistration.getStrategyRole().isAssignableFrom(strategyRegistration.getStrategyImplementation())) {
            throw new StrategySelectionException("Implementation class [" + strategyRegistration.getStrategyImplementation().getName() + "] does not implement strategy interface [" + strategyRegistration.getStrategyRole().getName());
        }
        this.explicitStrategyRegistrations.add(strategyRegistration);
    }
    
    public StrategySelector buildSelector(final ClassLoaderService classLoaderService) {
        final StrategySelectorImpl strategySelector = new StrategySelectorImpl(classLoaderService);
        strategySelector.registerStrategyLazily(Dialect.class, new AggregatedDialectSelector(classLoaderService.loadJavaServices(DialectSelector.class)));
        strategySelector.registerStrategyLazily(JtaPlatform.class, new DefaultJtaPlatformSelector());
        addTransactionCoordinatorBuilders(strategySelector);
        addSqmMultiTableInsertStrategies(strategySelector);
        addSqmMultiTableMutationStrategies(strategySelector);
        addImplicitNamingStrategies(strategySelector);
        addColumnOrderingStrategies(strategySelector);
        addCacheKeysFactories(strategySelector);
        addJsonFormatMappers(strategySelector);
        addXmlFormatMappers(strategySelector);
        for (final StrategyRegistrationProvider provider : classLoaderService.loadJavaServices(StrategyRegistrationProvider.class)) {
            for (final StrategyRegistration<?> discoveredStrategyRegistration : provider.getStrategyRegistrations()) {
                this.applyFromStrategyRegistration(strategySelector, discoveredStrategyRegistration);
            }
        }
        for (final StrategyRegistration<?> explicitStrategyRegistration : this.explicitStrategyRegistrations) {
            this.applyFromStrategyRegistration(strategySelector, explicitStrategyRegistration);
        }
        return strategySelector;
    }
    
    private <T> void applyFromStrategyRegistration(final StrategySelectorImpl strategySelector, final StrategyRegistration<T> strategyRegistration) {
        for (final String name : strategyRegistration.getSelectorNames()) {
            strategySelector.registerStrategyImplementor(strategyRegistration.getStrategyRole(), name, strategyRegistration.getStrategyImplementation());
        }
    }
    
    private static void addTransactionCoordinatorBuilders(final StrategySelectorImpl strategySelector) {
        strategySelector.registerStrategyImplementor(TransactionCoordinatorBuilder.class, "jdbc", JdbcResourceLocalTransactionCoordinatorBuilderImpl.class);
        strategySelector.registerStrategyImplementor(TransactionCoordinatorBuilder.class, "jta", JtaTransactionCoordinatorBuilderImpl.class);
        strategySelector.registerStrategyImplementor(TransactionCoordinatorBuilder.class, "ru.elementcraft.commons.__libraries__.org.hibernate.transaction.JDBCTransactionFactory", JdbcResourceLocalTransactionCoordinatorBuilderImpl.class);
        strategySelector.registerStrategyImplementor(TransactionCoordinatorBuilder.class, "ru.elementcraft.commons.__libraries__.org.hibernate.transaction.JTATransactionFactory", JtaTransactionCoordinatorBuilderImpl.class);
        strategySelector.registerStrategyImplementor(TransactionCoordinatorBuilder.class, "ru.elementcraft.commons.__libraries__.org.hibernate.transaction.CMTTransactionFactory", JtaTransactionCoordinatorBuilderImpl.class);
    }
    
    private static void addSqmMultiTableInsertStrategies(final StrategySelectorImpl strategySelector) {
        strategySelector.registerStrategyImplementor(SqmMultiTableInsertStrategy.class, "cte", CteInsertStrategy.class);
        strategySelector.registerStrategyImplementor(SqmMultiTableInsertStrategy.class, "global_temporary", GlobalTemporaryTableInsertStrategy.class);
        strategySelector.registerStrategyImplementor(SqmMultiTableInsertStrategy.class, "local_temporary", LocalTemporaryTableInsertStrategy.class);
        strategySelector.registerStrategyImplementor(SqmMultiTableInsertStrategy.class, "persistent", PersistentTableInsertStrategy.class);
    }
    
    private static void addSqmMultiTableMutationStrategies(final StrategySelectorImpl strategySelector) {
        strategySelector.registerStrategyImplementor(SqmMultiTableMutationStrategy.class, "cte", CteMutationStrategy.class);
        strategySelector.registerStrategyImplementor(SqmMultiTableMutationStrategy.class, "global_temporary", GlobalTemporaryTableMutationStrategy.class);
        strategySelector.registerStrategyImplementor(SqmMultiTableMutationStrategy.class, "local_temporary", LocalTemporaryTableMutationStrategy.class);
        strategySelector.registerStrategyImplementor(SqmMultiTableMutationStrategy.class, "persistent", PersistentTableMutationStrategy.class);
    }
    
    private static void addImplicitNamingStrategies(final StrategySelectorImpl strategySelector) {
        strategySelector.registerStrategyImplementor(ImplicitNamingStrategy.class, "default", ImplicitNamingStrategyJpaCompliantImpl.class);
        strategySelector.registerStrategyImplementor(ImplicitNamingStrategy.class, "jpa", ImplicitNamingStrategyJpaCompliantImpl.class);
        strategySelector.registerStrategyImplementor(ImplicitNamingStrategy.class, "legacy-jpa", ImplicitNamingStrategyLegacyJpaImpl.class);
        strategySelector.registerStrategyImplementor(ImplicitNamingStrategy.class, "legacy-hbm", ImplicitNamingStrategyLegacyHbmImpl.class);
        strategySelector.registerStrategyImplementor(ImplicitNamingStrategy.class, "component-path", ImplicitNamingStrategyComponentPathImpl.class);
        strategySelector.registerStrategyImplementor(ImplicitDatabaseObjectNamingStrategy.class, "standard", StandardNamingStrategy.class);
        strategySelector.registerStrategyImplementor(ImplicitDatabaseObjectNamingStrategy.class, "single", SingleNamingStrategy.class);
        strategySelector.registerStrategyImplementor(ImplicitDatabaseObjectNamingStrategy.class, "legacy", LegacyNamingStrategy.class);
    }
    
    private static void addColumnOrderingStrategies(final StrategySelectorImpl strategySelector) {
        strategySelector.registerStrategyImplementor(ColumnOrderingStrategy.class, "default", ColumnOrderingStrategyStandard.class);
        strategySelector.registerStrategyImplementor(ColumnOrderingStrategy.class, "legacy", ColumnOrderingStrategyLegacy.class);
    }
    
    private static void addCacheKeysFactories(final StrategySelectorImpl strategySelector) {
        strategySelector.registerStrategyImplementor(CacheKeysFactory.class, "default", DefaultCacheKeysFactory.class);
        strategySelector.registerStrategyImplementor(CacheKeysFactory.class, "simple", SimpleCacheKeysFactory.class);
    }
    
    private static void addJsonFormatMappers(final StrategySelectorImpl strategySelector) {
        strategySelector.registerStrategyImplementor(FormatMapper.class, "jackson", JacksonJsonFormatMapper.class);
        strategySelector.registerStrategyImplementor(FormatMapper.class, "jsonb", JsonBJsonFormatMapper.class);
    }
    
    private static void addXmlFormatMappers(final StrategySelectorImpl strategySelector) {
        strategySelector.registerStrategyImplementor(FormatMapper.class, "jackson-xml", JacksonXmlFormatMapper.class);
        strategySelector.registerStrategyImplementor(FormatMapper.class, "jaxb", JaxbXmlFormatMapper.class);
    }
    
    static {
        log = Logger.getLogger(StrategySelectorBuilder.class);
    }
}
