// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.storage;

import com.dbsoftwares.djp.storage.managers.FileStorageManager;
import com.dbsoftwares.djp.storage.managers.H2StorageManager;
import com.dbsoftwares.djp.storage.managers.SQLiteStorageManager;
import com.dbsoftwares.djp.storage.managers.MySQLStorageManager;
import java.sql.SQLException;
import com.dbsoftwares.djp.user.User;
import java.util.UUID;
import java.sql.Statement;
import java.sql.Connection;
import java.io.InputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import com.dbsoftwares.djp.DonatorJoinCore;

public abstract class AbstractStorageManager
{
    private static AbstractStorageManager manager;
    private StorageType type;
    
    public AbstractStorageManager(final StorageType type) {
        AbstractStorageManager.manager = this;
        this.type = type;
    }
    
    public String getName() {
        return this.type.getName();
    }
    
    public void initializeStorage() throws Exception {
        if (!this.type.hasSchema()) {
            return;
        }
        try (final InputStream is = DonatorJoinCore.getInstance().getResource(this.type.getSchema())) {
            if (is == null) {
                throw new Exception("Could not find schema for " + this.type.toString() + ": " + this.type.getSchema());
            }
            try (final BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
                 final Connection connection = this.getConnection();
                 final Statement st = connection.createStatement()) {
                StringBuilder builder = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    builder.append(line);
                    if (line.endsWith(";")) {
                        builder.deleteCharAt(builder.length() - 1);
                        final String statement = builder.toString().trim();
                        if (!statement.isEmpty()) {
                            st.executeUpdate(statement);
                        }
                        builder = new StringBuilder();
                    }
                }
            }
        }
    }
    
    public abstract boolean exists(final UUID uuid);
    
    public abstract boolean isToggled(final UUID uuid);
    
    public abstract void toggle(final UUID uuid, final boolean toggled);
    
    public abstract String getSlotGroup(final UUID uuid);
    
    public abstract void setSlotGroup(final UUID uuid, final String slotGroup);
    
    public abstract void setJoinSound(final UUID uuid, final String sound);
    
    public abstract void setLeaveSound(final UUID uuid, final String sound);
    
    public abstract void toggleSound(final UUID uuid, final boolean toggled);
    
    public abstract void toggleFirework(final UUID uuid, final boolean toggled);
    
    public abstract void toggleMessagesMuted(final UUID uuid, final boolean toggled);
    
    public abstract boolean isSoundToggled(final UUID uuid);
    
    public abstract boolean isFireworkToggled(final UUID uuid);
    
    public abstract boolean isMessagesMuted(final UUID uuid);
    
    public abstract User getUser(final UUID uuid);
    
    public abstract Connection getConnection() throws SQLException;
    
    public abstract void close() throws SQLException;
    
    public static AbstractStorageManager getManager() {
        return AbstractStorageManager.manager;
    }
    
    public StorageType getType() {
        return this.type;
    }
    
    public enum StorageType
    {
        MYSQL((Class<? extends AbstractStorageManager>)MySQLStorageManager.class, "MySQL", "schemas/mysql.sql"), 
        SQLITE((Class<? extends AbstractStorageManager>)SQLiteStorageManager.class, "SQLite", "schemas/sqlite.sql"), 
        H2((Class<? extends AbstractStorageManager>)H2StorageManager.class, "H2", "schemas/h2.sql"), 
        FILE((Class<? extends AbstractStorageManager>)FileStorageManager.class, "PLAIN", (String)null);
        
        private Class<? extends AbstractStorageManager> manager;
        private String name;
        private String schema;
        
        private StorageType(final Class<? extends AbstractStorageManager> manager, final String name, final String schema) {
            this.manager = manager;
            this.name = name;
            this.schema = schema;
        }
        
        public boolean hasSchema() {
            return this.schema != null;
        }
        
        public Class<? extends AbstractStorageManager> getManager() {
            return this.manager;
        }
        
        public String getName() {
            return this.name;
        }
        
        public String getSchema() {
            return this.schema;
        }
    }
}
