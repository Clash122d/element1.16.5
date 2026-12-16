// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending;

import lombok.Generated;
import org.bukkit.event.HandlerList;
import com.jedk1.jedcore.JedCore;
import java.util.ArrayList;
import org.bukkit.util.Vector;
import org.bukkit.entity.Item;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import ru.elementcraft.commons.universal.util.RandomUtil;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.Arrays;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.block.Block;
import java.util.Random;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WakeFishing extends WaterAbility implements AddonAbility
{
    private final Random rand;
    private Block focusedBlock;
    private Location location;
    private int point;
    private long cooldown;
    private long duration;
    private long range;
    private long time;
    private final List<Material> fishes;
    
    public WakeFishing(final Player player) {
        super(player);
        this.fishes = Arrays.asList(Material.COD, Material.SALMON, Material.TROPICAL_FISH);
        this.rand = new Random();
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        if (this.prepare()) {
            this.start();
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Water.WakeFishing.Cooldown");
        this.duration = config.getLong("Abilities.Water.WakeFishing.Duration");
        this.range = config.getLong("Abilities.Water.WakeFishing.Range");
    }
    
    private boolean prepare() {
        final Block block = BlockSource.getWaterSourceBlock(this.player, (double)this.range, ClickType.SHIFT_DOWN, true, false, false);
        if (block != null && isWater(block) && block.getData() == 0) {
            this.focusedBlock = block;
            this.location = this.focusedBlock.getLocation();
            return true;
        }
        return false;
    }
    
    private boolean isFocused() {
        final Block block = BlockSource.getWaterSourceBlock(this.player, (double)this.range, ClickType.SHIFT_DOWN, true, false, false);
        return block != null && block.equals(this.focusedBlock);
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this) || !this.isFocused()) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time + this.duration) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        this.displayParticles();
        this.spawnFishRandom();
    }
    
    private void displayParticles() {
        ++this.point;
        if (this.point == 32) {
            this.point = 0;
        }
        for (int i = 0; i < 4; ++i) {
            ParticleEffect.WATER_SPLASH.display((Location)this.getCirclePoints(this.focusedBlock.getLocation().clone().add(0.5, 0.0, 0.5), 32, i * 90, 1.0).get(this.point), 0.0f, 0.0f, 0.0f, 0.05f, 3);
            ParticleEffect.WAKE.display((Location)this.getCirclePoints(this.focusedBlock.getLocation().clone().add(0.5, -0.6, 0.5), 32, i * 90, 1.0).get(this.point), 0.0f, 0.0f, 0.0f, 0.02f, 1);
        }
        ParticleEffect.SMOKE.display(this.focusedBlock.getLocation().clone().add(0.5, 0.5, 0.5), 0.0f, 0.0f, 0.0f, 0.001f, 2);
    }
    
    private void spawnFishRandom() {
        if (this.rand.nextInt(50) == 0) {
            final Location spawnLocation = this.focusedBlock.getLocation().clone().add(0.5, 1.5, 0.5);
            final ItemStack fish = new ItemStack((Material)RandomUtil.Companion.randomElement((Collection)this.fishes), 1);
            final Item item = this.player.getWorld().dropItemNaturally(this.focusedBlock.getLocation().clone().add(0.5, 1.5, 0.5), fish);
            final Vector direction = this.player.getEyeLocation().toVector().subtract(spawnLocation.toVector()).normalize();
            item.setVelocity(direction.multiply(0.25));
            Bukkit.getPluginManager().callEvent((Event)new InternalFishEvent(this.player));
        }
    }
    
    private List<Location> getCirclePoints(final Location location, final int points, final int startAngle, final double size) {
        final List<Location> locations = new ArrayList<Location>();
        for (int i = 0; i < 360; i += 360 / points) {
            final double angle = i * 3.141592653589793 / 180.0;
            final double x = size * Math.cos(angle + startAngle);
            final double z = size * Math.sin(angle + startAngle);
            final Location loc = location.clone();
            loc.add(x, 1.0, z);
            locations.add(loc);
        }
        return locations;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public String getName() {
        return "WakeFishing";
    }
    
    public boolean isHarmlessAbility() {
        return true;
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Water.WakeFishing.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Water.WakeFishing.Enabled");
    }
    
    public static class InternalFishEvent extends Event
    {
        private final Player player;
        private static final HandlerList HANDLERS;
        
        public static HandlerList getHandlerList() {
            return InternalFishEvent.HANDLERS;
        }
        
        public HandlerList getHandlers() {
            return InternalFishEvent.HANDLERS;
        }
        
        @Generated
        public Player getPlayer() {
            return this.player;
        }
        
        @Generated
        public InternalFishEvent(final Player player) {
            this.player = player;
        }
        
        static {
            HANDLERS = new HandlerList();
        }
    }
}
