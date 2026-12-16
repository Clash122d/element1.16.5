// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.migration;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import java.util.Map;

public class PluginMigrationRegistry
{
    private static final Map<String, ExternalPluginMigration> REGISTERED_MIGRATIONS;
    
    public static Set<String> getPluginNames() {
        return PluginMigrationRegistry.REGISTERED_MIGRATIONS.keySet();
    }
    
    public static ExternalPluginMigration getMigration(final String plugin) {
        final ExternalPluginMigration migration = PluginMigrationRegistry.REGISTERED_MIGRATIONS.get(plugin);
        if (migration != null) {
            return migration;
        }
        return PluginMigrationRegistry.REGISTERED_MIGRATIONS.entrySet().stream().filter(e -> e.getKey().equalsIgnoreCase(plugin)).findFirst().map(e -> e.getValue()).orElse(null);
    }
    
    public static void register(final ExternalPluginMigration migration) {
        PluginMigrationRegistry.REGISTERED_MIGRATIONS.put(migration.externalPluginName(), migration);
    }
    
    static {
        REGISTERED_MIGRATIONS = new ConcurrentHashMap<String, ExternalPluginMigration>();
        register(new DrMapMigration());
        register(new ImageOnMapMigration());
        register(new ImageMapMigration());
    }
}
