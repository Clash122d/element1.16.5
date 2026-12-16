// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.potion.PotionEffect;
import java.util.Collection;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionData;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import com.google.common.collect.ImmutableMap;
import org.bukkit.potion.PotionType;
import java.util.Map;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.PotionMetaProvider;

@ProviderData(description = "1.9-1.20.4 Potion Meta Provider", weight = 1)
public class LegacyPotionMetaProvider implements PotionMetaProvider
{
    private final Map<Integer, PotionType> damageValueToType;
    
    public LegacyPotionMetaProvider() {
        this.damageValueToType = (Map<Integer, PotionType>)ImmutableMap.builder().put((Object)1, (Object)PotionType.REGEN).put((Object)2, (Object)PotionType.SPEED).put((Object)3, (Object)PotionType.FIRE_RESISTANCE).put((Object)4, (Object)PotionType.POISON).put((Object)5, (Object)PotionType.INSTANT_HEAL).put((Object)6, (Object)PotionType.NIGHT_VISION).put((Object)8, (Object)PotionType.WEAKNESS).put((Object)9, (Object)PotionType.STRENGTH).put((Object)10, (Object)PotionType.SLOWNESS).put((Object)11, (Object)PotionType.JUMP).put((Object)12, (Object)PotionType.INSTANT_DAMAGE).put((Object)13, (Object)PotionType.WATER_BREATHING).put((Object)14, (Object)PotionType.INVISIBILITY).build();
    }
    
    private static int getBit(final int n, final int k) {
        return n >> k & 0x1;
    }
    
    @Override
    public ItemStack createPotionItem(final Material initial, final int effectId) {
        ItemStack potion = new ItemStack(initial, 1);
        if (effectId == 0) {
            return potion;
        }
        final int damageValue = getBit(effectId, 0) + 2 * getBit(effectId, 1) + 4 * getBit(effectId, 2) + 8 * getBit(effectId, 3);
        final PotionType type = this.damageValueToType.get(damageValue);
        if (type == null) {
            throw new IllegalArgumentException("Unable to process potion effect ID " + effectId + " with damage value " + damageValue);
        }
        if (getBit(effectId, 14) == 1 && initial == Material.POTION) {
            potion = new ItemStack(Material.SPLASH_POTION, 1);
        }
        final PotionMeta meta = (PotionMeta)potion.getItemMeta();
        final PotionData data = new PotionData(type, getBit(effectId, 6) == 1, getBit(effectId, 5) == 1);
        meta.setBasePotionData(data);
        potion.setItemMeta((ItemMeta)meta);
        return potion;
    }
    
    @Override
    public void setSplashPotion(final ItemStack stack, final boolean isSplash) {
        if (stack == null) {
            throw new IllegalArgumentException("ItemStack cannot be null");
        }
        if (isSplash && stack.getType() == Material.POTION) {
            stack.setType(Material.SPLASH_POTION);
        }
        else if (!isSplash && stack.getType() == Material.SPLASH_POTION) {
            stack.setType(Material.POTION);
        }
    }
    
    @Override
    public boolean isSplashPotion(final ItemStack stack) {
        return stack != null && stack.getType() == Material.SPLASH_POTION;
    }
    
    @Override
    public Collection<PotionEffect> getCustomEffects(final ItemStack stack) {
        final PotionMeta meta = (PotionMeta)stack.getItemMeta();
        return meta.getCustomEffects();
    }
    
    @Override
    public boolean isExtended(final ItemStack stack) {
        final PotionMeta meta = (PotionMeta)stack.getItemMeta();
        final PotionData data = meta.getBasePotionData();
        return data.isExtended();
    }
    
    @Override
    public boolean isUpgraded(final ItemStack stack) {
        final PotionMeta meta = (PotionMeta)stack.getItemMeta();
        final PotionData data = meta.getBasePotionData();
        return data.isUpgraded();
    }
    
    @Override
    public PotionType getBasePotionType(final ItemStack stack) {
        final PotionMeta meta = (PotionMeta)stack.getItemMeta();
        final PotionData data = meta.getBasePotionData();
        return data.getType();
    }
    
    @Override
    public void setBasePotionType(final ItemStack stack, final PotionType type, final boolean extended, final boolean upgraded) {
        if (stack == null) {
            throw new IllegalArgumentException("ItemStack cannot be null");
        }
        if (extended && upgraded) {
            throw new IllegalArgumentException("Potion cannot be both extended and upgraded");
        }
        final PotionData data = new PotionData(type, extended, upgraded);
        final PotionMeta meta = (PotionMeta)stack.getItemMeta();
        meta.setBasePotionData(data);
        stack.setItemMeta((ItemMeta)meta);
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            Class.forName("org.bukkit.potion.PotionData");
            return true;
        }
        catch (final Throwable ignored) {
            return false;
        }
    }
}
