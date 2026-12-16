// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.lang.reflect.Field;
import net.minecraft.server.v1_16_R3.EntityArrow;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftArrow;
import java.util.ListIterator;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.jedk1.jedcore.JedCore;
import com.jedk1.jedcore.util.VersionUtil;
import com.projectkorra.projectkorra.ability.Ability;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.jedk1.jedcore.JCMethods;
import java.util.Map;
import org.bukkit.util.Vector;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import java.util.Set;
import java.util.UUID;
import java.util.List;
import org.bukkit.entity.Arrow;
import java.util.concurrent.ConcurrentMap;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.MetalAbility;

public class MetalHook extends MetalAbility implements AddonAbility
{
    private long cooldown;
    private int range;
    private int maxhooks;
    private int totalHooks;
    private int hooksUsed;
    private boolean nosource;
    private boolean hasHook;
    private boolean wasSprinting;
    private long time;
    private Location destination;
    private final ConcurrentMap<Arrow, Boolean> hooks;
    private final List<UUID> hookIds;
    private static final Set<Material> CHESTPLATES;
    private static final Set<Material> METALS;
    
    public MetalHook(final Player player) {
        super(player);
        this.hooks = new ConcurrentHashMap<Arrow, Boolean>();
        this.hookIds = new ArrayList<UUID>();
        if (!this.bPlayer.canBend((CoreAbility)this) || !this.bPlayer.canMetalbend()) {
            return;
        }
        if (hasAbility(player, (Class)MetalHook.class)) {
            final MetalHook mh = (MetalHook)getAbility(player, (Class)MetalHook.class);
            mh.launchHook();
            return;
        }
        this.setFields();
        if (!this.hasRequiredInv()) {
            return;
        }
        this.wasSprinting = player.isSprinting();
        this.start();
        this.launchHook();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Earth.MetalHook.Cooldown");
        this.range = config.getInt("Abilities.Earth.MetalHook.Range");
        this.maxhooks = config.getInt("Abilities.Earth.MetalHook.MaxHooks");
        this.totalHooks = config.getInt("Abilities.Earth.MetalHook.TotalHooks");
        this.nosource = config.getBoolean("Abilities.Earth.MetalHook.RequireItem");
    }
    
