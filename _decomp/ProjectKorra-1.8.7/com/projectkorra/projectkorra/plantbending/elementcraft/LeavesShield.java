// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.plantbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.plant.LeavesShieldConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import java.util.Iterator;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Color;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Particle;
import org.bukkit.Location;
import org.bukkit.block.Block;
import java.util.List;
import org.bukkit.event.Listener;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class LeavesShield extends PlantAbility implements Upgradeable, Listener
{
    private final int level;
    private final long duration;
    private final long cooldown;
    private final int domeRadius;
    private List<Block> domeBlocks;
    private Location centerLocation;
    private long endTime;
    private final Particle.DustOptions leavesColor;
    
    public LeavesShield(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.duration = this.getSkillConfig().getDuration(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.domeRadius = this.getSkillConfig().getDomeRadius();
        this.domeBlocks = new ArrayList<Block>();
        this.leavesColor = new Particle.DustOptions(Color.fromRGB(34, 139, 34), 1.0f);
        if (GeneralMethods.isRegionProtectedFromBuild(player, "LeavesShield", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        if (!this.hasPlantSource(player, this.getSkillConfig().getSourceRange())) {
            return;
        }
        this.createDome();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)ProjectKorra.plugin);
        this.endTime = System.currentTimeMillis() + this.duration;
        this.start();
    }
    
    private void createDome() {
        this.centerLocation = this.player.getLocation().clone();
        for (int x = -this.domeRadius; x <= this.domeRadius; ++x) {
            for (int y = -1; y <= this.domeRadius; ++y) {
                for (int z = -this.domeRadius; z <= this.domeRadius; ++z) {
                    final double distance = Math.sqrt(x * x + y * y + z * z);
                    if (distance <= this.domeRadius && distance >= this.domeRadius - 1) {
                        final Location blockLoc = this.centerLocation.clone().add((double)x, (double)y, (double)z);
                        final Block block = blockLoc.getBlock();
                        if (block.getType() == Material.AIR) {
                            TempBlockManager.createTempBlock(block, Material.OAK_LEAVES);
                            this.domeBlocks.add(block);
                            Particle.VILLAGER_HAPPY.builder().location(blockLoc.add(0.5, 0.5, 0.5)).count(3).spawn();
                        }
                    }
                }
            }
        }
        this.player.getWorld().playSound(this.centerLocation, Sound.BLOCK_GRASS_PLACE, 1.0f, 0.8f);
    }
    
    @EventHandler
    public void onEntityDamage(final EntityDamageByEntityEvent event) {
        if (event.getEntity().equals(this.player) && this.player.getLocation().distance(this.centerLocation) <= this.domeRadius - 1) {
            Particle.BLOCK_CRACK.builder().location(this.player.getLocation().add(0.0, 1.0, 0.0)).count(10).data((Object)Material.OAK_LEAVES.createBlockData()).spawn();
            event.setCancelled(true);
        }
    }
    
    public void progress() {
        if (System.currentTimeMillis() >= this.endTime) {
            this.remove();
            return;
        }
        if (Bukkit.getCurrentTick() % 10 == 0) {
            for (final Block block : this.domeBlocks) {
                if (block.getType() == Material.OAK_LEAVES) {
                    Particle.VILLAGER_HAPPY.builder().location(block.getLocation().add(0.5, 0.5, 0.5)).count(1).spawn();
                }
            }
        }
    }
    
    public void remove() {
        super.remove();
        EntityDamageByEntityEvent.getHandlerList().unregister((Listener)this);
        for (final Block block : this.domeBlocks) {
            if (block.getType() == Material.OAK_LEAVES) {
                Particle.BLOCK_CRACK.builder().location(block.getLocation().add(0.5, 0.5, 0.5)).count(8).data((Object)block.getBlockData()).spawn();
                TempBlockManager.removeBlock(block);
            }
        }
    }
    
    private boolean hasPlantSource(final Player player, final double range) {
        final Location center = player.getLocation();
        for (int x = (int)(-range); x <= range; ++x) {
            for (int y = (int)(-range); y <= range; ++y) {
                for (int z = (int)(-range); z <= range; ++z) {
                    final Location loc = center.clone().add((double)x, (double)y, (double)z);
                    final Material type = loc.getBlock().getType();
                    if (ElementalAbility.isPlant(loc.getBlock()) || type == Material.GRASS_BLOCK || type == Material.DIRT || type.name().contains("LEAVES") || type.name().contains("LOG") || type.name().contains("WOOD")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return this.getClass().getSimpleName();
    }
    
    public Location getLocation() {
        return (this.centerLocation != null) ? this.centerLocation : this.player.getLocation();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.G;
    }
    
    public LeavesShieldConfig getSkillConfig() {
        return LeavesShieldConfig.getInstance();
    }
}
