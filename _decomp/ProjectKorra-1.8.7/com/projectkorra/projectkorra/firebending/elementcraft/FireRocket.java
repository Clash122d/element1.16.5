// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.fire.FireRocketConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import org.bukkit.Particle;
import java.util.concurrent.TimeUnit;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireRocket extends FireAbility implements Upgradeable
{
    int level;
    private double startY;
    private final int radius;
    private final long cooldown;
    private final int fireSeconds;
    
    public FireRocket(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.radius = this.getSkillConfig().getRadius(this.level);
        this.cooldown = this.getSkillConfig().getCooldown();
        this.fireSeconds = this.getSkillConfig().getFireSeconds(this.level);
        if (!this.trySetCooldown()) {
            return;
        }
        this.startY = player.getLocation().getY();
        final Vector launchVelocity = new Vector(0.0, 1.6, 0.0);
        player.setVelocity(launchVelocity);
        final Location playerLoc = player.getLocation();
        if (GeneralMethods.isRegionProtectedFromBuild(player, playerLoc)) {
            return;
        }
        Bukkit.getScheduler().runTaskLater((Plugin)ProjectKorra.plugin, () -> {
            final Location center = playerLoc.clone().add(0.0, -1.0, 0.0);
            if (!center.getBlock().getType().isSolid()) {
                int i = 0;
                while (i < 2) {
                    center.add(0.0, -1.0, 0.0);
                    if (center.getBlock().getType().isSolid()) {
                        break;
                    }
                    else {
                        ++i;
                    }
                }
            }
            this.createFirePattern(center);
            return;
        }, 10L);
        this.start();
    }
    
    private void createFirePattern(final Location center) {
        for (int ring = 0; ring <= this.radius; ++ring) {
            for (int x = -ring; x <= ring; ++x) {
                for (int z = -ring; z <= ring; ++z) {
                    if (ring <= 0 || Math.abs(x) >= ring || Math.abs(z) >= ring) {
                        if (x * x + z * z <= this.radius * this.radius) {
                            final Location loc = center.clone().add((double)x, 0.0, (double)z);
                            if (this.canReachLocation(center, loc)) {
                                this.createFireAtLocation(loc);
                            }
                        }
                    }
                }
            }
        }
    }
    
    private boolean canReachLocation(final Location start, final Location target) {
        final Vector direction = target.toVector().subtract(start.toVector()).normalize();
        for (double distance = start.distance(target), step = 0.0; step <= distance; step += 0.5) {
            final Location checkLoc = start.clone().add(direction.clone().multiply(step));
            final Block checkBlock = checkLoc.getBlock();
            final Block aboveBlock = checkBlock.getRelative(BlockFace.UP);
            if (GeneralMethods.NON_BREAKABLE_SET.contains(checkBlock.getType()) || GeneralMethods.NON_BREAKABLE_SET.contains(aboveBlock.getType())) {
                return false;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(this.player, checkLoc)) {
                return false;
            }
        }
        return true;
    }
    
    private void createFireAtLocation(final Location loc) {
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, loc)) {
            return;
        }
        final Block ground = loc.getBlock();
        final Block above = ground.getRelative(BlockFace.UP);
        if (TempBlockManager.isTempBlock(ground) || TempBlockManager.isTempBlock(above)) {
            return;
        }
        if (GeneralMethods.NON_BREAKABLE_SET.contains(ground.getType()) || GeneralMethods.NON_BREAKABLE_SET.contains(above.getType())) {
            return;
        }
        final Material groundType = ground.getType();
        if (groundType == Material.AIR || groundType == Material.WATER || groundType == Material.LAVA) {
            return;
        }
        final long revertTime = TimeUnit.SECONDS.toMillis(this.fireSeconds);
        if (groundType == Material.GRASS || groundType == Material.TALL_GRASS) {
            TempBlockManager.createTempBlock(ground, Material.FIRE, false).setRevertTime(revertTime);
        }
        else {
            TempBlockManager.createTempBlock(above, Material.FIRE, true).setRevertTime(revertTime);
        }
    }
    
    @Override
    public void progress() {
        if (this.player == null || !this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        final Location loc = this.player.getLocation();
        final double maxHeight = 12.0;
        if (loc.getY() < this.startY + maxHeight && this.player.getVelocity().getY() > 0.0) {
            final Location particleLoc = loc.clone().add(0.0, 0.5, 0.0).subtract(loc.getDirection().multiply(0.5));
            this.player.getWorld().spawnParticle(Particle.FLAME, particleLoc, 5, 0.1, 0.1, 0.1, 0.02);
        }
        else {
            this.remove();
        }
    }
    
    @Override
    public void remove() {
        super.remove();
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return "FireRocket";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.B;
    }
    
    @Override
    public FireRocketConfig getSkillConfig() {
        return FireRocketConfig.getInstance();
    }
}
