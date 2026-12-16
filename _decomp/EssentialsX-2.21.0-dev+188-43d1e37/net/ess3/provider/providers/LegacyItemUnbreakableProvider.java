// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import org.bukkit.inventory.meta.ItemMeta;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.ItemUnbreakableProvider;

@ProviderData(description = "Legacy Item Unbreakable Provider")
public class LegacyItemUnbreakableProvider implements ItemUnbreakableProvider
{
    @Override
    public void setUnbreakable(final ItemMeta meta, final boolean unbreakable) {
        meta.spigot().setUnbreakable(unbreakable);
    }
}
