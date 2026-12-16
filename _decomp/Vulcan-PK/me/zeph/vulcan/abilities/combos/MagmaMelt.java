// 
// Decompiled by Procyon v0.6.0
// 

package me.zeph.vulcan.abilities.combos;

import com.projectkorra.projectkorra.patch.PatchConfig;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import org.bukkit.entity.FallingBlock;
import java.util.Iterator;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.block.Container;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.patch.MaterialSet;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import org.bukkit.block.Block;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class MagmaMelt extends LavaAbility implements ComboAbility
{
    private final double maxheight;
    private final double speed;
    private final long cooldown;
    private final double radius;
    private final long durationmagma;
    private final long durationgrow;
    private final long revertduration;
    private Location loc;
    private Block source;
    private List<TempBlock> tbs;
    private long startTime;
    private double currentRadius;
    private List<Block> fallingBlocks;
    private List<Location> fallenBlocks;
    private double currentHeight;
    private List<Block> hasFallenBlocks;
    private static final MaterialSet WHITELIST_BLOCKS;
    
    public MagmaMelt(final Player player, final Block source) {
        super(player);
        final FileConfiguration configuration = ConfigManager.getConfig();
        this.maxheight = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..MagmaMelt.maxheight");
        this.speed = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..MagmaMelt.speed");
        this.cooldown = configuration.getLong("ExtraAbilities.Vulcan.Abilities..MagmaMelt.cooldown");
        this.radius = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..MagmaMelt.radius");
        this.durationmagma = configuration.getLong("ExtraAbilities.Vulcan.Abilities..MagmaMelt.durationmagma");
        this.durationgrow = configuration.getLong("ExtraAbilities.Vulcan.Abilities..MagmaMelt.durationgrow");
        this.revertduration = configuration.getLong("ExtraAbilities.Vulcan.Abilities..MagmaMelt.revertduration");
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        if (CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.source = source;
        this.loc = this.player.getLocation();
        this.startTime = System.currentTimeMillis();
        this.tbs = new ArrayList<TempBlock>();
        this.fallingBlocks = new ArrayList<Block>();
        this.fallenBlocks = new ArrayList<Location>();
        this.hasFallenBlocks = new ArrayList<Block>();
        this.currentRadius = 0.0;
        this.currentHeight = 0.0;
        this.start();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "MagmaMelt";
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
        final long timePassed = System.currentTimeMillis() - this.startTime;
        if (this.currentRadius < this.radius) {
            this.currentRadius = timePassed * 8.0E-4;
        }
        if (this.currentHeight < this.maxheight) {
            this.currentHeight = (timePassed - this.durationmagma) * 0.006;
            if (this.currentHeight < 0.0) {
                this.currentHeight = 0.0;
            }
        }
        for (final Block b : GeneralMethods.getBlocksAroundPoint(this.source.getLocation(), this.currentRadius)) {
            final double y = this.source.getLocation().getY();
            if (b.getLocation().getY() >= y && b.getType() != Material.AIR && !(b.getState() instanceof Container)) {
                if (!MagmaMelt.WHITELIST_BLOCKS.contains(b)) {
                    continue;
                }
                if (!this.fallingBlocks.contains(b)) {
                    this.fallingBlocks.add(b);
                }
                this.climb(b.getLocation());
            }
        }
        if (timePassed < this.durationgrow) {
            for (final Block b : this.fallingBlocks) {
                if (GeneralMethods.isBreakable(b.getType())) {
                    if (b.getState() instanceof Container) {
                        continue;
                    }
                    if (TempBlockManager.isTempBlock(b)) {
                        continue;
                    }
                    final TempBlock tb = TempBlockManager.createTempBlock(b, Material.MAGMA_BLOCK);
                    tb.setRevertTime(this.revertduration);
                    this.tbs.add(tb);
                }
            }
        }
        if (timePassed >= this.durationgrow) {
            for (final TempBlock tb2 : this.tbs) {
                tb2.setType(Material.AIR);
            }
            for (final Block b : this.fallingBlocks) {
                if (!this.fallenBlocks.contains(b.getLocation())) {
                    final FallingBlock fb = GeneralMethods.spawnFallingBlock(b.getLocation(), Material.MAGMA_BLOCK);
                    fb.setMetadata("MagmaMelt", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
                    fb.setDropItem(false);
                    this.fallenBlocks.add(b.getLocation());
                }
                this.hasFallenBlocks.add(b);
            }
        }
        if (this.hasFallenBlocks.size() == this.fallingBlocks.size()) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
        }
    }
    
    public void climb(final Location loc) {
        final Location topLoc = new Location(this.player.getWorld(), loc.getX(), loc.clone().getY() + this.currentHeight, loc.getZ());
        final Location bottomLoc = loc.clone();
        for (final Block b : GeneralMethods.getBlocksAlongLine(bottomLoc, topLoc, loc.getWorld())) {
            if (!GeneralMethods.isSolid(loc.getBlock()) && !loc.getBlock().getType().equals((Object)Material.LAVA)) {
                return;
            }
            loc.add(0.0, this.speed, 0.0);
            if (this.fallingBlocks.contains(b)) {
                continue;
            }
            this.fallingBlocks.add(b);
        }
    }
    
    public void remove() {
        for (final TempBlock tb : this.tbs) {
            tb.revertBlock();
        }
        super.remove();
    }
    
    public String getDescription() {
        return "By: __Zephyrus \nGhazan brought down the mighty walls of Ba Sing Se with this...";
    }
    
    public String getInstructions() {
        return "Shoot a LavaLine into a wall, and hold down shift with IgneousShift as the LavaLine makes contact.";
    }
    
    public Object createNewComboInstance(final Player player) {
        return null;
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        return null;
    }
    
    static {
        WHITELIST_BLOCKS = PatchConfig.extractMaterialTypes("whitelist.magmamelt.blocks");
    }
}
