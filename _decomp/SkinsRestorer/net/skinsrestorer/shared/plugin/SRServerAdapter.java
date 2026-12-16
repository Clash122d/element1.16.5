// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.plugin;

import java.util.Optional;
import java.util.Map;
import net.skinsrestorer.shared.subjects.SRPlayer;

public interface SRServerAdapter<P, C> extends SRPlatformAdapter<P, C>
{
    void runSync(final Runnable runnable);
    
    void runSyncToPlayer(final SRPlayer player, final Runnable runnable);
    
    boolean determineProxy();
    
    void openServerGUI(final SRPlayer player, final int page);
    
    void openProxyGUI(final SRPlayer player, final int page, final Map<String, String> skinList);
    
    Optional<SRPlayer> getPlayer(final String name);
}
