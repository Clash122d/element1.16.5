// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending;

import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import org.bukkit.Location;
import org.bukkit.Effect;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.event.block.BlockBreakEvent;
import com.projectkorra.projectkorra.BendingPlayer;
import java.util.Iterator;
import org.bukkit.Server;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import java.util.Map;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class Tremorsense extends EarthAbility
{
    @Deprecated
    private static final Map<Block, Player> BLOCKS;
    private byte lightThreshold;
    private int maxDepth;
    private int radius;
    private long cooldown;
    private Block block;
    private int stickyRange;
    
    public Tremorsense(final Player player, final boolean clicked) {
        super(player);
        if (!this.bPlayer.canBendIgnoreBinds(this)) {
            return;
        }
        final Tremorsense oldTremorsense = CoreAbility.getAbility(player, Tremorsense.class);
        if (oldTremorsense != null) {
            oldTremorsense.remove();
            return;
        }
        this.setFields();
        final byte lightLevel = player.getLocation().getBlock().getLightLevel();
        if (lightLevel < this.lightThreshold && this.isEarthbendable(player.getLocation().getBlock().getRelative(BlockFace.DOWN))) {
            if (clicked) {
                this.bPlayer.addCooldown(this);
                this.activate();
            }
            this.start();
        }
    }
    
    public static void manage(final Server server) {
        for (final Player player : server.getOnlinePlayers()) {
            if (canTremorSense(player) && !CoreAbility.hasAbility(player, Tremorsense.class)) {
                new Tremorsense(player, false);
            }
        }
    }
    
    public static boolean canTremorSense(final Player player) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        return bPlayer != null && bPlayer.canBendIgnoreBindsCooldowns(CoreAbility.getAbility("Tremorsense"));
    }
    
    @Deprecated
    public static Map<Block, Player> getBlocks() {
        return Tremorsense.BLOCKS;
    }
    
    public void onBlockBreak(final BlockBreakEvent event) {
        this.tryToSetGlowBlock();
    }
    
    private void setFields() {
        this.maxDepth = CoreAbility.getConfig().getInt("Abilities.Earth.Tremorsense.MaxDepth");
        this.radius = CoreAbility.getConfig().getInt("Abilities.Earth.Tremorsense.Radius");
        this.lightThreshold = (byte)CoreAbility.getConfig().getInt("Abilities.Earth.Tremorsense.LightThreshold");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Earth.Tremorsense.Cooldown");
        this.stickyRange = CoreAbility.getConfig().getInt("Abilities.Earth.Tremorsense.StickyRange");
    }
    
    private void activate() {
        final Block block = this.player.getLocation().getBlock().getRelative(BlockFace.DOWN);
        for (int i = -this.radius; i <= this.radius; ++i) {
            for (int j = -this.radius; j <= this.radius; ++j) {
                boolean earth = false;
                boolean foundAir = false;
                Block smokeBlock = null;
                for (int k = 0; k <= this.maxDepth; ++k) {
                    final Block blocki = block.getRelative(BlockFace.EAST, i).getRelative(BlockFace.NORTH, j).getRelative(BlockFace.DOWN, k);
                    if (!GeneralMethods.isRegionProtectedFromBuild(this, blocki.getLocation())) {
                        if (this.isEarthbendable(blocki) && !earth) {
                            earth = true;
                            smokeBlock = blocki;
                        }
                        else {
                            if (!this.isEarthbendable(blocki) && earth) {
                                foundAir = true;
                                break;
                            }
                            if (!this.isEarthbendable(blocki) && !earth && blocki.getType() != Material.AIR) {
                                break;
                            }
                        }
                    }
                }
                if (foundAir) {
                    smokeBlock.getWorld().playEffect(smokeBlock.getRelative(BlockFace.UP).getLocation(), Effect.SMOKE, 4, this.radius);
                }
            }
        }
    }
    
    private void tryToSetGlowBlock() {
        final Block standBlock = this.player.getLocation().getBlock().getRelative(BlockFace.DOWN);
        if (!this.bPlayer.isTremorSensing()) {
            if (this.block != null) {
                this.remove();
            }
            return;
        }
        final boolean isBendable = this.isEarthbendable(standBlock);
        if (isBendable && this.block == null) {
            this.block = standBlock;
            this.player.sendBlockChange(this.block.getLocation(), Material.GLOWSTONE, (byte)1);
        }
        else if (isBendable && !this.block.equals(standBlock)) {
            this.revertGlowBlock();
            this.block = standBlock;
            this.player.sendBlockChange(this.block.getLocation(), Material.GLOWSTONE, (byte)1);
        }
        else {
            if (this.block == null) {
                return;
            }
            if (!this.player.getWorld().equals(this.block.getWorld())) {
                this.remove();
                return;
            }
            if (!isBendable) {
                if (this.stickyRange > 0) {
                    if (standBlock.getLocation().distanceSquared(this.block.getLocation()) > this.stickyRange * this.stickyRange) {
                        this.revertGlowBlock();
                    }
                }
                else {
                    this.revertGlowBlock();
                }
            }
        }
    }
    
    public void revertGlowBlock() {
        if (this.block != null) {
            this.player.sendBlockChange(this.block.getLocation(), this.block.getBlockData().getMaterial(), this.block.getData());
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        this.revertGlowBlock();
    }
    
    @Override
    public long getProgressDelay() {
        return 200L;
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this) || this.player.getLocation().getBlock().getLightLevel() > this.lightThreshold) {
            this.remove();
            return;
        }
        this.tryToSetGlowBlock();
    }
    
    @Override
    public String getName() {
        return "Tremorsense";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Generated
    public byte getLightThreshold() {
        return this.lightThreshold;
    }
    
    @Generated
    public int getMaxDepth() {
        return this.maxDepth;
    }
    
    @Generated
    public int getRadius() {
        return this.radius;
    }
    
    @Generated
    public Block getBlock() {
        return this.block;
    }
    
    @Generated
    public int getStickyRange() {
        return this.stickyRange;
    }
    
    @Generated
    public void setLightThreshold(final byte lightThreshold) {
        this.lightThreshold = lightThreshold;
    }
    
    @Generated
    public void setMaxDepth(final int maxDepth) {
        this.maxDepth = maxDepth;
    }
    
    @Generated
    public void setRadius(final int radius) {
        this.radius = radius;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setBlock(final Block block) {
        this.block = block;
    }
    
    @Generated
    public void setStickyRange(final int stickyRange) {
        this.stickyRange = stickyRange;
    }
    
    static {
        BLOCKS = new ConcurrentHashMap<Block, Player>();
    }
}
