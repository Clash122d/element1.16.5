// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider;

import org.bukkit.potion.PotionType;
import org.bukkit.potion.PotionEffect;
import java.util.Collection;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;

public interface PotionMetaProvider extends Provider
{
    ItemStack createPotionItem(final Material initial, final int effectId);
    
    void setSplashPotion(final ItemStack stack, final boolean isSplash);
    
    boolean isSplashPotion(final ItemStack stack);
    
    Collection<PotionEffect> getCustomEffects(final ItemStack stack);
    
    boolean isExtended(final ItemStack stack);
    
    boolean isUpgraded(final ItemStack stack);
    
    PotionType getBasePotionType(final ItemStack stack);
    
    void setBasePotionType(final ItemStack stack, final PotionType type, final boolean extended, final boolean upgraded);
}