    public void progress() {
        if (this.player == null || !this.player.isOnline() || this.player.isDead()) {
            this.removeAllArrows();
            this.resetFlight();
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this) || this.hooks.isEmpty()) {
            this.removeAllArrows();
            this.resetFlight();
            this.remove();
            return;
        }
        if (!this.wasSprinting && this.player.isSprinting()) {
            this.removeAllArrows();
            this.resetFlight();
            this.remove();
            return;
        }
        this.wasSprinting = this.player.isSprinting();
        if (this.player.isSneaking()) {
            this.player.setVelocity(new Vector());
            if (System.currentTimeMillis() > this.time + 1000L) {
                this.removeAllArrows();
                this.resetFlight();
                this.remove();
                return;
            }
        }
        else {
            this.time = System.currentTimeMillis();
        }
        final Vector target = new Vector();
        for (final Map.Entry<Arrow, Boolean> value : this.hooks.entrySet()) {
            final Arrow arrow = value.getKey();
            arrow.setTicksLived(1);
            changeArrowLive(arrow);
            if (arrow.isDead() || this.player.getWorld() != arrow.getWorld() || this.player.getLocation().clone().add(0.0, 1.0, 0.0).distance(arrow.getLocation()) > this.range) {
                this.hooks.remove(arrow);
                this.hookIds.remove(arrow.getUniqueId());
                arrow.remove();
            }
            else {
                if (arrow.isOnGround()) {
                    value.setValue(true);
                    this.hasHook = true;
                }
                else {
                    value.setValue(false);
                }
                for (final Location location : JCMethods.getLinePoints(this.player.getLocation().clone().add(0.0, 1.0, 0.0), arrow.getLocation(), (int)this.player.getLocation().clone().add(0.0, 1.0, 0.0).distance(arrow.getLocation()) * 2)) {
                    GeneralMethods.displayColoredParticle(location, "#CCCCCC");
                }
                if (!value.getValue()) {
                    continue;
                }
                target.add(GeneralMethods.getDirection(this.player.getLocation().clone().add(0.0, 1.0, 0.0), arrow.getLocation()));
            }
        }
        if (this.hasHook) {
            this.destination = this.player.getLocation().clone().add(target);
            if (this.player.getLocation().distance(this.destination) > 2.0) {
                this.player.setFlying(false);
                final double velocity = 0.8;
                GeneralMethods.setVelocity((Entity)this.player, target.clone().normalize().multiply(0.8));
            }
            else if (this.player.getLocation().distance(this.destination) < 2.0 && this.player.getLocation().distance(this.destination) >= 1.0) {
                this.player.setFlying(false);
                final double velocity = 0.35;
                GeneralMethods.setVelocity((Entity)this.player, target.clone().normalize().multiply(0.35));
            }
            else {
                GeneralMethods.setVelocity((Entity)this.player, new Vector());
                if (this.player.getAllowFlight()) {
                    this.player.setFlying(true);
                }
            }
        }
    }
    
    public void remove() {
        if (this.player.isOnline()) {
            this.bPlayer.addCooldown((Ability)this);
        }
        super.remove();
    }
    
    public void launchHook() {
        if (!this.hasRequiredInv()) {
            return;
        }
        final Vector dir = GeneralMethods.getDirection(this.player.getEyeLocation(), VersionUtil.getTargetedLocation(this.player, this.range, new Material[0]));
        if (!this.hookIds.isEmpty() && this.hookIds.size() > this.maxhooks - 1) {
            for (final Arrow a : this.hooks.keySet()) {
                if (a.getUniqueId().equals(this.hookIds.get(0))) {
                    this.hooks.remove(a);
                    this.hookIds.remove(0);
                    a.remove();
                    break;
                }
            }
        }
        if (this.totalHooks > 0 && this.hooksUsed++ > this.totalHooks) {
            this.remove();
            return;
        }
        final Arrow a2 = this.player.getWorld().spawnArrow(this.player.getEyeLocation().add(this.player.getLocation().clone().getDirection().multiply(2)), dir, 3.0f, 0.0f);
        a2.setMetadata("metalhook", (MetadataValue)new FixedMetadataValue((Plugin)JedCore.plugin, (Object)"1"));
        a2.setPickupStatus(AbstractArrow.PickupStatus.DISALLOWED);
        this.hooks.put(a2, false);
        this.hookIds.add(a2.getUniqueId());
    }
    
    public void removeAllArrows() {
        for (final Arrow a : this.hooks.keySet()) {
            a.remove();
        }
    }
    
    public void resetFlight() {
    }
    
    public boolean hasRequiredInv() {
        if (this.nosource) {
            return true;
        }
        if (this.player.getInventory().getChestplate() != null) {
            final Material playerChest = this.player.getInventory().getChestplate().getType();
            if (MetalHook.CHESTPLATES.contains(playerChest)) {
                return true;
            }
        }
        for (final ItemStack items : this.player.getInventory()) {
            if (items != null && MetalHook.METALS.contains(items.getType())) {
                return true;
            }
        }
        return false;
    }
    
    public int getMaxHooks() {
        return this.maxhooks;
    }
    
    public void setMaxHooks(final int maxhooks) {
        this.maxhooks = maxhooks;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "MetalHook";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.MetalHook.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.MetalHook.Enabled");
    }
    
    private static void changeArrowLive(final Arrow arrow) {
        final CraftArrow craftArrow = (CraftArrow)arrow;
        final EntityArrow entityArrow = craftArrow.getHandle();
        try {
            final Class<?> clazz = entityArrow.getClass().getSuperclass();
            final Field field = clazz.getDeclaredField("c");
            field.setAccessible(true);
            field.set(entityArrow, 0);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        CHESTPLATES = new HashSet<Material>(Arrays.asList(Material.IRON_CHESTPLATE, Material.CHAINMAIL_CHESTPLATE));
        METALS = new HashSet<Material>(Arrays.asList(Material.IRON_INGOT, Material.IRON_BLOCK));
    }
}
