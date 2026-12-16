// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.plantbending.elementcraft;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.config.skills.plant.IvyConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.Material;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.util.Vector;
import org.bukkit.Sound;
import org.bukkit.Particle;
import java.util.Set;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.event.Listener;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.PlantAbility;

public class Ivy extends PlantAbility implements Upgradeable, Listener
{
    private final int level;
    private final int range;
    private final long cooldown;
    private Block attachedBlock;
    private Location originalLocation;
    private boolean isAttached;
    
    public Ivy(final Player player) {
        super(player);
        this.level = ProjectKorra.getSkillUpgradeService().getLevel(this.player, this);
        this.range = this.getSkillConfig().getRange(this.level);
        this.cooldown = this.getSkillConfig().getCooldown(this.level);
        this.isAttached = false;
        if (GeneralMethods.isRegionProtectedFromBuild(player, "Ivy", player.getLocation())) {
            return;
        }
        if (!this.trySetCooldown()) {
            return;
        }
        if (!this.hasPlantSource(player, this.getSkillConfig().getSourceRange())) {
            return;
        }
        final Block targetBlock = this.getTargetBlock();
        if (targetBlock == null) {
            return;
        }
        this.attachToBlock(targetBlock);
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)ProjectKorra.plugin);
        this.start();
    }
    
    private Block getTargetBlock() {
        final Block target = this.player.getTargetBlock((Set)null, this.range);
        if (target != null && target.getType().isSolid() && target.getLocation().distance(this.player.getLocation()) <= this.range) {
            return target;
        }
        return null;
    }
    
    private void attachToBlock(final Block block) {
        this.attachedBlock = block;
        this.originalLocation = this.player.getLocation().clone();
        this.isAttached = true;
        final Location attachLocation = this.getAttachLocation(block);
        this.player.teleport(attachLocation);
        Particle.VILLAGER_HAPPY.builder().location(attachLocation).count(10).spawn();
        this.player.getWorld().playSound(attachLocation, Sound.BLOCK_GRASS_PLACE, 1.0f, 1.2f);
    }
    
    private Location getAttachLocation(final Block block) {
        final Location blockLoc = block.getLocation().add(0.5, 0.0, 0.5);
        final Location playerLoc = this.player.getLocation();
        final Vector direction = blockLoc.toVector().subtract(playerLoc.toVector()).normalize();
        return blockLoc.subtract(direction.multiply(1.2)).add(0.0, 1.0, 0.0);
    }
    
    @EventHandler
    public void onBlockBreak(final BlockBreakEvent event) {
        if (this.attachedBlock != null && event.getBlock().equals(this.attachedBlock)) {
            this.detach();
        }
    }
    
    @EventHandler
    public void onPlayerMove(final PlayerMoveEvent event) {
        if (!event.getPlayer().equals(this.player) || !this.isAttached) {
            return;
        }
        if (this.attachedBlock != null && this.player.getLocation().distance(this.attachedBlock.getLocation()) > 3.0) {
            this.detach();
        }
    }
    
    private void detach() {
        this.isAttached = false;
        if (this.player.isOnline()) {
            Particle.BLOCK_CRACK.builder().location(this.player.getLocation()).count(10).data((Object)Material.VINE.createBlockData()).spawn();
        }
        this.remove();
    }
    
    public void progress() {
        if (!this.isAttached || this.attachedBlock == null) {
            this.remove();
            return;
        }
        if (!this.attachedBlock.getType().isSolid()) {
            this.detach();
            return;
        }
        if (Bukkit.getCurrentTick() % 10 == 0) {
            Particle.VILLAGER_HAPPY.builder().location(this.player.getLocation().add(0.0, 2.0, 0.0)).count(3).spawn();
        }
    }
    
    public void remove() {
        super.remove();
        BlockBreakEvent.getHandlerList().unregister((Listener)this);
        PlayerMoveEvent.getHandlerList().unregister((Listener)this);
        this.isAttached = false;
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
        return this.player.getLocation();
    }
    
    @Override
    public SkillType getSkillType() {
        return SkillType.E;
    }
    
    public IvyConfig getSkillConfig() {
        return IvyConfig.getInstance();
    }
}
