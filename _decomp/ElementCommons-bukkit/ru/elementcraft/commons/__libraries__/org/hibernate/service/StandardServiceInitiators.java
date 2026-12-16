// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.BatchLoaderFactoryInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.internal.ParameterMarkerStrategyInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.SqmMultiTableMutationStrategyProviderInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesMappingProducerProviderInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.internal.EntityCopyObserverFactoryInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistryInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.internal.TransactionCoordinatorBuilderInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.internal.RegionFactoryInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.internal.SessionFactoryServiceRegistryFactoryInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.JtaPlatformInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.JtaPlatformResolverInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.cursor.internal.RefCursorSupportInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.JdbcServicesInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.SqlStatementLoggerInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal.BatchBuilderInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.MutationExecutorServiceInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.internal.DialectFactoryInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.internal.DialectResolverInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal.MultiTenantConnectionProviderInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal.ConnectionProviderInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal.PersisterFactoryInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.internal.PersisterClassResolverInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.internal.JndiServiceInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.internal.JdbcEnvironmentInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.SchemaManagementToolInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.script.SqlScriptExtractorInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyResolverInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.internal.ConfigurationServiceInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.internal.CfgXmlAccessServiceInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.ProxyFactoryFactoryInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.BytecodeProviderInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.internal.StandardIdentifierGeneratorFactoryInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.DefaultSessionFactoryBuilderInitiator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;
import java.util.List;

public final class StandardServiceInitiators
{
    public static final List<StandardServiceInitiator<?>> LIST;
    
    private StandardServiceInitiators() {
    }
    
    private static List<StandardServiceInitiator<?>> buildStandardServiceInitiatorList() {
        final ArrayList<StandardServiceInitiator<?>> serviceInitiators = new ArrayList<StandardServiceInitiator<?>>();
        serviceInitiators.add(DefaultSessionFactoryBuilderInitiator.INSTANCE);
        serviceInitiators.add(StandardIdentifierGeneratorFactoryInitiator.INSTANCE);
        serviceInitiators.add(BytecodeProviderInitiator.INSTANCE);
        serviceInitiators.add(ProxyFactoryFactoryInitiator.INSTANCE);
        serviceInitiators.add(CfgXmlAccessServiceInitiator.INSTANCE);
        serviceInitiators.add(ConfigurationServiceInitiator.INSTANCE);
        serviceInitiators.add(PropertyAccessStrategyResolverInitiator.INSTANCE);
        serviceInitiators.add(SqlScriptExtractorInitiator.INSTANCE);
        serviceInitiators.add(SchemaManagementToolInitiator.INSTANCE);
        serviceInitiators.add(JdbcEnvironmentInitiator.INSTANCE);
        serviceInitiators.add(JndiServiceInitiator.INSTANCE);
        serviceInitiators.add(PersisterClassResolverInitiator.INSTANCE);
        serviceInitiators.add(PersisterFactoryInitiator.INSTANCE);
        serviceInitiators.add(ConnectionProviderInitiator.INSTANCE);
        serviceInitiators.add(MultiTenantConnectionProviderInitiator.INSTANCE);
        serviceInitiators.add(DialectResolverInitiator.INSTANCE);
        serviceInitiators.add(DialectFactoryInitiator.INSTANCE);
        serviceInitiators.add(MutationExecutorServiceInitiator.INSTANCE);
        serviceInitiators.add(BatchBuilderInitiator.INSTANCE);
        serviceInitiators.add(SqlStatementLoggerInitiator.INSTANCE);
        serviceInitiators.add(JdbcServicesInitiator.INSTANCE);
        serviceInitiators.add(RefCursorSupportInitiator.INSTANCE);
        serviceInitiators.add(JtaPlatformResolverInitiator.INSTANCE);
        serviceInitiators.add(JtaPlatformInitiator.INSTANCE);
        serviceInitiators.add(SessionFactoryServiceRegistryFactoryInitiator.INSTANCE);
        serviceInitiators.add(RegionFactoryInitiator.INSTANCE);
        serviceInitiators.add(TransactionCoordinatorBuilderInitiator.INSTANCE);
        serviceInitiators.add(ManagedBeanRegistryInitiator.INSTANCE);
        serviceInitiators.add(EntityCopyObserverFactoryInitiator.INSTANCE);
        serviceInitiators.add(JdbcValuesMappingProducerProviderInitiator.INSTANCE);
        serviceInitiators.add(SqmMultiTableMutationStrategyProviderInitiator.INSTANCE);
        serviceInitiators.add(ParameterMarkerStrategyInitiator.INSTANCE);
        serviceInitiators.add(BatchLoaderFactoryInitiator.INSTANCE);
        serviceInitiators.trimToSize();
        return Collections.unmodifiableList((List<? extends StandardServiceInitiator<?>>)serviceInitiators);
    }
    
    static {
        LIST = buildStandardServiceInitiatorList();
    }
}
