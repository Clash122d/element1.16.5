// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.storage.managers;

import java.sql.SQLException;
import java.sql.Connection;
import com.dbsoftwares.djp.DonatorJoinCore;
import com.dbsoftwares.djp.storage.AbstractStorageManager;

public class MySQLStorageManager extends HikariStorageManager
{
    public MySQLStorageManager() {
        super(StorageType.MYSQL, DonatorJoinCore.getInstance().getConfiguration().getSection("storage"));
        this.setupDataSource();
    }
    
    @Override
    protected String getDataSourceClass() {
        return "com.mysql.jdbc.jdbc2.optional.MysqlDataSource";
    }
    
    @Override
    public Connection getConnection() throws SQLException {
        return this.dataSource.getConnection();
    }
}
