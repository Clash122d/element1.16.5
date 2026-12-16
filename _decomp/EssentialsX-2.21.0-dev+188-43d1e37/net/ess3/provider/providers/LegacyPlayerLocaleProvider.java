// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import org.bukkit.entity.Player;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.PlayerLocaleProvider;

@ProviderData(description = "Legacy Player Locale Provider")
public class LegacyPlayerLocaleProvider implements PlayerLocaleProvider
{
    @Override
    public String getLocale(final Player player) {
        try {
            return player.spigot().getLocale();
        }
        catch (final Throwable ignored) {
            return null;
        }
    }
}
