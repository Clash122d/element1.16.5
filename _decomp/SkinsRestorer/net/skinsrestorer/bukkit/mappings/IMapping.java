// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.mappings;

import java.util.Set;
import java.util.function.Predicate;
import org.bukkit.entity.Player;

public interface IMapping
{
    void accept(final Player player, final Predicate<ViaPacketData> viaFunction);
    
    Set<String> getSupportedVersions();
}
