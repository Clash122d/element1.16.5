// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.utils;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class Reflection
{
    public void sendPacket(final Player player, final Object packet) {
        try {
            final Object handle = player.getClass().getMethod("getHandle", (Class<?>[])new Class[0]).invoke(player, new Object[0]);
            final Object playerConnection = handle.getClass().getField("playerConnection").get(handle);
            playerConnection.getClass().getMethod("sendPacket", this.getNMSClass("Packet")).invoke(playerConnection, packet);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public Class<?> getNMSClass(final String name) {
        try {
            return Class.forName("net.minecraft.server." + Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3] + "." + name);
        }
        catch (final ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
