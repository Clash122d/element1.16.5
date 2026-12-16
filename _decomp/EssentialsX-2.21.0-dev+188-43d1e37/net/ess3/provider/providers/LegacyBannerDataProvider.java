// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.BannerMeta;
import org.bukkit.DyeColor;
import org.bukkit.inventory.ItemStack;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.BannerDataProvider;

@ProviderData(description = "Legacy Banner Meta Provider")
public class LegacyBannerDataProvider implements BannerDataProvider
{
    @Override
    public DyeColor getBaseColor(final ItemStack stack) {
        final BannerMeta bannerMeta = (BannerMeta)stack.getItemMeta();
        return bannerMeta.getBaseColor();
    }
    
    @Override
    public void setBaseColor(final ItemStack stack, final DyeColor color) {
        final BannerMeta bannerMeta = (BannerMeta)stack.getItemMeta();
        bannerMeta.setBaseColor(color);
        stack.setItemMeta((ItemMeta)bannerMeta);
    }
}
