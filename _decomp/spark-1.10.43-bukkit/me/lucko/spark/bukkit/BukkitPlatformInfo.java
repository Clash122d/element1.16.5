// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.bukkit;

import java.lang.reflect.Method;
import java.lang.reflect.Field;
import org.bukkit.Server;
import me.lucko.spark.common.platform.PlatformInfo;

public class BukkitPlatformInfo implements PlatformInfo
{
    private final Server server;
    
    public BukkitPlatformInfo(final Server server) {
        this.server = server;
    }
    
    @Override
    public Type getType() {
        return Type.SERVER;
    }
    
    @Override
    public String getName() {
        return "Bukkit";
    }
    
    @Override
    public String getVersion() {
        return this.server.getVersion();
    }
    
    @Override
    public String getMinecraftVersion() {
        try {
            return this.server.getMinecraftVersion();
        }
        catch (final NoSuchMethodError noSuchMethodError) {
            final Class<? extends Server> serverClass = this.server.getClass();
            try {
                final Field minecraftServerField = serverClass.getDeclaredField("console");
                minecraftServerField.setAccessible(true);
                final Object minecraftServer = minecraftServerField.get(this.server);
                final Class<?> minecraftServerClass = minecraftServer.getClass();
                final Method getVersionMethod = minecraftServerClass.getDeclaredMethod("getVersion", (Class<?>[])new Class[0]);
                getVersionMethod.setAccessible(true);
                return (String)getVersionMethod.invoke(minecraftServer, new Object[0]);
            }
            catch (final Exception ex) {
                return serverClass.getPackage().getName().split("\\.")[3];
            }
        }
    }
}
