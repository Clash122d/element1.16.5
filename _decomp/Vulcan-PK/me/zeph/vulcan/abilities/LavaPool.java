// 
// Decompiled by Procyon v0.6.0
// 

package me.zeph.vulcan.abilities;

import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.util.TempBlockManager;
import java.util.Random;
import org.bukkit.Location;
import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
import com.projectkorra.projectkorra.ability.EarthAbility;
import org.bukkit.block.Container;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.Block;
import java.util.List;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class LavaPool extends LavaAbility
{
    private final long cooldown;
    private final long duration;
    private final List<Block> lavablocks;
    private final List<Block> magmablocks;
    private final List<TempBlock> tbs;
    private long starttime;
    
    public LavaPool(final Player player) {
        super(player);
        final FileConfiguration configuration = ConfigManager.getConfig();
        final double range = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaPool.range");
        this.cooldown = configuration.getLong("ExtraAbilities.Vulcan.Abilities..LavaPool.cooldown");
        final double radius = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..LavaPool.radius");
        this.duration = configuration.getLong("ExtraAbilities.Vulcan.Abilities..LavaPool.duration");
        this.lavablocks = new ArrayList<Block>();
        this.magmablocks = new ArrayList<Block>();
        this.tbs = new ArrayList<TempBlock>();
        boolean lava = false;
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        if (CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        final List<Block> blocks = this.getBlocksAroundPoint(GeneralMethods.getTargetedLocation(player, range, new Material[0]), radius);
        for (final Block b : blocks) {
            if (b.getState() instanceof Container) {
                continue;
            }
            if (!EarthAbility.isEarthbendable(player, b)) {
                continue;
            }
            if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, b.getLocation())) {
                continue;
            }
            this.lavablocks.add(b);
            this.magmablocks.add(b);
            if (lava) {
                continue;
            }
            lava = true;
        }
        if (lava) {
            this.starttime = System.currentTimeMillis();
            this.start();
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "IgneousShift";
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
        if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
            this.remove();
            return;
        }
        final long timeleft = this.starttime + this.duration - System.currentTimeMillis();
        if (timeleft > 0L) {
            final Random r = new Random();
            if (this.magmablocks.size() > 1) {
                final int id = r.nextInt(this.magmablocks.size() - 1);
                final Block block = this.magmablocks.get(id);
                final TempBlock tb = TempBlockManager.createTempBlock(block, Material.MAGMA_BLOCK);
                this.tbs.add(tb);
                this.magmablocks.remove(id);
            }
        }
        if (timeleft < 0L) {
            for (final TempBlock magma : this.tbs) {
                magma.revertBlock();
            }
            for (final Block lava : this.lavablocks) {
                lava.setType(Material.LAVA);
                lava.setMetadata("Lava", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
            }
            this.remove();
        }
    }
    
    public List<Block> getBlocksAroundPoint(final Location location, final double radius) {
        final List<Block> blocks = new ArrayList<Block>();
        final int xorg = location.getBlockX();
        final int yorg = location.getBlockY();
        final int zorg = location.getBlockZ();
        for (int r = (int)radius * 4, x = xorg - r; x <= xorg + r; ++x) {
            for (int y = yorg - r; y <= yorg + r; ++y) {
                for (int z = zorg - r; z <= zorg + r; ++z) {
                    final Block block = location.getWorld().getBlockAt(x, y, z);
                    if (block.getLocation().distanceSquared(location) <= radius * radius) {
                        blocks.add(block);
                    }
                }
            }
        }
        return blocks;
    }
    
    public void remove() {
        for (final TempBlock tb : this.tbs) {
            tb.revertBlock();
        }
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    public String getDescription() {
        return "By: __Zephyrus \nA utility move for lavabenders.";
    }
    
    public String getInstructions() {
        return "Hold shift at lava to solidify it or click an earthbendable block to melt it. Alternatively use the slot to negate damage from lava and walk on magma blocks.";
    }
}
