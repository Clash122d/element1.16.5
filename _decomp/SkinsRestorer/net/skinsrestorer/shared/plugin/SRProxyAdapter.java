// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.plugin;

import net.skinsrestorer.shared.subjects.SRProxyPlayer;
import java.util.Optional;

public interface SRProxyAdapter<P, C> extends SRPlatformAdapter<P, C>
{
    Optional<SRProxyPlayer> getPlayer(final String name);
}
