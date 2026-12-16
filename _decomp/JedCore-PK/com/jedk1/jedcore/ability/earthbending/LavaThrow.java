// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import com.jedk1.jedcore.JedCore;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.util.Vector;
import com.jedk1.jedcore.util.RegenTempBlock;
import org.bukkit.block.BlockFace;
import com.jedk1.jedcore.util.VersionUtil;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import java.util.List;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.ArrayList;
import java.util.Random;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class LavaThrow extends LavaAbility implements AddonAbility
{
    private long cooldown;
    private int range;
    private double damage;
    private int sourceRange;
    private long sourceRegen;
    private int shotMax;
    private int fireTicks;
    private Location location;
    private int shots;
    private ConcurrentHashMap<Location, Location> blasts;
    
    public LavaThrow(final Player player) {
        super(player);
        this.blasts = new ConcurrentHashMap<Location, Location>();
        if (hasAbility(player, (Class)LavaThrow.class)) {
            createBlast(player);
            return;
        }
        if (!this.bPlayer.canBend((CoreAbility)this) || !this.bPlayer.canLavabend()) {
            return;
        }
        this.setFields();
        (this.location = player.getLocation()).setPitch(0.0f);
        this.location = this.location.toVector().add(this.location.getDirection().multiply(this.sourceRange)).toLocation(this.location.getWorld());
        this.sourceRange = Math.round((float)(this.sourceRange / 2));
        if (this.prepare()) {
            this.createBlast();
            this.start();
        }
    }
    
    public static Block getRandomSourceBlock(final Location location, final int radius) {
        final Random rand = new Random();
        final List<Integer> checked = new ArrayList<Integer>();
        final List<Block> blocks = GeneralMethods.getBlocksAroundPoint(location, (double)radius);
        for (int i = 0; i < blocks.size(); ++i) {
            int index;
            for (index = rand.nextInt(blocks.size()); checked.contains(index); index = rand.nextInt(blocks.size())) {}
            checked.add(index);
            final Block block = blocks.get(index);
            if (block != null && LavaAbility.isLava(block)) {
                return block;
            }
        }
        return null;
    }
    
    public static void createBlast(final Player player) {
        if (hasAbility(player, (Class)LavaThrow.class)) {
            final LavaThrow lt = (LavaThrow)getAbility(player, (Class)LavaThrow.class);
            if (lt.shots < lt.shotMax) {
                lt.createBlast();
            }
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Earth.LavaThrow.Cooldown");
        this.range = config.getInt("Abilities.Earth.LavaThrow.Range");
        this.damage = config.getDouble("Abilities.Earth.LavaThrow.Damage");
        this.sourceRange = config.getInt("Abilities.Earth.LavaThrow.SourceGrabRange");
        this.sourceRegen = config.getLong("Abilities.Earth.LavaThrow.SourceRegenDelay");
        this.shotMax = config.getInt("Abilities.Earth.LavaThrow.MaxShots");
        this.fireTicks = config.getInt("Abilities.Earth.LavaThrow.FireTicks");
    }
    
    public void progress() {
        if (this.player == null || this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.player.getWorld() != this.location.getWorld()) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (this.shots >= this.shotMax) {
            this.bPlayer.addCooldown((Ability)this);
        }
        this.handleBlasts();
        if (this.blasts.isEmpty()) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
        }
    }
    
    private boolean prepare() {
        final Block block = getRandomSourceBlock(this.location, 3);
        return block != null;
    }
    
    public void createBlast() {
        final Block source = getRandomSourceBlock(this.location, 3);
        if (source != null) {
            ++this.shots;
            final Vector direction = GeneralMethods.getDirection(this.player.getLocation(), VersionUtil.getTargetedLocation(this.player, this.range, Material.WATER, Material.WATER, Material.LAVA)).normalize();
            final Location origin = source.getLocation().clone().add(0.0, 2.0, 0.0);
            final Location head = origin.clone();
            head.setDirection(direction);
            this.blasts.put(head, origin);
            RegenTempBlock.addTempRegenLiquid(source.getRelative(BlockFace.UP), Material.LAVA, 0, 200L);
            RegenTempBlock.addTempRegen(source, Material.AIR, (byte)0, this.sourceRegen);
        }
    }
    
    public void handleBlasts() {
        for (final Location l : this.blasts.keySet()) {
            Location head = l.clone();
            final Location origin = this.blasts.get(l);
            if (l.distance(origin) > this.range) {
                this.blasts.remove(l);
            }
            else {
                head = head.add(head.getDirection().multiply(1));
                RegenTempBlock.addTempRegenLiquid(l.getBlock(), Material.LAVA, 0, 200L);
                ParticleEffect.LAVA.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 1, head, 257.0);
                boolean hit = false;
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(l, 2.0)) {
                    if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId()) {
                        DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                        this.blasts.remove(l);
                        hit = true;
                        entity.setFireTicks(this.fireTicks);
                    }
                }
                if (hit) {
                    continue;
                }
                this.blasts.remove(l);
                this.blasts.put(head, origin);
            }
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public String getName() {
        return "LavaThrow";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.LavaThrow.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.LavaThrow.Enabled");
    }
}
