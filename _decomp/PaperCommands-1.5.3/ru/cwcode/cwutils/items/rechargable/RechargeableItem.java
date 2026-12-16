// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items.rechargable;

import ru.cwcode.cwutils.datetime.TimeFormatter;
import java.time.Duration;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.NamespacedKey;

public interface RechargeableItem
{
    long getRecharge(final NamespacedKey p0);
    
    default long getRecharge() {
        return this.getRecharge(this.getRechargeKey());
    }
    
    NamespacedKey getRechargeKey(final String p0);
    
    default NamespacedKey getRechargeKey() {
        return this.getRechargeKey("");
    }
    
    default long getTimestamp(final NamespacedKey rechargeKey, final ItemStack itemStack) {
        return (long)itemStack.getItemMeta().getPersistentDataContainer().getOrDefault(rechargeKey, PersistentDataType.LONG, (Object)0L);
    }
    
    default long getTimestamp(final ItemStack itemStack) {
        final NamespacedKey rechargeKey = this.getRechargeKey();
        return this.getTimestamp(rechargeKey, itemStack);
    }
    
    default long getRechargeExpire(final NamespacedKey rechargeKey, final ItemStack itemStack) {
        return this.getTimestamp(rechargeKey, itemStack) + this.getRecharge(rechargeKey) * 1000L;
    }
    
    default long getRechargeExpire(final ItemStack itemStack) {
        final NamespacedKey rechargeKey = this.getRechargeKey();
        return this.getRechargeExpire(rechargeKey, itemStack);
    }
    
    default boolean isInRecharge(final NamespacedKey rechargeKey, final ItemStack itemStack) {
        final long rechargeExpire = this.getRechargeExpire(rechargeKey, itemStack);
        return rechargeExpire > System.currentTimeMillis();
    }
    
    default boolean isInRecharge(final ItemStack itemStack) {
        final NamespacedKey rechargeKey = this.getRechargeKey();
        return this.isInRecharge(rechargeKey, itemStack);
    }
    
    default void setRecharge(final NamespacedKey rechargeKey, final ItemStack itemStack) {
        final ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null) {
            return;
        }
        itemMeta.getPersistentDataContainer().set(rechargeKey, PersistentDataType.LONG, (Object)System.currentTimeMillis());
        itemStack.setItemMeta(itemMeta);
    }
    
    default void setRecharge(final ItemStack itemStack) {
        final NamespacedKey rechargeKey = this.getRechargeKey();
        this.setRecharge(rechargeKey, itemStack);
    }
    
    default long getRechargeRemain(final NamespacedKey rechargeKey, final ItemStack itemStack) {
        final long expire = this.getRechargeExpire(rechargeKey, itemStack);
        return Math.max(expire - System.currentTimeMillis(), 0L);
    }
    
    default long getRechargeRemain(final ItemStack itemStack) {
        final NamespacedKey rechargeKey = this.getRechargeKey();
        return this.getRechargeRemain(rechargeKey, itemStack);
    }
    
    default String getRechargeRemainTime(final Duration duration) {
        return TimeFormatter.getFormattedTime(duration);
    }
    
    default String getRechargeRemainTime(final NamespacedKey rechargeKey, final ItemStack itemStack) {
        final long rechargeRemain = this.getRechargeRemain(rechargeKey, itemStack);
        return this.getRechargeRemainTime(Duration.ofMillis(rechargeRemain));
    }
    
    default String getRechargeRemainTime(final ItemStack itemStack) {
        final NamespacedKey rechargeKey = this.getRechargeKey();
        return this.getRechargeRemainTime(rechargeKey, itemStack);
    }
}
