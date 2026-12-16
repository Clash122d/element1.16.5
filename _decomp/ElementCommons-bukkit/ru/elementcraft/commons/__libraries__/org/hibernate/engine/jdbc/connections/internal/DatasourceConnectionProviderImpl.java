// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.DatabaseConnectionInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.sql.SQLException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.UnknownUnwrapTypeException;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.InjectService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.spi.JndiService;
import javax.sql.DataSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Stoppable;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.Configurable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.ConnectionProvider;

public class DatasourceConnectionProviderImpl implements ConnectionProvider, Configurable, Stoppable
{
    private DataSource dataSource;
    private String user;
    private String pass;
    private boolean useCredentials;
    private JndiService jndiService;
    private String dataSourceJndiName;
    private boolean available;
    
    public DataSource getDataSource() {
        return this.dataSource;
    }
    
    public void setDataSource(final DataSource dataSource) {
        this.dataSource = dataSource;
    }
    
    @InjectService(required = false)
    public void setJndiService(final JndiService jndiService) {
        this.jndiService = jndiService;
    }
    
    @Override
    public boolean isUnwrappableAs(final Class<?> unwrapType) {
        return ConnectionProvider.class.equals(unwrapType) || DatasourceConnectionProviderImpl.class.isAssignableFrom(unwrapType) || DataSource.class.isAssignableFrom(unwrapType);
    }
    
    @Override
    public <T> T unwrap(final Class<T> unwrapType) {
        if (ConnectionProvider.class.equals(unwrapType) || DatasourceConnectionProviderImpl.class.isAssignableFrom(unwrapType)) {
            return (T)this;
        }
        if (DataSource.class.isAssignableFrom(unwrapType)) {
            return (T)this.getDataSource();
        }
        throw new UnknownUnwrapTypeException(unwrapType);
    }
    
    @Override
    public void configure(final Map<String, Object> configValues) {
        if (this.dataSource == null) {
            final Object dataSourceSetting = configValues.get("hibernate.connection.datasource");
            if (dataSourceSetting instanceof DataSource) {
                this.dataSource = (DataSource)dataSourceSetting;
            }
            else {
                final String dataSourceJndiName = (String)dataSourceSetting;
                if (dataSourceJndiName == null) {
                    throw new HibernateException("DataSource to use was not injected nor specified by [hibernate.connection.datasource] configuration property");
                }
                this.dataSourceJndiName = dataSourceJndiName;
                if (this.jndiService == null) {
                    throw new HibernateException("Unable to locate JndiService to lookup Datasource");
                }
                this.dataSource = (DataSource)this.jndiService.locate(dataSourceJndiName);
            }
        }
        if (this.dataSource == null) {
            throw new HibernateException("Unable to determine appropriate DataSource to use");
        }
        this.user = configValues.get("hibernate.connection.username");
        this.pass = configValues.get("hibernate.connection.password");
        this.useCredentials = (this.user != null || this.pass != null);
        this.available = true;
    }
    
    @Override
    public void stop() {
        this.available = false;
        this.dataSource = null;
    }
    
    @Override
    public Connection getConnection() throws SQLException {
        if (!this.available) {
            throw new HibernateException("Provider is closed");
        }
        return this.useCredentials ? this.dataSource.getConnection(this.user, this.pass) : this.dataSource.getConnection();
    }
    
    @Override
    public void closeConnection(final Connection connection) throws SQLException {
        connection.close();
    }
    
    @Override
    public boolean supportsAggressiveRelease() {
        return true;
    }
    
    @Override
    public DatabaseConnectionInfo getDatabaseConnectionInfo(final Dialect dialect) {
        return new DatabaseConnectionInfoImpl("Connecting through datasource '" + ((this.dataSourceJndiName != null) ? this.dataSourceJndiName : this.dataSource), (String)null, dialect.getVersion(), (String)null, (String)null, (Integer)null, (Integer)null);
    }
}
