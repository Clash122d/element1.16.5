// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.data.level;

import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockPlaceEvent;
import com.projectkorra.projectkorra.event.SkillItemDropEvent;
import com.projectkorra.projectkorra.event.SkillItemInventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import com.projectkorra.projectkorra.event.SkillItemTakeEvent;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.data.skill.upgrade.UpgradeMode;
import com.projectkorra.projectkorra.event.AsyncSkillUpgradeEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.Plugin;
import ru.cwcode.soul_krt.elementcraft.elementtraining.ElementTraining;
import org.bukkit.Bukkit;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.World;
import com.comphenix.protocol.ProtocolLibrary;
import ru.cwcode.cwutils.protocol.Packet;
import org.bukkit.Material;
import org.bukkit.Location;
import org.bukkit.Sound;
import ru.cwcode.soul_krt.elementcraft.elementtraining.event.TrainingStageCompleteEvent;
import java.util.Optional;
import java.util.function.Supplier;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.arena.ArenaSession;
import org.bukkit.entity.Player;

public interface Stage<LEVEL extends Level> extends StageHandler
{
    LevelRunner getLevelRunner();
    
    default LEVEL getLevel() {
        return (LEVEL)this.getLevelRunner().getLevel();
    }
    
    default Player getPlayer() {
        return this.getLevelRunner().getPlayer();
    }
    
    default ArenaSession getArenaSession() {
        return this.getLevelRunner().getArenaSession();
    }
    
    int getStageNumber();
    
    Supplier<Optional<Stage<LEVEL>>> getNextStage();
    
    boolean condition();
    
    default void complete(final boolean force) {
        if (!force && !this.condition()) {
            return;
        }
        final TrainingStageCompleteEvent event = new TrainingStageCompleteEvent(this.getPlayer(), this.getLevelRunner());
        event.callEvent();
        if (!force) {
            this.getPlayer().playSound(this.getPlayer().getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
        }
        this.remove();
        this.getNextStage().get().ifPresentOrElse(stage -> this.getLevelRunner().setStage(stage), () -> this.getLevelRunner().complete());
    }
    
    default void complete() {
        this.complete(false);
    }
    
    default void fillPortal() {
        final World world = this.getArenaSession().worldSession().getWorld();
        final Location pos1 = this.getLevel().getLocationPortalPos1(this.getArenaSession());
        final Location pos2 = this.getLevel().getLocationPortalPos2(this.getArenaSession());
        final int xFrom = Math.min(pos1.getBlockX(), pos2.getBlockX());
        final int xTo = Math.max(pos1.getBlockX(), pos2.getBlockX());
        final int yFrom = Math.min(pos1.getBlockY(), pos2.getBlockY());
        final int yTo = Math.max(pos1.getBlockY(), pos2.getBlockY());
        final int zFrom = Math.min(pos1.getBlockZ(), pos2.getBlockZ());
        final int zTo = Math.max(pos1.getBlockZ(), pos2.getBlockZ());
        for (int x = xFrom; x <= xTo; ++x) {
            for (int y = yFrom; y <= yTo; ++y) {
                for (int z = zFrom; z <= zTo; ++z) {
                    final Location location = new Location(world, (double)x, (double)y, (double)z);
                    final PacketContainer blockUpdatePacket = Packet.getBlockUpdatePacket(location, Material.WATER.createBlockData());
                    ProtocolLibrary.getProtocolManager().sendServerPacket(this.getPlayer(), blockUpdatePacket);
                }
            }
        }
    }
    
    default void onTickPassedAsync() {
        final Location locationTeleport = this.getLevel().getLocationTeleport(this.getArenaSession());
        if (this.getPlayer().getWorld() != locationTeleport.getWorld()) {
            return;
        }
        final double distance = this.getPlayer().getLocation().distance(locationTeleport);
        final boolean needTeleport = distance > this.getLevel().getMaxDistance() || this.getPlayer().getLocation().getBlockY() <= 0;
        if (needTeleport) {
            Bukkit.getScheduler().runTask((Plugin)ElementTraining.getPlugin((Class)ElementTraining.class), () -> this.getPlayer().teleport(locationTeleport));
        }
    }
    
    default void onCommandPreprocess(final PlayerCommandPreprocessEvent event, final Player player, final String message) {
        final boolean isAvailableCommand = this.getLevel().isAvailableCommand(message);
        if (!isAvailableCommand) {
            event.setCancelled(true);
        }
    }
    
    default void onLivingEntitySpawn(final EntitySpawnEvent event, final LivingEntity entity) {
        final boolean canSpawn = entity.getEntitySpawnReason() == CreatureSpawnEvent.SpawnReason.CUSTOM;
        if (!canSpawn) {
            event.setCancelled(true);
        }
    }
    
    default void onEntityDeath(final EntityDeathEvent event, final LivingEntity entity) {
        event.getDrops().clear();
    }
    
    default void onPlayerTeleport(final PlayerTeleportEvent event, final Player player) {
        final World world = this.getArenaSession().worldSession().getWorld();
        if (event.getTo().getWorld() == world) {
            return;
        }
        event.setCancelled(true);
    }
    
    default void onPlayerTakeDamage(final EntityDamageEvent event, final Player player) {
        event.setCancelled(true);
    }
    
    default void onPlayerFoodLevelChange(final FoodLevelChangeEvent event, final Player player) {
        event.setCancelled(true);
    }
    
    default <T extends CoreAbility & Upgradeable> void onSkillUpgrade(final AsyncSkillUpgradeEvent event, final Player player, final UpgradeMode mode, final Class<T> skill, final int newLevel) {
        event.setCancelled(true);
    }
    
    default <T extends CoreAbility & Upgradeable> void onSkillItemTake(final SkillItemTakeEvent event, final Player player, final T skill, final ItemStack itemStack) {
        event.setCancelled(true);
    }
    
    default <T extends CoreAbility & Upgradeable> void onSkillItemInventoryClick(final SkillItemInventoryClickEvent event, final Player player, final T skill, final ItemStack itemStack) {
        event.setCancelled(true);
    }
    
    default <T extends CoreAbility & Upgradeable> void onSkillItemDrop(final SkillItemDropEvent event, final Player player, final T skill, final ItemStack itemStack) {
        event.setCancelled(true);
    }
    
    default void onBlockPlace(final BlockPlaceEvent event, final Player player, final Block block) {
        event.setCancelled(true);
    }
    
    default void onBlockBreak(final BlockBreakEvent event, final Player player, final Block block) {
        event.setCancelled(true);
    }
    
    void remove();
}
