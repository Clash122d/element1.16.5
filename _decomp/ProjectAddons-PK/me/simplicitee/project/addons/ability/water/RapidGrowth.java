// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.water;

import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import net.minecraft.server.v1_16_R3.IBlockData;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.World;
import net.minecraft.server.v1_16_R3.IBlockAccess;
import net.minecraft.server.v1_16_R3.IBlockFragilePlantElement;
import net.minecraft.server.v1_16_R3.BlockPosition;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import java.util.Iterator;
import org.bukkit.block.Block;
import java.util.Random;
import org.bukkit.Particle;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.Material;
import java.util.Set;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class RapidGrowth extends PlantAbility implements AddonAbility
{
    private static final Set<Material> SEEDS;
    private final Location originLocation;
    private final long cooldown;
    private final int delay;
    private final double radius;
    private int ticks;
    
    public RapidGrowth(final Player player) {
        this(player, null);
    }
    
    public RapidGrowth(final Player player, final Location originLocation) {
        super(player);
        this.ticks = 0;
        this.originLocation = originLocation;
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Water.RapidGrowth.Cooldown");
        this.delay = ProjectAddons.instance.getConfig().getInt("Abilities.Water.RapidGrowth.Delay");
        this.radius = ProjectAddons.instance.getConfig().getDouble("Abilities.Water.RapidGrowth.Radius");
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            return;
        }
        if (hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.start();
    }
    
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.originLocation != null) {
            if (!GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.originLocation)) {
                this.originLocation.getWorld().spawnParticle(Particle.VILLAGER_HAPPY, this.originLocation, 15, 0.5, 0.5, 0.5);
                this.applyGrowth(this.originLocation);
            }
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (this.ticks >= this.delay) {
            this.ticks = 0;
            final Random random = new Random();
            for (final Block block : GeneralMethods.getBlocksAroundPoint(this.player.getLocation(), this.radius)) {
                if (!RapidGrowth.SEEDS.contains(block.getType())) {
                    continue;
                }
                if (random.nextInt() >= 40) {
                    continue;
                }
                if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, block.getLocation())) {
                    continue;
                }
                block.getWorld().spawnParticle(Particle.VILLAGER_HAPPY, block.getLocation(), 15, 0.5, 0.5, 0.5);
                this.applyGrowth(block.getLocation());
            }
        }
        else {
            ++this.ticks;
        }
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
        return "RapidGrowth";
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
    
    private void applyGrowth(final Location location) {
        final CraftWorld craftWorld = (CraftWorld)location.getWorld();
        final WorldServer worldServer = craftWorld.getHandle();
        final BlockPosition blockposition = new BlockPosition(location.getX(), location.getY(), location.getZ());
        final IBlockData iblockdata = worldServer.getType(blockposition);
        final net.minecraft.server.v1_16_R3.Block block = iblockdata.getBlock();
        if (block instanceof final IBlockFragilePlantElement iblockfragileplantelement) {
            if (iblockfragileplantelement.a((IBlockAccess)worldServer, blockposition, iblockdata, false) && iblockfragileplantelement.a((World)worldServer, worldServer.random, blockposition, iblockdata)) {
                iblockfragileplantelement.a(worldServer, worldServer.random, blockposition, iblockdata);
            }
        }
    }
    
    static {
        SEEDS = new HashSet<Material>(Arrays.asList(Material.WHEAT, Material.BEETROOTS, Material.CARROTS, Material.POTATOES, Material.PUMPKIN_STEM, Material.MELON_STEM, Material.SWEET_BERRY_BUSH, Material.NETHER_WART));
    }
}
