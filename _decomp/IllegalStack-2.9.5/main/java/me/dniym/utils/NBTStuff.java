// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.utils;

import org.apache.logging.log4j.LogManager;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.attribute.Attribute;
import java.util.HashSet;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import main.java.me.dniym.listeners.fListener;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.inventory.meta.ItemMeta;
import main.java.me.dniym.enums.Msg;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.NamespacedKey;
import main.java.me.dniym.IllegalStack;
import main.java.me.dniym.enums.Protections;
import org.bukkit.inventory.ItemStack;
import org.apache.logging.log4j.Logger;

public class NBTStuff
{
    private static final Logger LOGGER;
    
    public static ItemStack addNBTTag(ItemStack item, final String value, final Protections prot) {
        if (hasSpigotNBT() && item.hasItemMeta()) {
            final ItemMeta im = item.getItemMeta();
            final PersistentDataContainer data = im.getPersistentDataContainer();
            final NamespacedKey key = new NamespacedKey((Plugin)IllegalStack.getPlugin(), value);
            data.set(key, PersistentDataType.STRING, (Object)value);
            item.setItemMeta(im);
        }
        else if (IllegalStack.isNbtAPI()) {
            item = NBTApiStuff.addNBTTagLegacy(item, value);
        }
        else {
            Msg.StaffNoNBTAPI.getValue(prot.name());
        }
        return item;
    }
    
    public static ItemStack updateTimeStamp(ItemStack item, final Protections prot) {
        if (hasSpigotNBT() && item.hasItemMeta()) {
            final ItemMeta im = item.getItemMeta();
            final PersistentDataContainer data = im.getPersistentDataContainer();
            final NamespacedKey key = new NamespacedKey((Plugin)IllegalStack.getPlugin(), "timestamp");
            if (data.has(key, PersistentDataType.LONG)) {
                return null;
            }
            data.set(key, PersistentDataType.LONG, (Object)(System.currentTimeMillis() + 4500L));
            item.setItemMeta(im);
        }
        else if (IllegalStack.isNbtAPI()) {
            item = NBTApiStuff.updateTimeStampLegacy(item);
        }
        else {
            Msg.StaffNoNBTAPI.getValue(prot.name());
        }
        return item;
    }
    
    public static ItemStack checkTimestamp(ItemStack item, final Protections prot) {
        if (hasSpigotNBT()) {
            if (item.hasItemMeta()) {
                final ItemMeta im = item.getItemMeta();
                final PersistentDataContainer data = im.getPersistentDataContainer();
                final NamespacedKey key = new NamespacedKey((Plugin)IllegalStack.getPlugin(), "timestamp");
                if (data.has(key, PersistentDataType.LONG)) {
                    final Long Timestamp = (Long)data.get(key, PersistentDataType.LONG);
                    if (System.currentTimeMillis() < Timestamp) {
                        return null;
                    }
                    data.set(key, PersistentDataType.LONG, (Object)(System.currentTimeMillis() + 4500L));
                    item.setItemMeta(im);
                }
            }
        }
        else if (IllegalStack.isNbtAPI()) {
            item = NBTApiStuff.checkTimestampLegacy(item);
        }
        else {
            Msg.StaffNoNBTAPI.getValue(prot.name());
        }
        return item;
    }
    
    public static boolean hasSpigotNBT() {
        return fListener.getInstance().is115() || fListener.getInstance().is114();
    }
    
    public static boolean isProCosmetics(final ItemStack is, final Protections prot) {
        if (IllegalStack.getProCosmetics() != null) {
            if (IllegalStack.isNbtAPI()) {
                NBTApiStuff.isProCosmeticsLegacy(is);
            }
            else {
                Msg.StaffNoNBTAPI.getValue(prot.name());
            }
        }
        return false;
    }
    
    public static Boolean hasNbtTag(final String pluginName, final ItemStack item, final String tag, final Protections prot) {
        if (item == null) {
            return false;
        }
        final Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin(pluginName);
        if (plugin == null) {
            return false;
        }
        if (hasSpigotNBT()) {
            if (item.hasItemMeta()) {
                final ItemMeta im = item.getItemMeta();
                final PersistentDataContainer data = im.getPersistentDataContainer();
                final NamespacedKey key = new NamespacedKey(plugin, tag);
                return data.has(key, PersistentDataType.STRING);
            }
        }
        else {
            if (IllegalStack.isNbtAPI()) {
                return NBTApiStuff.hasNbtTagLegacy(item, tag);
            }
            Msg.StaffNoNBTAPI.getValue(prot.name());
        }
        return false;
    }
    
