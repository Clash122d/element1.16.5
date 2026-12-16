// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage.sql;

import java.util.UUID;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.Iterator;
import com.sk89q.worldguard.internal.util.sql.StatementUtils;
import java.sql.PreparedStatement;
import com.sk89q.worldguard.util.io.Closer;
import java.util.List;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import com.google.common.base.Preconditions;
import java.util.Collection;
import javax.annotation.Nullable;
import java.util.HashMap;
import java.sql.Connection;
import com.sk89q.worldguard.util.sql.DataSourceConfig;
import java.util.Map;
import java.util.logging.Logger;

abstract class TableCache<V>
{
    private static final Logger log;
    private static final int MAX_NUMBER_PER_QUERY = 100;
    private static final Object LOCK;
    private final Map<V, Integer> cache;
    private final DataSourceConfig config;
    private final Connection conn;
    private final String tableName;
    private final String fieldName;
    
    protected TableCache(final DataSourceConfig config, final Connection conn, final String tableName, final String fieldName) {
        this.cache = new HashMap<V, Integer>();
        this.config = config;
        this.conn = conn;
        this.tableName = tableName;
        this.fieldName = fieldName;
    }
    
    protected abstract String fromType(final V p0);
    
    protected abstract V toType(final String p0);
    
    protected abstract V toKey(final V p0);
    
    @Nullable
    public Integer find(final V object) {
        return this.cache.get(object);
    }
    
    public void fetch(final Collection<V> entries) throws SQLException {
        synchronized (TableCache.LOCK) {
            Preconditions.checkNotNull((Object)entries);
            final List<V> fetchList = new ArrayList<V>();
            for (final V entry : entries) {
                if (!this.cache.containsKey(this.toKey(entry))) {
                    fetchList.add(entry);
                }
            }
            if (fetchList.isEmpty()) {
                return;
            }
            for (final List<V> partition : Lists.partition((List)fetchList, 100)) {
                final Closer closer = Closer.create();
                try {
                    final PreparedStatement statement = closer.register(this.conn.prepareStatement(String.format("SELECT id, " + this.fieldName + " FROM `" + this.config.getTablePrefix() + this.tableName + "` WHERE " + this.fieldName + " IN (%s)", StatementUtils.preparePlaceHolders(partition.size()))));
                    final String[] values = new String[partition.size()];
                    int i = 0;
                    for (final V entry2 : partition) {
                        values[i] = this.fromType(entry2);
                        ++i;
                    }
                    StatementUtils.setValues(statement, values);
                    final ResultSet results = closer.register(statement.executeQuery());
                    while (results.next()) {
                        this.cache.put(this.toKey(this.toType(results.getString(this.fieldName))), results.getInt("id"));
                    }
                }
                finally {
                    closer.closeQuietly();
                }
            }
            final List<V> missing = new ArrayList<V>();
            for (final V entry3 : fetchList) {
                if (!this.cache.containsKey(this.toKey(entry3))) {
                    missing.add(entry3);
                }
            }
            if (!missing.isEmpty()) {
                final Closer closer2 = Closer.create();
                try {
                    final PreparedStatement statement2 = closer2.register(this.conn.prepareStatement("INSERT INTO `" + this.config.getTablePrefix() + this.tableName + "` (id, " + this.fieldName + ") VALUES (null, ?)", 1));
                    for (final V entry4 : missing) {
                        statement2.setString(1, this.fromType(entry4));
                        statement2.execute();
                        final ResultSet generatedKeys = statement2.getGeneratedKeys();
                        if (generatedKeys.next()) {
                            this.cache.put(this.toKey(entry4), generatedKeys.getInt(1));
                        }
                        else {
                            TableCache.log.warning("Could not get the database ID for entry " + entry4);
                        }
                    }
                }
                finally {
                    closer2.closeQuietly();
                }
            }
        }
    }
    
    static {
        log = Logger.getLogger(TableCache.class.getCanonicalName());
        LOCK = new Object();
    }
    
    static class UserNameCache extends TableCache<String>
    {
        protected UserNameCache(final DataSourceConfig config, final Connection conn) {
            super(config, conn, "user", "name");
        }
        
        @Override
        protected String fromType(final String o) {
            return o;
        }
        
        @Override
        protected String toType(final String o) {
            return o;
        }
        
        @Override
        protected String toKey(final String object) {
            return object.toLowerCase();
        }
    }
    
    static class UserUuidCache extends TableCache<UUID>
    {
        protected UserUuidCache(final DataSourceConfig config, final Connection conn) {
            super(config, conn, "user", "uuid");
        }
        
        @Override
        protected String fromType(final UUID o) {
            return o.toString();
        }
        
        @Override
        protected UUID toType(final String o) {
            return UUID.fromString(o);
        }
        
        @Override
        protected UUID toKey(final UUID object) {
            return object;
        }
    }
    
    static class GroupNameCache extends TableCache<String>
    {
        protected GroupNameCache(final DataSourceConfig config, final Connection conn) {
            super(config, conn, "group", "name");
        }
        
        @Override
        protected String fromType(final String o) {
            return o;
        }
        
        @Override
        protected String toType(final String o) {
            return o;
        }
        
        @Override
        protected String toKey(final String object) {
            return object.toLowerCase();
        }
    }
}
