// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.database;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.concurrent.ConcurrentHashMap;
import com.sk89q.worldedit.world.World;
import java.util.Map;
import org.apache.logging.log4j.Logger;

public class DBHandler
{
    @Deprecated(forRemoval = true, since = "2.0.0")
    public static final DBHandler IMP;
    private static final Logger LOGGER;
    private static DBHandler INSTANCE;
    private final Map<World, RollbackDatabase> databases;
    
    public DBHandler() {
        this.databases = new ConcurrentHashMap<World, RollbackDatabase>(8, 0.9f, 1);
    }
    
    public static DBHandler dbHandler() {
        if (DBHandler.INSTANCE == null) {
            DBHandler.INSTANCE = new DBHandler();
        }
        return DBHandler.INSTANCE;
    }
    
    public RollbackDatabase getDatabase(final World world) {
        RollbackDatabase database = this.databases.get(world);
        if (database != null) {
            return database;
        }
        try {
            database = new RollbackDatabase(world);
            this.databases.put(world, database);
            return database;
        }
        catch (final Throwable e) {
            DBHandler.LOGGER.error("No JDBC driver found!", e);
            return null;
        }
    }
    
    static {
        IMP = new DBHandler();
        LOGGER = LogManagerCompat.getLogger();
    }
}
