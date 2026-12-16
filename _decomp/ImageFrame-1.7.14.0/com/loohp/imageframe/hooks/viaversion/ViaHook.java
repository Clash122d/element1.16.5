// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.hooks.viaversion;

import com.viaversion.viaversion.api.Via;
import org.bukkit.entity.Player;

public class ViaHook
{
    public static final int MAP_ID_EXPANSION_VERSION = 346;
    
    public static boolean isPlayerLegacy(final Player player) {
        final int version = Via.getAPI().getPlayerVersion(player.getUniqueId());
        return version >= 0 && version < 346;
    }
}