    public static int isBadShulker(final ItemStack is) {
        if (!IllegalStack.isNbtAPI() && Protections.DestroyInvalidShulkers.isEnabled()) {
            Protections.DestroyInvalidShulkers.setEnabled(false);
            NBTStuff.LOGGER.error("Protection DestroyInvalidShulkers was enabled, however NBTAPI 2.0+ was not loaded on this server, this protection will only work if NBTAPI is present and running.   This protection has automatically been disabled. ");
            return 0;
        }
        if (!Protections.DestroyInvalidShulkers.isEnabled()) {
            return 0;
        }
        return NBTApiStuff.isBadShulkerLegacy(is);
    }
    
    public static boolean hasBadCustomData(final ItemStack is) {
        final ItemMeta im = is.getItemMeta();
        return (IllegalStack.isHasAttribAPI() && is.hasItemMeta() && im.hasAttributeModifiers()) || (IllegalStack.isNbtAPI() && NBTApiStuff.hasBadCustomDataLegacy(is));
    }
    
    public static void checkForNegativeDurability(final ItemStack is, final Player p) {
        if (is == null) {
            return;
        }
        if (IllegalStack.isHasAttribAPI() && is.hasItemMeta() && is.getItemMeta() instanceof Damageable) {
            final Damageable dmg = (Damageable)is.getItemMeta();
            if (dmg.getDamage() > is.getType().getMaxDurability()) {
                fListener.getLog().append(Msg.IllegalStackDurability.getValue(p, is), Protections.FixNegativeDurability);
                dmg.setDamage((int)is.getType().getMaxDurability());
                is.setItemMeta((ItemMeta)dmg);
            }
        }
    }
    
    public static void checkForBadCustomData(final ItemStack is, final Player p, final boolean sendToPlayer) {
        if (!is.hasItemMeta()) {
            return;
        }
        final ItemMeta im = is.getItemMeta();
        if (IllegalStack.isHasAttribAPI() && im.hasAttributeModifiers()) {
            final StringBuilder attribs = new StringBuilder();
            final HashSet<Attribute> toRemove = new HashSet<Attribute>();
            for (final Attribute a : im.getAttributeModifiers().keySet()) {
                for (final AttributeModifier st : im.getAttributeModifiers(a)) {
                    attribs.append(" ").append(st.getName()).append(" value: ").append(st.getAmount());
                }
                toRemove.add(a);
            }
            if (sendToPlayer) {
                p.sendMessage(Msg.CustomAttribsRemoved.getValue(p, is, attribs.toString()));
            }
            else {
                fListener.getLog().append(Msg.CustomAttribsRemoved.getValue(p, is, attribs.toString()), Protections.RemoveCustomAttributes);
            }
            for (final Attribute remove : toRemove) {
                im.removeAttributeModifier(remove);
            }
            for (final ItemFlag iFlag : im.getItemFlags()) {
                im.removeItemFlags(new ItemFlag[] { iFlag });
            }
            is.setItemMeta(im);
        }
        else if (IllegalStack.isNbtAPI()) {
            NBTApiStuff.hasBadCustomDataOnArmorLegacy(p);
            NBTApiStuff.checkForBadCustomDataLegacy(is, p, sendToPlayer);
        }
        else {
            Msg.StaffNoNBTAPI.getValue(Protections.RemoveCustomAttributes.name());
        }
    }
    
    public static void addNBTTag(final Entity entity, final String value) {
        if (hasSpigotNBT()) {
            final PersistentDataContainer data = entity.getPersistentDataContainer();
            final NamespacedKey key = new NamespacedKey((Plugin)IllegalStack.getPlugin(), value);
            data.set(key, PersistentDataType.STRING, (Object)value);
            entity.getPersistentDataContainer().set(key, PersistentDataType.STRING, (Object)value);
        }
    }
    
    public static boolean hasNbtTag(final Entity entity, final String tag) {
        if (entity == null) {
            return false;
        }
        final PersistentDataContainer data = entity.getPersistentDataContainer();
        final NamespacedKey key = new NamespacedKey((Plugin)IllegalStack.getPlugin(), tag);
        return data.has(key, PersistentDataType.STRING);
    }
    
    static {
        LOGGER = LogManager.getLogger("IllegalStack/" + NBTStuff.class.getSimpleName());
    }
}
