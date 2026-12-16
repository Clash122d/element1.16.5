// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.water;

import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;
import me.simplicitee.project.addons.util.BlocksUtils;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import java.util.Queue;
import org.bukkit.Location;
import org.bukkit.Material;
import java.util.Set;
import com.projectkorra.projectkorra.ability.MineableAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class Lumberjack extends PlantAbility implements AddonAbility, MineableAbility
{
    private static final Set<Material> LOGS;
    private final Location originLocation;
    private final long cooldown;
    private final int maxX;
    private final int maxY;
    private final int maxZ;
    private Queue<Block> foundBlocks;
    
    public Lumberjack(final Player player) {
        this(player, player.getLocation());
    }
    
    public Lumberjack(final Player player, final Location originLocation) {
        super(player);
        this.foundBlocks = null;
        this.originLocation = originLocation;
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Water.Lumberjack.Cooldown");
        this.maxX = ProjectAddons.instance.getConfig().getInt("Abilities.Water.Lumberjack.MaxX");
        this.maxY = ProjectAddons.instance.getConfig().getInt("Abilities.Water.Lumberjack.MaxY");
        this.maxZ = ProjectAddons.instance.getConfig().getInt("Abilities.Water.Lumberjack.MaxZ");
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            return;
        }
        if (hasAbility(player, (Class)this.getClass())) {
            return;
        }
        final Block block = originLocation.getBlock();
        if (!Lumberjack.LOGS.contains(block.getType())) {
            return;
        }
        this.foundBlocks = BlocksUtils.findSurroundBlocks(this.originLocation.clone(), currentBlock -> {
            final Location currentLocation = currentBlock.getLocation();
            if (Math.abs(currentLocation.getX() - this.originLocation.getX()) >= this.maxX) {
                return false;
            }
            else if (Math.abs(currentLocation.getY() - this.originLocation.getY()) >= this.maxY) {
                return false;
            }
            else if (Math.abs(currentLocation.getZ() - this.originLocation.getZ()) >= this.maxZ) {
                return false;
            }
            else if (!Lumberjack.LOGS.contains(currentBlock.getType())) {
                return false;
            }
            else {
                return !GeneralMethods.isRegionProtectedFromBuild((Ability)this, currentLocation);
            }
        });
        if (this.foundBlocks.isEmpty()) {
            this.bPlayer.addCooldown((Ability)this);
            return;
        }
        this.start();
    }
    
    public void progress() {
        this.bPlayer.addCooldown((Ability)this);
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        final Block block = this.foundBlocks.poll();
        if (block == null) {
            this.remove();
            return;
        }
        block.breakNaturally(new ItemStack(Material.DIAMOND_AXE, 1));
        block.getWorld().playSound(block.getLocation(), Sound.BLOCK_WOOD_BREAK, 1.0f, 0.5f);
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "Lumberjack";
    }
    
    public Location getLocation() {
        return this.originLocation;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "BoomEaro";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    static {
        LOGS = new HashSet<Material>(Arrays.asList(Material.OAK_LOG, Material.SPRUCE_LOG, Material.BIRCH_LOG, Material.JUNGLE_LOG, Material.ACACIA_LOG, Material.DARK_OAK_LOG, Material.CRIMSON_STEM, Material.WARPED_STEM));
    }
}
