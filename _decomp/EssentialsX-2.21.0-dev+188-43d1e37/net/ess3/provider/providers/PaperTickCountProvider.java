// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.Bukkit;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.TickCountProvider;

@ProviderData(description = "Paper Tick Count Provider")
public class PaperTickCountProvider implements TickCountProvider
{
    @Override
    public int getTickCount() {
        return Bukkit.getCurrentTick();
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            Bukkit.class.getDeclaredMethod("getCurrentTick", (Class<?>[])new Class[0]);
            return true;
        }
        catch (final NoSuchMethodException ignored) {
            return false;
        }
    }
}
