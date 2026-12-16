// 
// Decompiled by Procyon v0.6.0
// 

package me.zeph.vulcan.abilities;

import com.projectkorra.projectkorra.util.TempBlockManager;
import java.util.Random;
import org.bukkit.Location;
import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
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

public class IgneousShift extends LavaAbility
{
    private final long cooldown;
    private final long duration;
    private final List<Block> lavaBocks;
    private final List<Block> magmaBlocks;
    private final List<TempBlock> tbs;
    private long startTime;
    
    public IgneousShift(final Player player) {
        super(player);
        final FileConfiguration configuration = ConfigManager.getConfig();
        final double range = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..IgneousShift.range");
        this.cooldown = configuration.getLong("ExtraAbilities.Vulcan.Abilities..IgneousShift.cooldown");
        final double radius = configuration.getDouble("ExtraAbilities.Vulcan.Abilities..IgneousShift.radius");
        this.duration = configuration.getLong("ExtraAbilities.Vulcan.Abilities..IgneousShift.duration");
        this.lavaBocks = new ArrayList<Block>();
        this.magmaBlocks = new ArrayList<Block>();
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
        boolean lava = false;
        final List<Block> blocks = this.getBlocksAroundPoint(GeneralMethods.getTargetedLocation(player, range, new Material[0]), radius);
        for (final Block b : blocks) {
            if (b.getType().equals((Object)Material.LAVA)) {
                if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, b.getLocation())) {
                    continue;
                }
                this.lavaBocks.add(b);
                this.magmaBlocks.add(b);
                if (lava) {
                    continue;
                }
                lava = true;
            }
        }
        if (lava) {
            this.startTime = System.currentTimeMillis();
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
        final long timeLeft = this.startTime + this.duration - System.currentTimeMillis();
        if (!this.player.isSneaking()) {
            for (final TempBlock magma : this.tbs) {
                magma.revertBlock();
            }
            this.remove();
        }
        if (timeLeft > 0L) {
            final Random r = new Random();
            if (this.magmaBlocks.size() > 1) {
                final int block = r.nextInt(this.magmaBlocks.size() - 1);
                final TempBlock tb = TempBlockManager.createTempBlock((Block)this.magmaBlocks.get(block), Material.MAGMA_BLOCK);
                this.tbs.add(tb);
                this.magmaBlocks.remove(block);
            }
        }
        if (timeLeft < 0L) {
            for (final TempBlock magma : this.tbs) {
                magma.revertBlock();
            }
            for (final Block lava : this.lavaBocks) {
                lava.setType(Material.STONE);
            }
            this.remove();
        }
    }
    
    public List<Block> getBlocksAroundPoint(final Location location, final double radius) {
        final List<Block> blocks = new ArrayList<Block>();
        final int xOrg = location.getBlockX();
        final int yOrg = location.getBlockY();
        final int zOrg = location.getBlockZ();
        for (int r = (int)radius * 4, x = xOrg - r; x <= xOrg + r; ++x) {
            for (int y = yOrg - r; y <= yOrg + r; ++y) {
                for (int z = zOrg - r; z <= zOrg + r; ++z) {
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
