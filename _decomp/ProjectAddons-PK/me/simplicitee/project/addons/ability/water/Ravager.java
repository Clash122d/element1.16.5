// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.water;

import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;
import java.util.HashMap;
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
import java.util.Map;
import com.projectkorra.projectkorra.ability.MineableAbility;
import com.projectkorra.projectkorra.ability.AdminAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class Ravager extends PlantAbility implements AddonAbility, AdminAbility, MineableAbility
{
    private static final Map<Material, BreakData> ALLOWED_MATERIALS;
    private final Location originLocation;
    private final long cooldown;
    private final int maxX;
    private final int maxY;
    private final int maxZ;
    private Queue<Block> foundBlocks;
    
    public Ravager(final Player player) {
        this(player, player.getLocation());
    }
    
    public Ravager(final Player player, final Location originLocation) {
        super(player);
        this.foundBlocks = null;
        this.originLocation = originLocation;
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Water.Ravager.Cooldown");
        this.maxX = ProjectAddons.instance.getConfig().getInt("Abilities.Water.Ravager.MaxX");
        this.maxY = ProjectAddons.instance.getConfig().getInt("Abilities.Water.Ravager.MaxY");
        this.maxZ = ProjectAddons.instance.getConfig().getInt("Abilities.Water.Ravager.MaxZ");
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            return;
        }
        if (hasAbility(player, (Class)this.getClass())) {
            return;
        }
        if (!Ravager.ALLOWED_MATERIALS.containsKey(this.originLocation.getBlock().getType())) {
            return;
        }
        this.foundBlocks = BlocksUtils.findSurroundBlocks(this.originLocation.clone(), block -> {
            final Location currentLocation = block.getLocation();
            if (Math.abs(currentLocation.getX() - this.originLocation.getX()) >= this.maxX) {
                return false;
            }
            else if (Math.abs(currentLocation.getY() - this.originLocation.getY()) >= this.maxY) {
                return false;
            }
            else if (Math.abs(currentLocation.getZ() - this.originLocation.getZ()) >= this.maxZ) {
                return false;
            }
            else if (!Ravager.ALLOWED_MATERIALS.containsKey(block.getType())) {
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
        final BreakData breakData = Ravager.ALLOWED_MATERIALS.get(block.getType());
        if (breakData == null) {
            return;
        }
        block.breakNaturally(breakData.item());
        block.getWorld().playSound(block.getLocation(), breakData.sound(), 1.0f, 0.5f);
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
        return "Ravager";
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
        final Map<Material, BreakData> tmp = new HashMap<Material, BreakData>();
        tmp.put(Material.COAL_ORE, new BreakData(new ItemStack(Material.DIAMOND_PICKAXE, 1), Sound.BLOCK_STONE_BREAK));
        tmp.put(Material.IRON_ORE, new BreakData(new ItemStack(Material.DIAMOND_PICKAXE, 1), Sound.BLOCK_STONE_BREAK));
        tmp.put(Material.LAPIS_ORE, new BreakData(new ItemStack(Material.DIAMOND_PICKAXE, 1), Sound.BLOCK_STONE_BREAK));
        tmp.put(Material.REDSTONE_ORE, new BreakData(new ItemStack(Material.DIAMOND_PICKAXE, 1), Sound.BLOCK_STONE_BREAK));
        tmp.put(Material.GOLD_ORE, new BreakData(new ItemStack(Material.DIAMOND_PICKAXE, 1), Sound.BLOCK_STONE_BREAK));
        tmp.put(Material.EMERALD_ORE, new BreakData(new ItemStack(Material.DIAMOND_PICKAXE, 1), Sound.BLOCK_STONE_BREAK));
        tmp.put(Material.DIAMOND_ORE, new BreakData(new ItemStack(Material.DIAMOND_PICKAXE, 1), Sound.BLOCK_STONE_BREAK));
        tmp.put(Material.OAK_LOG, new BreakData(new ItemStack(Material.DIAMOND_AXE, 1), Sound.BLOCK_WOOD_BREAK));
        tmp.put(Material.SPRUCE_LOG, new BreakData(new ItemStack(Material.DIAMOND_AXE, 1), Sound.BLOCK_WOOD_BREAK));
        tmp.put(Material.BIRCH_LOG, new BreakData(new ItemStack(Material.DIAMOND_AXE, 1), Sound.BLOCK_WOOD_BREAK));
        tmp.put(Material.JUNGLE_LOG, new BreakData(new ItemStack(Material.DIAMOND_AXE, 1), Sound.BLOCK_WOOD_BREAK));
        tmp.put(Material.ACACIA_LOG, new BreakData(new ItemStack(Material.DIAMOND_AXE, 1), Sound.BLOCK_WOOD_BREAK));
        tmp.put(Material.DARK_OAK_LOG, new BreakData(new ItemStack(Material.DIAMOND_AXE, 1), Sound.BLOCK_WOOD_BREAK));
        tmp.put(Material.WARPED_STEM, new BreakData(new ItemStack(Material.DIAMOND_AXE, 1), Sound.BLOCK_WOOD_BREAK));
        tmp.put(Material.CRIMSON_STEM, new BreakData(new ItemStack(Material.DIAMOND_AXE, 1), Sound.BLOCK_WOOD_BREAK));
        tmp.put(Material.OAK_LEAVES, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        tmp.put(Material.BIRCH_LEAVES, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        tmp.put(Material.POPPY, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        tmp.put(Material.DANDELION, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        tmp.put(Material.RED_MUSHROOM, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        tmp.put(Material.BROWN_MUSHROOM, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        tmp.put(Material.MELON, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        tmp.put(Material.PUMPKIN, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        tmp.put(Material.COCOA, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        tmp.put(Material.POTATO, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        tmp.put(Material.CARROT, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        tmp.put(Material.BEETROOT, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        tmp.put(Material.WHEAT, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        tmp.put(Material.WHEAT_SEEDS, new BreakData(new ItemStack(Material.AIR, 1), Sound.BLOCK_GRASS_BREAK));
        ALLOWED_MATERIALS = tmp;
    }
    
    record BreakData(ItemStack item, Sound sound) {}
}
