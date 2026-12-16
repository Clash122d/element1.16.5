// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.jdbc.spring;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableUtils;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.BaseDaoImpl;
import java.sql.SQLException;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.DatabaseTableConfig;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;

public class TableCreator
{
    public static final String AUTO_CREATE_TABLES = "ormlite.auto.create.tables";
    public static final String AUTO_DROP_TABLES = "ormlite.auto.drop.tables";
    private ConnectionSource connectionSource;
    private List<Dao<?, ?>> configuredDaos;
    private Set<DatabaseTableConfig<?>> createdClasses;
    
    public TableCreator() {
        this.createdClasses = new HashSet<DatabaseTableConfig<?>>();
    }
    
    public TableCreator(final ConnectionSource connectionSource, final List<Dao<?, ?>> configuredDaos) {
        this.createdClasses = new HashSet<DatabaseTableConfig<?>>();
        this.connectionSource = connectionSource;
        this.configuredDaos = configuredDaos;
    }
    
    public void maybeCreateTables() throws SQLException {
        this.initialize();
    }
    
    public void initialize() throws SQLException {
        if (!Boolean.parseBoolean(System.getProperty("ormlite.auto.create.tables"))) {
            return;
        }
        if (this.configuredDaos == null) {
            throw new SQLException("configuredDaos was not set in " + this.getClass().getSimpleName());
        }
        for (final Dao<?, ?> dao : this.configuredDaos) {
            final Class<?> clazz = dao.getDataClass();
            try {
                DatabaseTableConfig<?> tableConfig = null;
                if (dao instanceof BaseDaoImpl) {
                    tableConfig = ((BaseDaoImpl)dao).getTableConfig();
                }
                if (tableConfig == null) {
                    tableConfig = DatabaseTableConfig.fromClass(this.connectionSource.getDatabaseType(), clazz);
                }
                TableUtils.createTable(this.connectionSource, tableConfig);
                this.createdClasses.add(tableConfig);
            }
            catch (final Exception e) {
                System.err.println("Was unable to auto-create table for " + clazz);
                e.printStackTrace();
            }
        }
    }
    
    public void maybeDropTables() {
        this.destroy();
    }
    
    public void destroy() {
        if (!Boolean.parseBoolean(System.getProperty("ormlite.auto.drop.tables"))) {
            return;
        }
        for (final DatabaseTableConfig<?> tableConfig : this.createdClasses) {
            try {
                TableUtils.dropTable(this.connectionSource, tableConfig, false);
            }
            catch (final Exception e) {
                System.err.println("Was unable to auto-drop table for " + tableConfig.getDataClass());
                e.printStackTrace();
            }
        }
        this.createdClasses.clear();
    }
    
    public void setConnectionSource(final ConnectionSource dataSource) {
        this.connectionSource = dataSource;
    }
    
    public void setConfiguredDaos(final List<Dao<?, ?>> configuredDaos) {
        this.configuredDaos = configuredDaos;
    }
}
