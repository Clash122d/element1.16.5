// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.reflect;

import org.bukkit.Bukkit;
import javax.annotation.Nonnull;

public final class ServerReflection
{
    public static final String NMS = "net.minecraft.server";
    public static final String OBC = "org.bukkit.craftbukkit";
    private static final String SERVER_VERSION;
    private static final NmsVersion NMS_VERSION;
    
    @Nonnull
    public static String getServerVersion() {
        return ServerReflection.SERVER_VERSION;
    }
    
    @Nonnull
    public static NmsVersion getNmsVersion() {
        return ServerReflection.NMS_VERSION;
    }
    
    @Nonnull
    public static String nms(final String className) {
        return ServerReflection.NMS_VERSION.nms(className);
    }
    
    @Nonnull
    public static Class<?> nmsClass(final String className) throws ClassNotFoundException {
        return ServerReflection.NMS_VERSION.nmsClass(className);
    }
    
    @Nonnull
    public static String obc(final String className) {
        return ServerReflection.NMS_VERSION.obc(className);
    }
    
    @Nonnull
    public static Class<?> obcClass(final String className) throws ClassNotFoundException {
        return ServerReflection.NMS_VERSION.obcClass(className);
    }
    
    private ServerReflection() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    static {
        String serverVersion = "";
        final Class<?> server = Bukkit.getServer().getClass();
        if (server.getSimpleName().equals("CraftServer") && !server.getName().equals("org.bukkit.craftbukkit.CraftServer")) {
            final String obcPackage = server.getPackage().getName();
            if (obcPackage.startsWith("org.bukkit.craftbukkit.")) {
                serverVersion = obcPackage.substring("org.bukkit.craftbukkit.".length());
            }
        }
        SERVER_VERSION = serverVersion;
        if (ServerReflection.SERVER_VERSION.isEmpty()) {
            NMS_VERSION = NmsVersion.NONE;
        }
        else {
            NMS_VERSION = NmsVersion.valueOf(serverVersion);
        }
    }
}
