// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.earth;

import java.util.Iterator;
import org.bukkit.Bukkit;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.scheduler.BukkitRunnable;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Location;
import java.util.HashMap;
import org.bukkit.block.BlockFace;
import java.util.Set;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.ClickType;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import java.util.Map;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.SandAbility;

public class Crumble extends SandAbility implements AddonAbility
{
    @Attribute("Radius")
    private int maxRadius;
    @Attribute("RevertTime")
    private int revertTime;
    @Attribute("Cooldown")
    private long cooldown;
    private int radius;
    private int counter;
    private Block center;
    private Map<Block, Material> revert;
    
    public Crumble(final Player player, final ClickType click) {
        super(player);
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        if (click == ClickType.LEFT_CLICK) {
            final int selectRange = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.Crumble.SelectRange");
            this.center = player.getTargetBlock((Set)null, selectRange);
        }
        else {
            this.center = player.getLocation().getBlock().getRelative(BlockFace.DOWN);
        }
        this.revert = new HashMap<Block, Material>();
        this.revertTime = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.Crumble.RevertTime");
        this.counter = 0;
        this.radius = 0;
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Earth.Crumble.Cooldown");
        this.maxRadius = ProjectAddons.instance.getConfig().getInt("Abilities.Earth.Crumble.Radius");
        this.start();
    }
    
    public static boolean isAir(final Material type) {
        return type == Material.AIR;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Crumble";
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.radius > this.maxRadius) {
            this.remove();
            return;
        }
        ++this.counter;
        if (this.counter % 2 != 0) {
            return;
        }
        for (int theta = 0; theta < 360; theta += 5) {
            final double x = Math.cos(Math.toRadians(theta)) * this.radius;
            final double z = Math.sin(Math.toRadians(theta)) * this.radius;
            Block block = this.center.getRelative((int)x, 0, (int)z);
            if (this.canBuild(this.player, block.getLocation())) {
                block = GeneralMethods.getTopBlock(block.getLocation(), 2);
                for (int i = 0; (block.isLiquid() || block.getType().equals((Object)Material.AIR)) && i < 2; block = block.getRelative(BlockFace.DOWN), ++i) {
                    if (isPlant(block)) {
                        TempBlockManager.createTempBlock(block, Material.AIR).setRevertTime((long)this.revertTime);
                    }
                }
                if (!TempBlockManager.isTempBlock(block) && this.isEarthbendable(block) && !isSand(block)) {
                    Material m = Material.SAND;
                    if (isAir(block.getRelative(BlockFace.DOWN).getType())) {
                        m = Material.SANDSTONE;
                    }
                    this.revert.put(block, block.getType());
                    final Block b = block;
                    new BukkitRunnable() {
                        public void run() {
                            b.setType((Material)Crumble.this.revert.get(b));
                        }
                    }.runTaskLater((Plugin)ProjectKorra.plugin, 20L * this.revertTime);
                    block.setType(m);
                }
            }
        }
        ++this.radius;
    }
    
    private boolean canBuild(final Player player, final Location location) {
        final WorldGuardPlugin wgPlugin = WorldGuardPlugin.inst();
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        return query.testBuild(BukkitAdapter.adapt(location), wgPlugin.wrapPlayer(player), new StateFlag[0]);
    }
    
    private WorldGuardPlugin getWorldGuard() {
        final Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("WorldGuard");
        return (WorldGuardPlugin)plugin;
    }
    
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown((Ability)this);
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public void revert() {
        for (final Block b : this.revert.keySet()) {
            b.setType((Material)this.revert.get(b));
        }
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Earth.Crumble.Enabled");
    }
    
    public String getDescription() {
        return "Crumble the earth into sand!";
    }
    
    public String getInstructions() {
        return "Left click or sneak";
    }
}
