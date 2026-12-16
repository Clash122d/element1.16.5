// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.inventory.meta.ItemMeta;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.ItemUnbreakableProvider;

@ProviderData(description = "1.11+ Item Unbreakable Provider", weight = 1)
public class ModernItemUnbreakableProvider implements ItemUnbreakableProvider
{
    @Override
    public void setUnbreakable(final ItemMeta meta, final boolean unbreakable) {
        meta.setUnbreakable(unbreakable);
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            ItemMeta.class.getDeclaredMethod("setUnbreakable", Boolean.TYPE);
            return true;
        }
        catch (final NoSuchMethodException ignored) {
            return false;
        }
    }
}
