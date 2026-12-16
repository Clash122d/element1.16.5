// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Entities;

import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.meta.ItemMeta;
import net.Zrips.CMILib.Locale.LC;
import org.bukkit.block.BlockState;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.ItemStack;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.Container.CMIText;
import net.Zrips.CMILib.CMILib;
import java.util.function.Function;
import java.util.Arrays;
import java.util.regex.Pattern;
import org.bukkit.entity.EntityType;
import java.util.HashMap;
import org.bukkit.entity.Entity;

public class CMIEntity
{
    private Entity ent;
    public static HashMap<EntityType, String> translatedNames;
    static String prefix;
    static String suffix;
    static Pattern pname;
    
    public static void initialize() {
        Arrays.stream(EntityType.values()).filter(type -> type != null).map((Function<? super EntityType, ?>)Enum::name).sorted().filter(name -> name != null).forEach(name -> {
            final EntityType ent = EntityType.valueOf(name);
            CMIEntity.translatedNames.put(ent, CMILib.getInstance().getConfigManager().getLocaleConfig().get("info.EntityType." + name.toLowerCase(), CMIText.firstToUpperCase(name.toUpperCase())));
        });
    }
    
    public CMIEntity(final Entity ent) {
        this.ent = ent;
    }
    
    public Entity getEnt() {
        return this.ent;
    }
    
    public void setEnt(final Entity ent) {
        this.ent = ent;
    }
    
    public String getName() {
        String name = CMIEntity.translatedNames.get(this.getEnt().getType());
        if (name == null) {
            name = this.getEnt().getCustomName();
        }
        if (name == null) {
            name = this.getEnt().getName();
        }
        return (name == null) ? this.getEnt().getType().name() : name;
    }
    
    public String getCustomName() {
        String name = null;
        if (this.getEnt() instanceof Player) {
            final Player player = (Player)this.getEnt();
            if (player.getDisplayName() != null) {
                name = player.getDisplayName();
            }
            else {
                name = player.getName();
            }
        }
        else {
            name = CMIEntity.translatedNames.get(this.getEnt().getType());
            if (this.getEnt().getCustomName() != null) {
                name = this.getEnt().getCustomName();
            }
            if (name == null) {
                name = this.getEnt().getName();
            }
        }
        return (name == null) ? this.getEnt().getType().name() : name;
    }
    
    public Inventory getInventory() {
        if (this.ent instanceof InventoryHolder) {
            final InventoryHolder holder = (InventoryHolder)this.ent;
            return holder.getInventory();
        }
        return null;
    }
    
    public static boolean isItemFrame(final Entity entity) {
        return entity != null && (entity.getType() == EntityType.ITEM_FRAME || (Version.isCurrentEqualOrHigher(Version.v1_17_R1) && entity.getType().toString().equals("GLOW_ITEM_FRAME")));
    }
    
    public static ItemStack setEntityType(final ItemStack is, final EntityType type) {
        try {
            final BlockStateMeta bsm = (BlockStateMeta)is.getItemMeta();
            final CreatureSpawner bs = (CreatureSpawner)bsm.getBlockState();
            bs.setSpawnedType(type);
            if (!Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                bs.setCreatureTypeByName(type.name());
            }
            bsm.setBlockState((BlockState)bs);
            String s = CMILib.getInstance().getLM().getMessage("info.EntityType." + type.toString().toLowerCase(), new Object[0]);
            final String cap = type.name().toLowerCase().replace("_", " ").substring(0, 1).toUpperCase() + type.name().toLowerCase().replace("_", " ").substring(1);
            s = (CMILib.getInstance().getLM().isString("info.EntityType." + type.toString().toLowerCase()) ? s : cap);
            if (!bsm.hasDisplayName()) {
                bsm.setDisplayName(LC.info_Spawner.getLocale("[type]", s));
            }
            is.setItemMeta((ItemMeta)bsm);
        }
        catch (final Throwable e) {
            is.setDurability(type.getTypeId());
        }
        return is;
    }
    
    public static String serialize(final Entity ent) {
        if (ent == null) {
            return null;
        }
        final StringBuilder str = new StringBuilder();
        str.append(CMIEntityType.getByType(ent.getType()).toString());
        if (ent.getCustomName() != null && !ent.getCustomName().isEmpty()) {
            str.append(";n" + CMIEntity.prefix);
            str.append(ent.getCustomName().replace(" ", "_"));
            str.append(CMIEntity.suffix);
        }
        return str.toString();
    }
    
    public static double getMaxHealth(final Entity entity) {
        if (!(entity instanceof LivingEntity)) {
            return 0.0;
        }
        final LivingEntity lentity = (LivingEntity)entity;
        if (Version.isCurrentEqualOrHigher(Version.v1_12_R1)) {
            final AttributeInstance attr = lentity.getAttribute(Attribute.GENERIC_MAX_HEALTH);
            return (attr == null) ? 0.0 : attr.getBaseValue();
        }
        return lentity.getMaxHealth();
    }
    
    static {
        CMIEntity.translatedNames = new HashMap<EntityType, String>();
        CMIEntity.prefix = "{";
        CMIEntity.suffix = "}";
        CMIEntity.pname = Pattern.compile("^(?i)(name|n)\\" + CMIEntity.prefix);
    }
}
