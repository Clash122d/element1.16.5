// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending.combo;

import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import com.jedk1.jedcore.util.RegenTempBlock;
import java.util.Collections;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.block.BlockFace;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import java.util.Iterator;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Set;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.Random;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class Crevice extends EarthAbility implements AddonAbility, ComboAbility
{
    private double range;
    private long regenDelay;
    private int randomDepth;
    private int avatarDepth;
    private long cooldown;
    private Location origin;
    private Location location;
    private Vector direction;
    private double travelled;
    private boolean skip;
    private long time;
    private List<List<TempBlock>> columns;
    private Random rand;
    
    public Crevice(final Player player) {
        super(player);
        this.columns = new ArrayList<List<TempBlock>>();
        this.rand = new Random();
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        this.createInstance();
    }
    
    public static void closeCrevice(final Player player) {
        final Block target = player.getTargetBlock((Set)null, 10);
        for (final Block near : GeneralMethods.getBlocksAroundPoint(target.getLocation(), 2.0)) {
            for (final Crevice c : getAbilities((Class)Crevice.class)) {
                for (final List<TempBlock> tbs : c.columns) {
                    for (final TempBlock tb : tbs) {
                        if (near.getLocation().equals((Object)tb.getLocation())) {
                            c.prepareRevert();
                            c.remove();
                        }
                    }
                }
            }
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.range = config.getDouble("Abilities.Earth.EarthCombo.Crevice.Range");
        this.regenDelay = config.getLong("Abilities.Earth.EarthCombo.Crevice.RevertDelay");
        this.randomDepth = config.getInt("Abilities.Earth.EarthCombo.Crevice.Depth");
        this.avatarDepth = config.getInt("Abilities.Earth.EarthCombo.Crevice.AvatarStateDepth");
        this.cooldown = config.getLong("Abilities.Earth.EarthCombo.Crevice.Cooldown");
    }
    
    private void createInstance() {
        this.origin = this.player.getTargetBlock((Set)null, 6).getLocation();
        if (this.isEarthbendable(this.origin.getBlock())) {
            final Location tempLoc = this.player.getLocation().clone();
            tempLoc.setPitch(0.0f);
            this.direction = tempLoc.getDirection().clone();
            this.origin.setDirection(tempLoc.getDirection());
            this.location = this.origin.clone();
            this.bPlayer.addCooldown((Ability)this);
            if (this.bPlayer.isAvatarState()) {
                this.randomDepth = this.avatarDepth;
            }
            this.start();
        }
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.prepareRevert();
            this.remove();
            return;
        }
        if (this.travelled < this.range && !this.skip) {
            this.advanceCrevice();
            return;
        }
        if (System.currentTimeMillis() > this.time + this.regenDelay) {
            this.prepareRevert();
            this.remove();
        }
    }
    
    public void remove() {
        this.prepareRevert();
        super.remove();
    }
    
    private void advanceCrevice() {
        switch (this.rand.nextInt(2)) {
            case 0: {
                if (this.location.getYaw() <= this.origin.getYaw()) {
                    this.location.setYaw(this.location.getYaw() + 40.0f);
                    this.direction = this.location.getDirection().clone();
                    break;
                }
                break;
            }
            case 1: {
                if (this.location.getYaw() >= this.origin.getYaw()) {
                    this.location.setYaw(this.location.getYaw() - 40.0f);
                    this.direction = this.location.getDirection().clone();
                    break;
                }
                break;
            }
            default: {
                this.direction = this.location.getDirection().clone();
                break;
            }
        }
        final Location tempLoc = this.location.clone();
        this.location = this.location.add(this.direction.multiply(1));
        playEarthbendingSound(tempLoc);
        this.location.getWorld().playSound(this.location, Sound.ENTITY_ZOMBIE_BREAK_WOODEN_DOOR, 0.5f, 0.5f);
        if (this.skip) {
            return;
        }
        ++this.travelled;
        if (this.travelled >= this.range) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "RaiseEarth", this.location)) {
            return;
        }
        if (!this.isTransparent(this.location.getBlock().getRelative(BlockFace.UP))) {
            this.location.add(0.0, 1.0, 0.0);
            if (!this.isTransparent(this.location.getBlock().getRelative(BlockFace.UP)) || !this.isEarthbendable(this.location.getBlock())) {
                this.skip = true;
                return;
            }
        }
        else if (this.isTransparent(this.location.getBlock()) || !this.isEarthbendable(this.location.getBlock())) {
            this.location.subtract(0.0, 1.0, 0.0);
            if (this.isTransparent(this.location.getBlock()) || !this.isEarthbendable(this.location.getBlock())) {
                this.skip = true;
                return;
            }
        }
        this.removePillar(tempLoc, this.randInt(this.randomDepth + 1 - 2, this.randomDepth + 1 + 2));
        this.removePillar(GeneralMethods.getRightSide(tempLoc, 1.0), this.randInt(this.randomDepth - 1, this.randomDepth + 1));
        this.removePillar(GeneralMethods.getLeftSide(tempLoc, 1.0), this.randInt(this.randomDepth - 1, this.randomDepth + 1));
    }
    
    private int randInt(final int min, final int max) {
        return this.rand.nextInt(max - min) + min;
    }
    
    private void removePillar(final Location location, final int depth) {
        final List<TempBlock> blocks = new ArrayList<TempBlock>();
        final Location tempLoc = location.clone().getBlock().getLocation();
        tempLoc.add(0.0, 1.0, 0.0);
        for (int i = 0; i < depth + 1 && tempLoc.getY() >= 2.0 && tempLoc.getY() <= 255.0; ++i) {
            if (!GeneralMethods.isRegionProtectedFromBuild(this.player, "Crevice", tempLoc) && (i != 0 || this.isTransparent(tempLoc.getBlock())) && (i <= 0 || this.isEarthbendable(tempLoc.getBlock()))) {
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(tempLoc, 1.0)) {
                    entity.setVelocity(new Vector(0.0, -0.75, 0.0));
                }
                blocks.add(TempBlockManager.createTempBlock(tempLoc.getBlock(), Material.AIR));
                tempLoc.subtract(0.0, 1.0, 0.0);
            }
        }
        Collections.reverse(blocks);
        this.columns.add(blocks);
    }
    
    private void prepareRevert() {
        for (int i = 0; i < this.columns.size(); ++i) {
            final List<TempBlock> tbs = this.columns.get(i);
            for (final TempBlock tb : tbs) {
                tb.revertBlock();
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(tb.getLocation(), 1.0)) {
                    entity.setVelocity(new Vector(0.0, 0.7, 0.0));
                }
                RegenTempBlock.addTempRegen(tb.getBlock(), Material.AIR, (byte)0, i * 50);
            }
        }
        this.columns.clear();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Crevice";
    }
    
    public boolean isHiddenAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public Object createNewComboInstance(final Player player) {
        return new Crevice(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combination = new ArrayList<ComboManager.AbilityInformation>();
        combination.add(new ComboManager.AbilityInformation("Collapse", ClickType.RIGHT_CLICK_BLOCK));
        combination.add(new ComboManager.AbilityInformation("Shockwave", ClickType.SHIFT_DOWN));
        combination.add(new ComboManager.AbilityInformation("Shockwave", ClickType.SHIFT_UP));
        combination.add(new ComboManager.AbilityInformation("Shockwave", ClickType.SHIFT_DOWN));
        return combination;
    }
    
    public String getInstructions() {
        return "Collapse (Right Click a block) > Shockwave (Tap Shift) > Shockwave (Tap Shift)";
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.EarthCombo.Crevice.Description");
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.EarthCombo.Crevice.Enabled");
    }
}
