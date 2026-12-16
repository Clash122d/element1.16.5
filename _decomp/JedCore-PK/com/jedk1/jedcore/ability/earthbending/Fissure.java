// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import com.jedk1.jedcore.JedCore;
import com.jedk1.jedcore.util.RegenTempBlock;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.jedk1.jedcore.util.VersionUtil;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.Collections;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Set;
import java.util.Iterator;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.util.BlockIterator;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import java.util.Random;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class Fissure extends LavaAbility implements AddonAbility
{
    static Random rand;
    private int slapRange;
    private int maxWidth;
    private long slapDelay;
    private long duration;
    private long cooldown;
    private Location location;
    private Vector direction;
    private Vector blockdirection;
    private long time;
    private long step;
    private int slap;
    private int width;
    private boolean progressed;
    private List<Location> centerSlap;
    private List<Block> blocks;
    
    public Fissure(final Player player) {
        super(player);
        this.centerSlap = new ArrayList<Location>();
        this.blocks = new ArrayList<Block>();
        if (!this.bPlayer.canBend((CoreAbility)this) || hasAbility(player, (Class)Fissure.class) || !this.bPlayer.canLavabend()) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        this.step = System.currentTimeMillis() + this.slapDelay;
        (this.location = player.getLocation().clone()).setPitch(0.0f);
        this.direction = this.location.getDirection();
        this.blockdirection = this.direction.clone().setX((float)Math.round(this.direction.getX()));
        this.blockdirection = this.blockdirection.setZ((float)Math.round(this.direction.getZ()));
        if (this.prepareLine()) {
            this.start();
            this.bPlayer.addCooldown((Ability)this);
        }
    }
    
    public static void performAction(final Player player) {
        if (hasAbility(player, (Class)Fissure.class)) {
            ((Fissure)getAbility(player, (Class)Fissure.class)).performAction();
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.slapRange = config.getInt("Abilities.Earth.Fissure.SlapRange");
        this.maxWidth = config.getInt("Abilities.Earth.Fissure.MaxWidth");
        this.slapDelay = config.getInt("Abilities.Earth.Fissure.SlapDelay");
        this.duration = config.getInt("Abilities.Earth.Fissure.Duration");
        this.cooldown = config.getInt("Abilities.Earth.Fissure.Cooldown");
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.step && this.slap <= this.centerSlap.size()) {
            this.time = System.currentTimeMillis();
            this.step = System.currentTimeMillis() + this.slapDelay;
            this.slapCenter();
            ++this.slap;
        }
        if (System.currentTimeMillis() > this.time + this.duration) {
            this.remove();
        }
    }
    
    private boolean prepareLine() {
        this.direction = this.player.getEyeLocation().getDirection().setY(0).normalize();
        this.blockdirection = this.direction.clone().setX((float)Math.round(this.direction.getX()));
        this.blockdirection = this.blockdirection.setZ((float)Math.round(this.direction.getZ()));
        final Location origin = this.player.getLocation().add(0.0, -1.0, 0.0).add(this.blockdirection.multiply(2));
        if (isEarthbendable(this.player, origin.getBlock())) {
            final BlockIterator bi = new BlockIterator(this.player.getWorld(), origin.toVector(), this.direction, 0.0, this.slapRange);
            while (bi.hasNext()) {
                Block b = bi.next();
                if (b != null && b.getY() > 1 && b.getY() < 255) {
                    while (!isEarthbendable(this.player, b)) {
                        b = b.getRelative(BlockFace.DOWN);
                        if (b == null) {
                            break;
                        }
                        if (b.getY() < 1) {
                            break;
                        }
                        if (b.getY() > 255) {
                            break;
                        }
                        if (isEarthbendable(this.player, b)) {
                            break;
                        }
                    }
                    while (!this.isTransparent(b.getRelative(BlockFace.UP))) {
                        b = b.getRelative(BlockFace.UP);
                        if (b == null) {
                            break;
                        }
                        if (b.getY() < 1) {
                            break;
                        }
                        if (b.getY() > 255) {
                            break;
                        }
                        if (isEarthbendable(this.player, b.getRelative(BlockFace.UP))) {
                            break;
                        }
                    }
                    if (!isEarthbendable(this.player, b)) {
                        break;
                    }
                    this.centerSlap.add(b.getLocation());
                }
            }
            return true;
        }
        return false;
    }
    
    private void slapCenter() {
        for (final Location location : this.centerSlap) {
            if (this.centerSlap.indexOf(location) <= this.slap) {
                this.addTempBlock(location.getBlock(), Material.LAVA);
            }
        }
        if (this.slap >= this.centerSlap.size()) {
            this.progressed = true;
        }
    }
    
    private void performAction() {
        if (this.width < this.maxWidth) {
            this.expandFissure();
        }
        else if (this.width >= this.maxWidth && this.blocks.contains(this.player.getTargetBlock((Set)null, 10))) {
            this.forceRevert();
        }
    }
    
    private void expandFissure() {
        if (this.progressed && this.width <= this.maxWidth) {
            ++this.width;
            for (final Location location : this.centerSlap) {
                final Block left = location.getBlock().getRelative(this.getLeftBlockFace(GeneralMethods.getCardinalDirection(this.blockdirection)), this.width);
                this.expand(left);
                final Block right = location.getBlock().getRelative(this.getLeftBlockFace(GeneralMethods.getCardinalDirection(this.blockdirection)).getOppositeFace(), this.width);
                this.expand(right);
            }
        }
        Collections.reverse(this.blocks);
    }
    
    private void expand(Block block) {
        if (block != null && block.getY() > 1 && block.getY() < 255) {
            while (!isEarthbendable(this.player, block)) {
                block = block.getRelative(BlockFace.DOWN);
                if (block == null) {
                    break;
                }
                if (block.getY() < 1) {
                    break;
                }
                if (block.getY() > 255) {
                    break;
                }
                if (isEarthbendable(this.player, block)) {
                    break;
                }
            }
            while (!isTransparent(this.player, block.getRelative(BlockFace.UP))) {
                block = block.getRelative(BlockFace.UP);
                if (block == null) {
                    break;
                }
                if (block.getY() < 1) {
                    break;
                }
                if (block.getY() > 255) {
                    break;
                }
                if (isEarthbendable(this.player, block.getRelative(BlockFace.UP))) {
                    break;
                }
            }
            if (!isEarthbendable(this.player, block)) {
                return;
            }
            this.addTempBlock(block, Material.LAVA);
        }
    }
    
    private void addTempBlock(final Block block, final Material material) {
        ParticleEffect.LAVA.display(block.getLocation(), 0.0f, 0.0f, 0.0f, 0.0f, 1);
        playEarthbendingSound(block.getLocation());
        if (VersionUtil.isPassiveSand(block)) {
            VersionUtil.revertSand(block);
        }
        TempBlockManager.createTempBlockWithLevel(block, material, 0);
        this.blocks.add(block);
    }
    
    public BlockFace getLeftBlockFace(final BlockFace forward) {
        return switch (forward) {
            case NORTH -> BlockFace.WEST;
            case SOUTH -> BlockFace.EAST;
            case WEST -> BlockFace.SOUTH;
            case EAST -> BlockFace.NORTH;
            case NORTH_WEST -> BlockFace.SOUTH_WEST;
            case NORTH_EAST -> BlockFace.NORTH_WEST;
            case SOUTH_WEST -> BlockFace.SOUTH_EAST;
            case SOUTH_EAST -> BlockFace.NORTH_EAST;
            default -> BlockFace.NORTH;
        };
    }
    
    private void forceRevert() {
        for (final Block block : this.blocks) {
            RegenTempBlock.addTempRegen(block, Material.STONE, (byte)0, 500L + Fissure.rand.nextInt(1000));
        }
        this.coolLava();
    }
    
    private void coolLava() {
        for (final Block block : this.blocks) {
            RegenTempBlock.addTempRegen(block, Material.STONE, (byte)0, 500L + Fissure.rand.nextInt(1000));
        }
        this.blocks.clear();
    }
    
    public void remove() {
        this.coolLava();
        super.remove();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public String getName() {
        return "Fissure";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.Fissure.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.Fissure.Enabled");
    }
    
    static {
        Fissure.rand = new Random();
    }
}
