// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector;

import org.bukkit.plugin.Plugin;
import javax.annotation.Nonnull;
import com.comphenix.protocol.async.AsyncFilterManager;
import com.comphenix.protocol.error.ErrorReporter;
import com.comphenix.protocol.utility.MinecraftVersion;
import com.comphenix.protocol.ProtocolLib;
import org.bukkit.Server;

public class PacketFilterBuilder
{
    private Server server;
    private ProtocolLib library;
    private MinecraftVersion mcVersion;
    private ErrorReporter reporter;
    private AsyncFilterManager asyncManager;
    
    public PacketFilterBuilder server(@Nonnull final Server server) {
        this.server = server;
        return this;
    }
    
    public PacketFilterBuilder library(@Nonnull final ProtocolLib library) {
        this.library = library;
        return this;
    }
    
    public PacketFilterBuilder minecraftVersion(@Nonnull final MinecraftVersion mcVersion) {
        this.mcVersion = mcVersion;
        return this;
    }
    
    public PacketFilterBuilder reporter(@Nonnull final ErrorReporter reporter) {
        this.reporter = reporter;
        return this;
    }
    
    public Server getServer() {
        return this.server;
    }
    
    public Plugin getLibrary() {
        return (Plugin)this.library;
    }
    
    public MinecraftVersion getMinecraftVersion() {
        return this.mcVersion;
    }
    
    public ErrorReporter getReporter() {
        return this.reporter;
    }
    
    public AsyncFilterManager getAsyncManager() {
        return this.asyncManager;
    }
    
    public InternalManager build() {
        if (this.reporter == null) {
            throw new IllegalArgumentException("reporter cannot be NULL.");
        }
        this.asyncManager = new AsyncFilterManager(this.reporter, this.library.getScheduler());
        return new PacketFilterManager(this);
    }
}
