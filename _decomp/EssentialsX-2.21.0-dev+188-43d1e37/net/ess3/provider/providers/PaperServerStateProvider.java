// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.Bukkit;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.ServerStateProvider;

@ProviderData(description = "Paper Server State Provider", weight = 1)
public class PaperServerStateProvider implements ServerStateProvider
{
    @Override
    public boolean isStopping() {
        return Bukkit.isStopping();
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            Bukkit.class.getDeclaredMethod("isStopping", (Class<?>[])new Class[0]);
            return true;
        }
        catch (final NoSuchMethodException ignored) {
            return false;
        }
    }
}
