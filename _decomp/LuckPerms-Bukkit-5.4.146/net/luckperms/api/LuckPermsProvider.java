// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api;

import org.jetbrains.annotations.ApiStatus;

public final class LuckPermsProvider
{
    private static LuckPerms instance;
    
    public static LuckPerms get() {
        final LuckPerms instance = LuckPermsProvider.instance;
        if (instance == null) {
            throw new NotLoadedException();
        }
        return instance;
    }
    
    @ApiStatus.Internal
    static void register(final LuckPerms instance) {
        LuckPermsProvider.instance = instance;
    }
    
    @ApiStatus.Internal
    static void unregister() {
        LuckPermsProvider.instance = null;
    }
    
    @ApiStatus.Internal
    private LuckPermsProvider() {
        throw new UnsupportedOperationException("This class cannot be instantiated.");
    }
    
    static {
        LuckPermsProvider.instance = null;
    }
    
    private static final class NotLoadedException extends IllegalStateException
    {
        private static final String MESSAGE = "The LuckPerms API isn't loaded yet!\nThis could be because:\n  a) the LuckPerms plugin is not installed or it failed to enable\n  b) the plugin in the stacktrace does not declare a dependency on LuckPerms\n  c) the plugin in the stacktrace is retrieving the API before the plugin 'enable' phase\n     (call the #get method in onEnable, not the constructor!)\n";
        
        NotLoadedException() {
            super("The LuckPerms API isn't loaded yet!\nThis could be because:\n  a) the LuckPerms plugin is not installed or it failed to enable\n  b) the plugin in the stacktrace does not declare a dependency on LuckPerms\n  c) the plugin in the stacktrace is retrieving the API before the plugin 'enable' phase\n     (call the #get method in onEnable, not the constructor!)\n");
        }
    }
}
