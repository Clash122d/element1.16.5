// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.storage.managers;

import java.sql.SQLException;
import java.sql.Connection;
import java.io.IOException;
import java.util.logging.Level;
import java.io.File;
import com.dbsoftwares.djp.DonatorJoinCore;
import com.dbsoftwares.djp.storage.AbstractStorageManager;

public class H2StorageManager extends HikariStorageManager
{
    public H2StorageManager() {
        super(StorageType.H2, DonatorJoinCore.getInstance().getConfiguration().getSection("storage"));
        final File database = new File(DonatorJoinCore.getInstance().getDataFolder(), "h2-storage.db");
        try {
            if (!database.exists() && !database.createNewFile()) {
                return;
            }
        }
        catch (final IOException e) {
            DonatorJoinCore.getInstance().getLogger().log(Level.SEVERE, "An error occured: ", e);
        }
        this.config.addDataSourceProperty("url", "jdbc:h2:./" + database.getPath());
        this.setupDataSource();
    }
    
    @Override
    protected String getDataSourceClass() {
        return "ru.elementcraft.commons.__libraries__.h2.jdbcx.JdbcDataSource";
    }
    
    @Override
    public Connection getConnection() throws SQLException {
        return this.dataSource.getConnection();
    }
}
