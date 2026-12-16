// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.migrator;

import java.util.concurrent.CompletableFuture;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;

public abstract class Migrator
{
    protected final HuskSync plugin;
    
    protected Migrator(@NotNull final HuskSync plugin) {
        this.plugin = plugin;
    }
    
    public abstract CompletableFuture<Boolean> start();
    
    public abstract void handleConfigurationCommand(@NotNull final String[] p0);
    
    protected final String obfuscateDataString(@NotNull final String dataString) {
        return (dataString.length() > 1) ? (dataString.charAt(0) + "*".repeat(dataString.length() - 1)) : "";
    }
    
    @NotNull
    public abstract String getIdentifier();
    
    @NotNull
    public abstract String getName();
    
    @NotNull
    public abstract String getHelpMenu();
}
