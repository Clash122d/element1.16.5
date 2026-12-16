// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import java.sql.Connection;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTableHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.StandardConverters;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public abstract class PersistentTableStrategy
{
    private static final Logger log;
    public static final String SHORT_NAME = "persistent";
    public static final String CREATE_ID_TABLES = "hibernate.query.mutation_strategy.persistent.create_tables";
    public static final String DROP_ID_TABLES = "hibernate.query.mutation_strategy.persistent.drop_tables";
    public static final String SCHEMA = "hibernate.query.mutation_strategy.persistent.schema";
    public static final String CATALOG = "hibernate.query.mutation_strategy.persistent.catalog";
    private final TemporaryTable temporaryTable;
    private final SessionFactoryImplementor sessionFactory;
    private boolean prepared;
    private boolean dropIdTables;
    
    public PersistentTableStrategy(final TemporaryTable temporaryTable, final SessionFactoryImplementor sessionFactory) {
        this.temporaryTable = temporaryTable;
        this.sessionFactory = sessionFactory;
        if (sessionFactory.getJdbcServices().getDialect().getTemporaryTableAfterUseAction() == AfterUseAction.DROP) {
            throw new IllegalArgumentException("Persistent ID tables cannot use AfterUseAction.DROP : " + temporaryTable.getTableExpression());
        }
    }
    
    public EntityMappingType getEntityDescriptor() {
        return this.getTemporaryTable().getEntityDescriptor();
    }
    
    public void prepare(final MappingModelCreationProcess mappingModelCreationProcess, final JdbcConnectionAccess connectionAccess) {
        if (this.prepared) {
            return;
        }
        this.prepared = true;
        final ConfigurationService configService = mappingModelCreationProcess.getCreationContext().getBootstrapContext().getServiceRegistry().requireService(ConfigurationService.class);
        final boolean createIdTables = configService.getSetting("hibernate.query.mutation_strategy.persistent.create_tables", StandardConverters.BOOLEAN, true);
        if (!createIdTables) {
            return;
        }
        PersistentTableStrategy.log.debugf("Creating persistent ID table : %s", this.getTemporaryTable().getTableExpression());
        final TemporaryTableHelper.TemporaryTableCreationWork temporaryTableCreationWork = new TemporaryTableHelper.TemporaryTableCreationWork(this.getTemporaryTable(), this.sessionFactory);
        Connection connection;
        try {
            connection = connectionAccess.obtainConnection();
        }
        catch (final UnsupportedOperationException e) {
            PersistentTableStrategy.log.debug("Unable to obtain JDBC connection; assuming ID tables already exist or wont be needed");
            return;
        }
        catch (final SQLException e2) {
            PersistentTableStrategy.log.error("Unable obtain JDBC Connection", e2);
            return;
        }
        try {
            temporaryTableCreationWork.execute(connection);
            this.dropIdTables = configService.getSetting("hibernate.query.mutation_strategy.persistent.drop_tables", StandardConverters.BOOLEAN, false);
        }
        finally {
            try {
                connectionAccess.releaseConnection(connection);
            }
            catch (final SQLException ex) {}
        }
    }
    
    public void release(final SessionFactoryImplementor sessionFactory, final JdbcConnectionAccess connectionAccess) {
        if (!this.dropIdTables) {
            return;
        }
        this.dropIdTables = false;
        final TemporaryTable temporaryTable = this.getTemporaryTable();
        PersistentTableStrategy.log.debugf("Dropping persistent ID table : %s", temporaryTable.getTableExpression());
        final TemporaryTableHelper.TemporaryTableDropWork temporaryTableDropWork = new TemporaryTableHelper.TemporaryTableDropWork(temporaryTable, sessionFactory);
        Connection connection;
        try {
            connection = connectionAccess.obtainConnection();
        }
        catch (final UnsupportedOperationException e) {
            PersistentTableStrategy.log.debugf("Unable to obtain JDBC connection; unable to drop persistent ID table : %s", temporaryTable.getTableExpression());
            return;
        }
        catch (final SQLException e2) {
            PersistentTableStrategy.log.error("Unable obtain JDBC Connection", e2);
            return;
        }
        try {
            temporaryTableDropWork.execute(connection);
        }
        finally {
            try {
                connectionAccess.releaseConnection(connection);
            }
            catch (final SQLException ex) {}
        }
    }
    
    public TemporaryTable getTemporaryTable() {
        return this.temporaryTable;
    }
    
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    static {
        log = Logger.getLogger(PersistentTableStrategy.class);
    }
}
