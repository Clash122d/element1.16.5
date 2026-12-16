// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.entity.Player;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.PlayerLocaleProvider;

@ProviderData(description = "1.12.2+ Player Locale Provider", weight = 1)
public class ModernPlayerLocaleProvider implements PlayerLocaleProvider
{
    @Override
    public String getLocale(final Player player) {
        return player.getLocale();
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            Player.class.getDeclaredMethod("getLocale", (Class<?>[])new Class[0]);
            return true;
        }
        catch (final NoSuchMethodException ignored) {
            return false;
        }
    }
}
