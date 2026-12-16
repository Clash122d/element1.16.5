// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.refresher;

import net.skinsrestorer.bukkit.mappings.ViaPacketData;
import java.util.function.Predicate;

public interface ViaRefreshProvider extends Predicate<ViaPacketData>
{
    public static final ViaRefreshProvider NO_OP = packetData -> true;
}
