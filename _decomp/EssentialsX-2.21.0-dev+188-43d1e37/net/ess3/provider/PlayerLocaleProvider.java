// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.entity.Player;

public interface PlayerLocaleProvider extends Provider
{
    String getLocale(final Player player);
}
