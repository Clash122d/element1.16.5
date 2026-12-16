// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.viaversion;

import com.viaversion.viaversion.api.Via;
import org.bukkit.entity.Player;

public class Protocol
{
    private static boolean hasViaVersion;
    private static boolean is_v1_16;
    
    public static void setHasViaVersion(final boolean hasViaVersion, final boolean is_v1_16) {
        Protocol.hasViaVersion = hasViaVersion;
        Protocol.is_v1_16 = is_v1_16;
    }
    
    public static int get(final Player player) {
        if (Protocol.hasViaVersion) {
            return Via.getAPI().getPlayerVersion(player.getUniqueId());
        }
        return -1;
    }
    
    public static boolean is_1_16(final Player player) {
        if (Protocol.hasViaVersion) {
            final int playerVersion = Via.getAPI().getPlayerVersion(player.getUniqueId());
            return playerVersion >= 721 && playerVersion <= 754;
        }
        return Protocol.is_v1_16;
    }
}
