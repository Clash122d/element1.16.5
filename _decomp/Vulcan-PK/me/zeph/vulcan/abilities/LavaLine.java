// 
// Decompiled by Procyon v0.6.0
// 

package me.zeph.vulcan.abilities;

import com.projectkorra.projectkorra.patch.PatchConfig;
import com.projectkorra.projectkorra.ability.EarthAbility;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import java.util.Iterator;
import org.bukkit.entity.FallingBlock;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.block.Container;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.ProjectKorra;
import me.zeph.vulcan.abilities.combos.MagmaMelt;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.configuration.file.FileConfiguration;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.patch.MaterialSet;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class LavaLine extends LavaAbility
{
    private final double damage;
    private final double range;
    private final double hitbox;
    private final double speed;
    private final double sourcerange;
    private final long cooldown;
    private final double width;
    private final long duration;
    private final List<TempBlock> tbs;
    private Location loc;
    private Location origin;
    private Vector dir;
    private Block source;
    private TempBlock sourceBlock;
    private boolean shot;
    private Location surroundingLoc;
    private static final MaterialSet WHITELIST_BLOCKS;
    
    public LavaLine(final Player player) {
        super(player);
        final FileConfiguration configuration = ConfigManager.getConfig();
        this.range = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaLine.range");
        this.hitbox = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaLine.hitbox");
        this.speed = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaLine.speed");
        this.cooldown = configuration.getLong("ExtraAbilities.Vulcan.Abilities..LavaLine.cooldown");
        this.damage = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaLine.damage");
        this.sourcerange = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaLine.sourcerange");
        this.width = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaLine.width");
        this.duration = configuration.getLong("ExtraAbilities.Vulcan.Abilities..LavaLine.duration");
        this.tbs = new ArrayList<TempBlock>();
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        if (CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.getSource();
        if (this.source != null) {
            this.sourceBlock = TempBlockManager.createTempBlock(this.source, Material.MAGMA_BLOCK);
            this.loc = this.source.getLocation();
            this.origin = this.loc.clone();
            this.shot = false;
            this.start();
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.loc;
    }
    
    public String getName() {
        return "LavaLine";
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
        if (!this.climb()) {
            if (this.bPlayer.getBoundAbilityName().equalsIgnoreCase("IgneousShift") && this.player.isSneaking()) {
                new MagmaMelt(this.player, this.loc.getBlock());
            }
            this.remove();
            return;
        }
        if (this.shot) {
            final FallingBlock fb = GeneralMethods.spawnFallingBlock(this.loc.clone().add(0.0, 0.5, 0.0).add(this.dir.clone().multiply(this.speed)), Material.MAGMA_BLOCK);
            fb.setMetadata("LavaLine", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
            fb.setDropItem(false);
            this.loc.add(this.dir.clone().multiply(this.hitbox));
            for (final Block block : GeneralMethods.getBlocksAroundPoint(this.loc, this.width)) {
                if (block.getState() instanceof Container) {
                    continue;
                }
                if (!LavaLine.WHITELIST_BLOCKS.contains(block)) {
                    continue;
                }
                this.surroundingLoc = block.getLocation();
                if (!this.climbSurrounding()) {
                    continue;
                }
                if (this.loc.getBlock() == this.surroundingLoc.getBlock()) {
                    continue;
                }
                if (!GeneralMethods.isBreakable(this.surroundingLoc.getBlock().getType())) {
                    continue;
                }
                this.tbs.add(TempBlockManager.createTempBlockWithLevel(this.surroundingLoc.getBlock(), Material.LAVA, 0));
                block.setMetadata("Lava", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
            }
            if (this.loc.distance(this.origin) > this.range) {
                this.remove();
                return;
            }
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.loc.clone().add(0.0, 1.0, 0.0), this.hitbox)) {
                if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId()) {
                    DamageHandler.damageEntity(entity, this.damage, (Ability)this);
                    this.remove();
                }
            }
        }
    }
    
    public void getSource() {
        if (!CoreAbility.hasAbility(this.player, (Class)this.getClass())) {
            final Block block = BlockSource.getEarthSourceBlock(this.player, this.sourcerange, ClickType.SHIFT_DOWN);
            if (block != null && LavaLine.WHITELIST_BLOCKS.contains(block)) {
                this.source = block;
            }
        }
    }
    
    public void remove() {
        final Iterator<TempBlock> it = this.tbs.iterator();
        while (it.hasNext()) {
            final TempBlock tb = it.next();
            tb.setRevertTime(this.duration);
            it.remove();
        }
        super.remove();
    }
    
    private boolean climb() {
        Block above = this.loc.getBlock().getRelative(BlockFace.UP);
        if (!this.isTransparent(above)) {
            this.loc.add(0.0, 1.0, 0.0);
            above = this.loc.getBlock().getRelative(BlockFace.UP);
            return EarthAbility.isEarthbendable(this.loc.getBlock(), true, true, true) && this.isTransparent(above);
        }
        if (this.isTransparent(this.loc.getBlock()) && this.loc.getBlock().getType() != Material.LAVA) {
            this.loc.add(0.0, -1.0, 0.0);
            return EarthAbility.isEarthbendable(this.loc.getBlock(), true, true, true);
        }
        return true;
    }
    
    private boolean climbSurrounding() {
        Block above = this.surroundingLoc.getBlock().getRelative(BlockFace.UP);
        if (!this.isTransparent(above)) {
            this.surroundingLoc.add(0.0, 1.0, 0.0);
            above = this.surroundingLoc.getBlock().getRelative(BlockFace.UP);
            return EarthAbility.isEarthbendable(this.surroundingLoc.getBlock(), true, true, true) && this.isTransparent(above);
        }
        if (this.isTransparent(this.surroundingLoc.getBlock())) {
            this.surroundingLoc.add(0.0, -1.0, 0.0);
            return EarthAbility.isEarthbendable(this.surroundingLoc.getBlock(), true, true, true);
        }
        return true;
    }
    
    public void onClick() {
        if (this.shot) {
            return;
        }
        this.sourceBlock.revertBlock();
        this.shot = true;
        this.dir = this.player.getEyeLocation().getDirection().setY(0);
        this.bPlayer.addCooldown((Ability)this);
    }
    
    public String getDescription() {
        return "By: __Zephyrus \nRip open the earth's crust.";
    }
    
    public String getInstructions() {
        return "Tap shift at an earthbendable block, click to fire.";
    }
    
    static {
        WHITELIST_BLOCKS = PatchConfig.extractMaterialTypes("whitelist.lavaline.blocks");
    }
}
