// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.versionlookup.viaversion;

import com.viaversion.viaversion.api.Via;
import org.bukkit.entity.Player;

public class ViaVersionAccessorImpl implements ViaVersionAccessor
{
    @Override
    public int Vulcan_n(final Object[] array) {
        final Player player = (Player)array[0];
        ((Long)array[1]).longValue();
        return Via.getAPI().getPlayerVersion((Object)player);
    }
}
