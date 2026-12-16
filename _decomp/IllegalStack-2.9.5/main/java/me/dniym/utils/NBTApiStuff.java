// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.utils;

import org.apache.logging.log4j.LogManager;
import main.java.me.dniym.enums.Protections;
import main.java.me.dniym.enums.Msg;
import main.java.me.dniym.listeners.fListener;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import de.tr7zw.nbtapi.NBTCompoundList;
import java.util.Iterator;
import de.tr7zw.nbtapi.NBTCompound;
import org.bukkit.persistence.PersistentDataContainer;
import de.tr7zw.nbtapi.NBTListCompound;
import org.bukkit.NamespacedKey;
import de.tr7zw.nbtapi.NBTEntity;
import org.bukkit.entity.Entity;
import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.inventory.ItemStack;
import org.apache.logging.log4j.Logger;

public class NBTApiStuff
{
    private static final Logger LOGGER;
    
    public static ItemStack checkTimestampLegacy(final ItemStack item) {
        final NBTItem nbti = new NBTItem(item);
        if (System.currentTimeMillis() >= nbti.getLong("TimeStamp")) {
            nbti.removeKey("TimeStamp");
            nbti.setLong("TimeStamp", Long.valueOf(System.currentTimeMillis() + 4500L));
            return nbti.getItem();
        }
        return null;
    }
    
    public static ItemStack addNBTTagLegacy(final ItemStack item, final String value) {
        final NBTItem nbti = new NBTItem(item);
        if (!nbti.hasKey(value)) {
            nbti.setString(value, value);
            return nbti.getItem();
        }
        return null;
    }
    
    public static ItemStack updateTimeStampLegacy(final ItemStack item) {
        final NBTItem nbti = new NBTItem(item);
        if (!nbti.hasKey("TimeStamp")) {
            nbti.setLong("TimeStamp", Long.valueOf(System.currentTimeMillis() + 4500L));
            return nbti.getItem();
        }
        return null;
    }
    
    public static void getEntityTags(final Entity ent) {
        final NBTEntity nbtent = new NBTEntity(ent);
        final NamespacedKey key = new NamespacedKey("minecraft", "gossips");
        final PersistentDataContainer data = ent.getPersistentDataContainer();
        final NBTCompound tag = nbtent.getCompound("Offers");
        NBTApiStuff.LOGGER.info("offers-> {} - {}", (Object)tag.asNBTString(), (Object)tag.getType("Recipes"));
        for (final NBTListCompound s : nbtent.getCompound("Offers").getCompoundList("Recipes")) {
            if (s.getInteger("specialPrice") < -8) {
                NBTApiStuff.LOGGER.info("Old Price: {}", (Object)s.getInteger("specialPrice"));
                s.setInteger("specialPrice", Integer.valueOf(-8));
                NBTApiStuff.LOGGER.info("Updated Price: {}", (Object)s.getInteger("specialPrice"));
            }
        }
    }
    
    public static boolean hasNbtTagLegacy(final ItemStack item, final String tag) {
        final NBTItem nbti = new NBTItem(item);
        return nbti.hasKey(tag);
    }
    
    public static int isBadShulkerLegacy(final ItemStack is) {
        if (is.getType().name().contains("SHULKER_BOX")) {
            final NBTItem nbti = new NBTItem(is);
            final NBTCompound tag = nbti.getCompound("BlockEntityTag");
            if (tag == null) {
                return 0;
            }
            final NBTCompoundList itemTag = tag.getCompoundList("Items");
            if (itemTag == null) {
                return 0;
            }
            if (itemTag.size() > 27) {
                return itemTag.size();
            }
        }
        return 0;
    }
    
    public static void hasBadCustomDataOnArmorLegacy(final Player p) {
        final ItemStack is = p.getInventory().getHelmet();
        String slot = "";
        if (hasBadCustomDataLegacy(p.getInventory().getBoots())) {
            slot = "boots";
            p.getInventory().setBoots(new ItemStack(Material.AIR));
        }
        else if (hasBadCustomDataLegacy(p.getInventory().getChestplate())) {
            slot = "chestplate";
            p.getInventory().setChestplate(new ItemStack(Material.AIR));
        }
        else if (hasBadCustomDataLegacy(p.getInventory().getHelmet())) {
            p.getInventory().setHelmet(new ItemStack(Material.AIR));
            slot = "helmet";
        }
        else if (hasBadCustomDataLegacy(p.getInventory().getLeggings())) {
            p.getInventory().setLeggings(new ItemStack(Material.AIR));
            slot = "leggings";
        }
        if (!slot.isEmpty()) {
            fListener.getLog().append2(Msg.CustomAttribsRemoved2.getValue(p, is, slot));
        }
    }
    
    public static boolean hasBadCustomDataLegacy(final ItemStack is) {
        if (is == null) {
            return false;
        }
        final NBTItem nbti = new NBTItem(is);
        final NBTCompoundList itemTag = nbti.getCompoundList("AttributeModifiers");
        return itemTag != null && itemTag.size() > 0;
    }
    
    public static boolean checkForBadCustomDataLegacy(final ItemStack is, final Object obj) {
        final NBTItem nbti = new NBTItem(is);
        final NBTCompoundList itemTag = nbti.getCompoundList("AttributeModifiers");
        if (itemTag == null) {
            return false;
        }
        if (itemTag.size() > 0) {
            itemTag.clear();
            nbti.setObject("AttributeModifiers", (Object)itemTag);
            final StringBuilder attribs = new StringBuilder();
            attribs.append("Custom Attribute Data");
            fListener.getLog().append(Msg.CustomAttribsRemoved3.getValue(is, obj, attribs), Protections.RemoveCustomAttributes);
            if (obj instanceof Player) {
                ((Player)obj).getInventory().remove(is);
            }
            else {
                NBTApiStuff.LOGGER.error("The object type: {} is not accounted for in the legacy NBT Api check.. Please report this to dNiym at the IllegalStack discord or via spigot!", (Object)obj.toString());
            }
            return true;
        }
        return false;
    }
    
    public static void checkForBadCustomDataLegacy(final ItemStack is, final Player p, final boolean sendToPlayer) {
        final boolean helmet = false;
        final NBTItem nbti = new NBTItem(is);
        final NBTCompoundList itemTag = nbti.getCompoundList("AttributeModifiers");
        if (itemTag == null) {
            return;
        }
        if (itemTag.size() > 0) {
            itemTag.clear();
            nbti.setObject("AttributeModifiers", (Object)itemTag);
            if (sendToPlayer) {
                p.sendMessage(Msg.CustomAttribsRemoved.getValue(p, is, "Custom Attribute Data"));
            }
            else {
                fListener.getLog().append2(Msg.CustomAttribsRemoved.getValue(p, is, "Custom Attribute Data"));
            }
            p.getInventory().remove(is);
        }
    }
    
    public static void isProCosmeticsLegacy(final ItemStack is) {
        final NBTItem nbti = new NBTItem(is);
        nbti.hasKey("PROCOSMETICS");
    }
    
    static {
        LOGGER = LogManager.getLogger("IllegalStack/" + NBTApiStuff.class.getSimpleName());
    }
}
