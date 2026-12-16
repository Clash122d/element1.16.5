// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal.DatabaseConnectionInfoImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import javax.naming.Context;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.spi.JndiService;
import javax.sql.DataSource;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Stoppable;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryAwareService;

public class DataSourceBasedMultiTenantConnectionProviderImpl<T> extends AbstractDataSourceBasedMultiTenantConnectionProviderImpl<T> implements ServiceRegistryAwareService, Stoppable
{
    private Map<T, DataSource> dataSourceMap;
    private JndiService jndiService;
    private T tenantIdentifierForAny;
    private String baseJndiNamespace;
    
    @Override
    protected DataSource selectAnyDataSource() {
        return this.selectDataSource(this.tenantIdentifierForAny);
    }
    
    @Override
    protected DataSource selectDataSource(final T tenantIdentifier) {
        DataSource dataSource = this.dataSourceMap().get(tenantIdentifier);
        if (dataSource == null) {
            dataSource = (DataSource)this.jndiService.locate(this.baseJndiNamespace + "/" + tenantIdentifier);
            this.dataSourceMap().put(tenantIdentifier, dataSource);
        }
        return dataSource;
    }
    
    private Map<T, DataSource> dataSourceMap() {
        if (this.dataSourceMap == null) {
            this.dataSourceMap = new ConcurrentHashMap<T, DataSource>();
        }
        return this.dataSourceMap;
    }
    
    @Override
    public void injectServices(final ServiceRegistryImplementor serviceRegistry) {
        final Object dataSourceConfigValue = serviceRegistry.requireService(ConfigurationService.class).getSettings().get("hibernate.connection.datasource");
        if (!(dataSourceConfigValue instanceof String)) {
            throw new HibernateException("Improper set up of DataSourceBasedMultiTenantConnectionProviderImpl");
        }
        final String jndiName = (String)dataSourceConfigValue;
        this.jndiService = serviceRegistry.getService(JndiService.class);
        if (this.jndiService == null) {
            throw new HibernateException("Could not locate JndiService from DataSourceBasedMultiTenantConnectionProviderImpl");
        }
        final Object namedObject = this.jndiService.locate(jndiName);
        if (namedObject == null) {
            throw new HibernateException("JNDI name [" + jndiName + "] could not be resolved");
        }
        if (namedObject instanceof DataSource) {
            final int loc = jndiName.lastIndexOf(47);
            this.baseJndiNamespace = jndiName.substring(0, loc);
            this.tenantIdentifierForAny = (T)jndiName.substring(loc + 1);
            this.dataSourceMap().put(this.tenantIdentifierForAny, (DataSource)namedObject);
        }
        else {
            if (!(namedObject instanceof Context)) {
                throw new HibernateException("Unknown object type [" + namedObject.getClass().getName() + "] found in JNDI location [" + jndiName);
            }
            this.baseJndiNamespace = jndiName;
            this.tenantIdentifierForAny = (T)serviceRegistry.requireService(ConfigurationService.class).getSettings().get("hibernate.multi_tenant.datasource.identifier_for_any");
            if (this.tenantIdentifierForAny == null) {
                throw new HibernateException("JNDI name named a Context, but tenant identifier to use for ANY was not specified");
            }
        }
    }
    
    @Override
    public void stop() {
        if (this.dataSourceMap != null) {
            this.dataSourceMap.clear();
            this.dataSourceMap = null;
        }
    }
    
    @Override
    public DatabaseConnectionInfo getDatabaseConnectionInfo(final Dialect dialect) {
        return new DatabaseConnectionInfoImpl("Multi-tenant - " + this.tenantIdentifierForAny, (String)null, dialect.getVersion(), (String)null, (String)null, (Integer)null, (Integer)null);
    }
}
