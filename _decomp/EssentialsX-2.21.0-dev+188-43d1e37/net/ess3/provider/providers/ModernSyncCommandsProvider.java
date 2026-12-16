// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.SyncCommandsProvider;

@ProviderData(description = "1.21.4+ Sync Commands Provider", weight = 1)
public class ModernSyncCommandsProvider implements SyncCommandsProvider
{
    @Override
    public void syncCommands() {
        for (final Player player : Bukkit.getOnlinePlayers()) {
            player.updateCommands();
        }
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            Class.forName("org.bukkit.entity.Creaking");
            return true;
        }
        catch (final Throwable ignored) {
            return false;
        }
    }
}
