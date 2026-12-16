// 
// Decompiled by Procyon v0.6.0
// 

package me.zeph.vulcan.abilities;

import com.projectkorra.projectkorra.patch.PatchConfig;
import com.projectkorra.projectkorra.util.TempBlock;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.util.Vector;
import org.bukkit.block.Container;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.patch.MaterialSet;
import org.bukkit.Location;
import org.bukkit.entity.FallingBlock;
import org.bukkit.block.Block;
import java.util.List;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class Erupt extends LavaAbility
{
    private final double range;
    private final double hitbox;
    private final double speed;
    private final long cooldown;
    private final long duration;
    private final double height;
    private final double damage;
    private final int shots;
    private final List<Block> blocks;
    private final List<FallingBlock> fbs;
    private Location loc;
    private boolean hasshot;
    private long starttime;
    private int currentshots;
    private static final MaterialSet WHITELIST_BLOCKS;
    
    public Erupt(final Player player) {
        super(player);
        final FileConfiguration configuration = ConfigManager.getConfig();
        this.range = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..Erupt.range");
        this.hitbox = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..Erupt.hitbox");
        this.speed = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..Erupt.speed");
        this.cooldown = configuration.getLong("ExtraAbilities.Vulcan.Abilities..Erupt.cooldown");
        final double radius = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..Erupt.radius");
        this.duration = configuration.getLong("ExtraAbilities.Vulcan.Abilities..Erupt.duration");
        this.height = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..Erupt.height");
        final double sourcerange = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..Erupt.sourcerange");
        this.damage = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..Erupt.damage");
        this.shots = configuration.getInt("ExtraAbilities.Vulcan.Abilities..Erupt.shots");
        this.blocks = new ArrayList<Block>();
        this.fbs = new ArrayList<FallingBlock>();
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        if (CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        final Block block = BlockSource.getEarthSourceBlock(player, sourcerange, ClickType.SHIFT_DOWN);
        if (block == null) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, block.getLocation())) {
            return;
        }
        if (block.getState() instanceof Container) {
            return;
        }
        if (!Erupt.WHITELIST_BLOCKS.contains(block)) {
            return;
        }
        final List<Block> blocksAroundPoint = GeneralMethods.getBlocksAroundPoint(block.getLocation(), radius);
        for (int i = 0; i < this.height; ++i) {
            final Block higherblock = block.getLocation().add(new Vector(0, i, 0)).getBlock();
            if (!GeneralMethods.isRegionProtectedFromBuild((Ability)this, higherblock.getLocation())) {
                blocksAroundPoint.remove(higherblock);
                if (GeneralMethods.isBreakable(higherblock.getType())) {
                    if (Erupt.WHITELIST_BLOCKS.contains(higherblock)) {
                        if (!(higherblock.getState() instanceof Container)) {
                            higherblock.setMetadata("Lava", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
                            this.blocks.add(higherblock);
                            TempBlockManager.createTempBlock(higherblock, Material.LAVA, true, false).setRevertTime(this.duration / (i + 1));
                        }
                    }
                }
            }
        }
        for (final Block b : blocksAroundPoint) {
            if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, b.getLocation())) {
                continue;
            }
            if (b.getState() instanceof Container) {
                continue;
            }
            if (!Erupt.WHITELIST_BLOCKS.contains(b)) {
                continue;
            }
            if (!b.getType().isSolid()) {
                continue;
            }
            if (b.getLocation().add(0.0, 1.0, 0.0).getBlock().getType() != Material.AIR) {
                continue;
            }
            if (!GeneralMethods.isBreakable(b.getType())) {
                continue;
            }
            b.setMetadata("Lava", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
            TempBlockManager.createTempBlock(b, Material.LAVA, true, false).setRevertTime(this.duration);
        }
        this.loc = block.getLocation();
        this.hasshot = false;
        this.starttime = System.currentTimeMillis();
        this.currentshots = 0;
        this.start();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.loc;
    }
    
    public String getName() {
        return "Erupt";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.loc)) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.starttime + this.duration) {
            this.remove();
            return;
        }
        if (this.hasshot) {
            for (final FallingBlock fb : this.fbs) {
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(fb.getLocation(), this.hitbox)) {
                    if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId()) {
                        DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                        return;
                    }
                }
            }
        }
        if (this.currentshots >= this.shots) {
            this.bPlayer.addCooldown((Ability)this);
        }
    }
    
    public void onClick() {
        if (this.currentshots >= this.shots) {
            return;
        }
        ++this.currentshots;
        this.hasshot = true;
        this.bPlayer.addCooldown((Ability)this);
        final Vector dir = GeneralMethods.getTargetedLocation(this.player, this.range, new Material[0]).subtract(this.loc).toVector().normalize();
        for (final Block b : this.blocks) {
            if (TempBlockManager.isTempBlock(b)) {
                if (b.getLocation().getY() > this.loc.getY()) {
                    this.loc = b.getLocation();
                }
                if (!GeneralMethods.isBreakable(b.getType())) {
                    continue;
                }
                final TempBlock tb = TempBlockManager.getTempBlock(b);
                tb.setType(Material.MAGMA_BLOCK);
            }
        }
        final FallingBlock fb = GeneralMethods.spawnFallingBlock(this.loc.clone().add(0.0, 1.0, 0.0).subtract(0.0, this.height * (System.currentTimeMillis() - this.starttime) / this.duration, 0.0), Material.MAGMA_BLOCK);
        fb.setMetadata("Erupt", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
        fb.setDropItem(false);
        fb.setVelocity(dir.clone().multiply(this.speed));
        this.fbs.add(fb);
    }
    
    public void remove() {
        for (final FallingBlock fb : this.fbs) {
            fb.remove();
        }
        super.remove();
    }
    
    public String getDescription() {
        return "By: __Zephyrus\nCause a miniature volcanic eruption.";
    }
    
    public String getInstructions() {
        return "Tap shift on an earthbendable block, click to spew magma from the eruption.";
    }
    
    static {
        WHITELIST_BLOCKS = PatchConfig.extractMaterialTypes("whitelist.erupt.blocks");
    }
}
