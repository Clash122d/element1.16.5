// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending.combo;

import lombok.Generated;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.util.Vector;
import org.bukkit.entity.Entity;
import com.jedk1.jedcore.util.RegenTempBlock;
import org.bukkit.Material;
import java.util.Iterator;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.waterbending.Torrent;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.block.Block;
import java.util.List;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class Maelstrom extends WaterAbility implements AddonAbility, ComboAbility
{
    private int depth;
    private int range;
    private long cooldown;
    private long duration;
    private final List<Block> pool;
    private final List<Block> wave;
    private Location origin;
    private int step;
    private int levelStep;
    private int angle;
    private boolean canRemove;
    private long start;
    
    public Maelstrom(final Player player) {
        super(player);
        this.pool = new ArrayList<Block>();
        this.wave = new ArrayList<Block>();
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this) || hasAbility(player, (Class)Maelstrom.class)) {
            return;
        }
        this.setFields();
        if (this.setOrigin()) {
            this.start();
            this.bPlayer.addCooldown((Ability)this);
            final Torrent t = (Torrent)getAbility(player, (Class)Torrent.class);
            if (t != null) {
                t.remove();
            }
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Water.WaterCombo.Maelstrom.Cooldown");
        this.duration = config.getLong("Abilities.Water.WaterCombo.Maelstrom.Duration");
        this.depth = config.getInt("Abilities.Water.WaterCombo.Maelstrom.MaxDepth");
        this.range = config.getInt("Abilities.Water.WaterCombo.Maelstrom.Range");
        this.canRemove = true;
        this.start = System.currentTimeMillis();
    }
    
    public boolean setOrigin() {
        final Block block = BlockSource.getWaterSourceBlock(this.player, (double)this.range, ClickType.LEFT_CLICK, true, false, false);
        if (block == null) {
            return false;
        }
        if (!this.isTransparent(block.getRelative(BlockFace.UP))) {
            return false;
        }
        for (int i = 0; i < this.depth; ++i) {
            if (!isWater(block.getRelative(BlockFace.DOWN, i))) {
                this.setDepth(i - 1);
                break;
            }
        }
        if (this.getDepth() < 3) {
            return false;
        }
        this.origin = block.getLocation().clone();
        for (final Location l : GeneralMethods.getCircle(this.origin, this.getDepth(), 1, false, false, 0)) {
            if (!isWater(l.getBlock())) {
                return false;
            }
        }
        return true;
    }
    
    public void progress() {
        if (this.player == null || !this.player.isOnline() || this.player.getWorld() != this.origin.getWorld()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.start + this.duration) {
            this.remove();
            return;
        }
        this.removeWater(false);
        this.playAnimation();
        this.dragEntities();
        if (this.canRemove && (this.step == 0 || this.step % 20 == 0)) {
            if (this.levelStep < this.getDepth()) {
                ++this.levelStep;
                this.removeWater(true);
            }
            if (this.step == 20) {
                this.step = 0;
            }
        }
        ++this.step;
    }
    
    public void removeWater(final boolean increase) {
        if (increase) {
            this.pool.clear();
            for (int i = 0; i < this.levelStep; ++i) {
                for (final Location l : GeneralMethods.getCircle(this.origin.clone().subtract(0.0, (double)i, 0.0), this.levelStep - i, 1, false, false, 0)) {
                    if (!isWater(l.getBlock()) && !this.isTransparent(l.getBlock())) {
                        this.canRemove = false;
                        break;
                    }
                    if (this.pool.contains(l.getBlock())) {
                        continue;
                    }
                    this.pool.add(l.getBlock());
                }
            }
        }
        for (final Block b : this.pool) {
            if (this.wave.contains(b)) {
                continue;
            }
            RegenTempBlock.addTempRegen(b, Material.AIR, (byte)0, 100L);
        }
    }
    
    public void dragEntities() {
        for (final Block b : this.pool) {
            if (this.pool.indexOf(b) % 3 == 0) {
                final Location l = b.getLocation();
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(l, 1.5)) {
                    final Vector direction = GeneralMethods.getDirection(entity.getLocation(), this.origin.clone().subtract(-0.5, (double)(this.levelStep - 1), -0.5));
                    entity.setVelocity(direction.multiply(0.2));
                }
            }
        }
    }
    
    public void playAnimation() {
        this.wave.clear();
        final int waves = 5;
        int newAngle = this.angle;
        for (int i = 0; i < this.levelStep; ++i) {
            for (int degree = 0; degree < 5; ++degree) {
                final double size = this.levelStep - i - 1;
                final double angle = (newAngle + degree * 72.0) * 3.141592653589793 / 180.0;
                final double x = size * Math.cos(angle);
                final double z = size * Math.sin(angle);
                final Location loc = this.origin.clone();
                loc.add(x + 0.5, -(i - 0.5), z + 0.5);
                final Block b = loc.getBlock();
                for (int j = 0; j < 2; ++j) {
                    this.wave.add(b.getRelative(BlockFace.DOWN, j));
                    RegenTempBlock.addTempRegen(b.getRelative(BlockFace.DOWN, j), Material.WATER, (byte)1, 0L);
                    ParticleEffect.WATER_SPLASH.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 3, loc, 257.0);
                }
            }
            newAngle += 15;
        }
        this.angle += this.levelStep * 2;
    }
    
    public Location getLocation() {
        return this.origin;
    }
    
    public String getName() {
        return "Maelstrom";
    }
    
    public boolean isHiddenAbility() {
        return true;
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
    
    public Object createNewComboInstance(final Player player) {
        return new Maelstrom(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combination = new ArrayList<ComboManager.AbilityInformation>();
        combination.add(new ComboManager.AbilityInformation("WaterBubble", ClickType.SHIFT_DOWN));
        combination.add(new ComboManager.AbilityInformation("Torrent", ClickType.LEFT_CLICK));
        combination.add(new ComboManager.AbilityInformation("Torrent", ClickType.LEFT_CLICK));
        return combination;
    }
    
    public String getInstructions() {
        return "WaterBubble (Hold Shift) > Torrent (Left Click) > Torrent (Left Click)";
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Water.WaterCombo.Maelstrom.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Water.WaterCombo.Maelstrom.Enabled");
    }
    
    @Generated
    public int getDepth() {
        return this.depth;
    }
    
    @Generated
    public int getRange() {
        return this.range;
    }
    
    @Generated
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public List<Block> getPool() {
        return this.pool;
    }
    
    @Generated
    public List<Block> getWave() {
        return this.wave;
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public int getStep() {
        return this.step;
    }
    
    @Generated
    public int getLevelStep() {
        return this.levelStep;
    }
    
    @Generated
    public int getAngle() {
        return this.angle;
    }
    
    @Generated
    public boolean isCanRemove() {
        return this.canRemove;
    }
    
    @Generated
    public long getStart() {
        return this.start;
    }
    
    @Generated
    public void setDepth(final int depth) {
        this.depth = depth;
    }
    
    @Generated
    public void setRange(final int range) {
        this.range = range;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setDuration(final long duration) {
        this.duration = duration;
    }
    
    @Generated
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    @Generated
    public void setStep(final int step) {
        this.step = step;
    }
    
    @Generated
    public void setLevelStep(final int levelStep) {
        this.levelStep = levelStep;
    }
    
    @Generated
    public void setAngle(final int angle) {
        this.angle = angle;
    }
    
    @Generated
    public void setCanRemove(final boolean canRemove) {
        this.canRemove = canRemove;
    }
    
    @Generated
    public void setStart(final long start) {
        this.start = start;
    }
}
