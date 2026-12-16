// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.nms;

import java.util.Arrays;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import me.neznamy.tab.platforms.bukkit.nms.datawatcher.DataWatcherRegistry;
import java.util.List;

public class NMSHook
{
    private static final List<String> SUPPORTED_VERSIONS;
    public static DataWatcherRegistry registry;
    public static NMSStorage nms;
    
    public static Object getChannel(final Player p) throws Exception {
        if (NMSHook.nms.CHANNEL == null) {
            return null;
        }
        return NMSHook.nms.CHANNEL.get(NMSHook.nms.NETWORK_MANAGER.get(NMSHook.nms.PLAYER_CONNECTION.get(NMSHook.nms.getHandle.invoke(p, new Object[0]))));
    }
    
    public static void sendPacket(final Player p, final Object nmsPacket) throws Exception {
        NMSHook.nms.sendPacket.invoke(NMSHook.nms.PLAYER_CONNECTION.get(NMSHook.nms.getHandle.invoke(p, new Object[0])), nmsPacket);
    }
    
    public static int getPing(final Player p) throws Exception {
        return NMSHook.nms.PING.getInt(NMSHook.nms.getHandle.invoke(p, new Object[0]));
    }
    
    public static boolean isVersionSupported() {
        final String serverPackage = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
        try {
            NMSHook.nms = new NMSStorage();
            NMSHook.registry = new DataWatcherRegistry(NMSHook.nms);
            if (NMSHook.SUPPORTED_VERSIONS.contains(serverPackage)) {
                return true;
            }
            Bukkit.getConsoleSender().sendMessage("§c[TAB] This plugin version does not claim to support your server version. This jar has only been tested on 1.7.x - 1.16.4. Disabling.");
        }
        catch (final Throwable e) {
            if (NMSHook.SUPPORTED_VERSIONS.contains(serverPackage)) {
                Bukkit.getConsoleSender().sendMessage("§c[TAB] Your server version is marked as compatible, but a compatibility issue was found. Please report the error below (include your server version & fork too)");
                e.printStackTrace();
            }
            else {
                Bukkit.getConsoleSender().sendMessage("§c[TAB] Your server version is completely unsupported. This plugin version only supports 1.7.x - 1.16.4. Disabling.");
            }
        }
        return false;
    }
    
    static {
        SUPPORTED_VERSIONS = Arrays.asList("v1_7_R1", "v1_7_R2", "v1_7_R3", "v1_7_R4", "v1_8_R1", "v1_8_R2", "v1_8_R3", "v1_9_R1", "v1_9_R2", "v1_10_R1", "v1_11_R1", "v1_12_R1", "v1_13_R1", "v1_13_R2", "v1_14_R1", "v1_15_R1", "v1_16_R1", "v1_16_R2", "v1_16_R3");
    }
}
