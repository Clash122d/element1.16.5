// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.elementcraft;

import org.bukkit.Color;
import org.bukkit.Particle;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.skills.air.CloudBridgeConfig;
import org.bukkit.configuration.file.FileConfiguration;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.Set;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Collection;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.VectorUtils;
import org.bukkit.util.Vector;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import com.projectkorra.projectkorra.util.Expireable;
import org.bukkit.Location;
import com.destroystokyo.paper.ParticleBuilder;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.AirAbility;

public class CloudBridge extends AirAbility implements Upgradeable
{
    int level;
    public static final ParticleBuilder PARTICLE;
    long cooldown;
    int duration;
    int range;
    int width;
    Location location;
    Expireable expireable;
    List<TempBlock> blocks;
    
    public CloudBridge(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.cooldown = this.getSkillConfig().getCooldown();
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.range = this.getSkillConfig().getLength(this.level);
        this.blocks = new ArrayList<TempBlock>();
        this.setFields();
        this.location = player.getLocation();
        if (GeneralMethods.isRegionProtectedFromBuild(player, "CloudBridge", player.getLocation())) {
            return;
        }
        if (!this.canCreateBridge()) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        this.start();
    }
    
    @Override
    public void progress() {
        if (this.expireable == null) {
            this.setup();
            return;
        }
        if (this.expireable.isExpired()) {
            this.remove();
            return;
        }
        if (Bukkit.getCurrentTick() % 5 == 0) {
            this.blocks.forEach(x -> playVFX(x.getBlock()));
        }
    }
    
    private void setup() {
        this.expireable = new Expireable(this.duration, System.currentTimeMillis());
        for (int i = 0; i < this.range; ++i) {
            for (int j = 0; j < this.width; ++j) {
                if (i == 0 || i == this.range - 1) {
                    if (j == 0) {
                        continue;
                    }
                    if (j == this.width - 1) {
                        continue;
                    }
                }
                final Block block = this.location.clone().add(VectorUtils.rotateVector(new Vector(i, -1, j - (int)(0.5 * this.width)), (float)roundYawToDirection(this.location.getYaw()), 0.0f)).getBlock();
                if (!block.getType().isSolid() || block.isPassable() || block.getType() == Material.LAVA || block.getType() == Material.WATER) {
                    if (!GeneralMethods.isRegionProtectedFromBuild(this.player, block.getLocation())) {
                        playVFX(block);
                        final TempBlock tempBlock = TempBlockManager.createTempBlock(block, Material.BARRIER, true, CloudBridge::playVFX, this.duration, false);
                        this.blocks.add(tempBlock);
                    }
                }
            }
        }
    }
    
    private static void playVFX(final Block b) {
        final Location centerLocation = b.getLocation().toCenterLocation();
        final Set<Player> nearbyPlayers = GeneralMethods.getPlayersAroundPoint(centerLocation, 20.0);
        final ParticleBuilder particle = CloudBridge.PARTICLE.receivers((Collection)nearbyPlayers);
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)ProjectKorra.plugin, () -> {
            for (double i = -0.5; i < 0.5; i += 0.1) {
                for (double j = -0.5; j < 0.5; j += 0.1) {
                    if (ThreadLocalRandom.current().nextInt(4) < 1) {
                        particle.location(centerLocation.clone().add(i, 0.45, j)).spawn();
                    }
                }
            }
            return;
        });
        if (ThreadLocalRandom.current().nextInt(100) < 1) {
            AirAbility.playAirbendingSound(centerLocation);
        }
    }
    
    public static int roundYawToDirection(float yaw) {
        yaw %= 360.0f;
        if (yaw < 0.0f) {
            yaw += 360.0f;
        }
        final int[] directions = { 0, 90, 180, 270, 360 };
        int closest = directions[0];
        float minDiff = Math.abs(yaw - closest);
        for (int i = 1; i < directions.length; ++i) {
            final float diff = Math.abs(yaw - directions[i]);
            if (diff < minDiff) {
                minDiff = diff;
                closest = directions[i];
            }
        }
        if (closest == 360) {
            return 0;
        }
        return closest;
    }
    
    private boolean canCreateBridge() {
        int validBlocks = 0;
        final int requiredBlocks = Math.max(3, (int)(this.range * this.width * 0.1));
        for (int i = 0; i < this.range; ++i) {
            for (int j = 0; j < this.width; ++j) {
                if (i == 0 || i == this.range - 1) {
                    if (j == 0) {
                        continue;
                    }
                    if (j == this.width - 1) {
                        continue;
                    }
                }
                final Block block = this.location.clone().add(VectorUtils.rotateVector(new Vector(i, -1, j - (int)(0.5 * this.width)), (float)roundYawToDirection(this.location.getYaw()), 0.0f)).getBlock();
                if ((block.isPassable() || block.getType() == Material.LAVA || block.getType() == Material.WATER || !block.getType().isSolid()) && !GeneralMethods.isRegionProtectedFromBuild(this.player, block.getLocation()) && ++validBlocks >= requiredBlocks) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private void setFields() {
        final FileConfiguration config = CoreAbility.getConfig();
        this.width = config.getInt("Abilities.Air.CloudBridge.Width", 3);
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
        return this.getClass().getSimpleName();
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Override
    public CloudBridgeConfig getSkillConfig() {
        return CloudBridgeConfig.getInstance();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.B;
    }
    
    static {
        PARTICLE = Particle.REDSTONE.builder().color(Color.WHITE).count(0);
    }
}
