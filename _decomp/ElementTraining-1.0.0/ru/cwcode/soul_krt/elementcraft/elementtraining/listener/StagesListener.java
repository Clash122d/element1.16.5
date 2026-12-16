// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.listener;

import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockPlaceEvent;
import com.projectkorra.projectkorra.event.SecondHotbarSwapEvent;
import org.bukkit.entity.Item;
import org.bukkit.event.player.PlayerDropItemEvent;
import java.util.Optional;
import com.projectkorra.projectkorra.event.PlayerCooldownChangeEvent;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.event.PlayerChangeElementEvent;
import com.projectkorra.projectkorra.event.SkillItemDropEvent;
import com.projectkorra.projectkorra.event.SkillItemInventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import com.projectkorra.projectkorra.event.SkillItemTakeEvent;
import com.projectkorra.projectkorra.data.skill.upgrade.UpgradeMode;
import com.projectkorra.projectkorra.event.AsyncSkillUpgradeEvent;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.event.HudSlotBuildEvent;
import com.projectkorra.projectkorra.event.BindChangeEvent;
import com.projectkorra.projectkorra.menu.view.AbilitiesViewSettings;
import com.projectkorra.projectkorra.event.AbilitiesMenuOpenEvent;
import com.projectkorra.projectkorra.event.AbilitiesMenuTitleBuildEvent;
import com.projectkorra.projectkorra.menu.view.ElementsViewSettings;
import com.projectkorra.projectkorra.event.ElementsMenuOpenEvent;
import com.projectkorra.projectkorra.event.AbilityBookOpenEvent;
import org.bukkit.event.player.PlayerLevelChangeEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerExpChangeEvent;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import java.util.Iterator;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelRunnerService;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelArenaService;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class StagesListener implements Listener
{
    private LevelArenaService levelArenaService;
    private LevelRunnerService levelRunnerService;
    
    private StagesListener() {
    }
    
    @EventHandler(ignoreCancelled = true)
    void onCommandPreprocess(final PlayerCommandPreprocessEvent event) {
        final Player player = event.getPlayer();
        final String message = event.getMessage();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onCommandPreprocess(event, player, message);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onEntitySpawn(final EntitySpawnEvent event) {
        final Entity entity2 = event.getEntity();
        if (!(entity2 instanceof LivingEntity)) {
            return;
        }
        final LivingEntity entity = (LivingEntity)entity2;
        final World world = entity.getWorld();
        if (this.levelArenaService.getWorldSession(world).isEmpty()) {
            return;
        }
        for (final LevelRunner levelRunner : this.levelRunnerService.getRunners()) {
            if (!levelRunner.isRegistered()) {
                continue;
            }
            final Player player = levelRunner.getPlayer();
            if (world != player.getWorld()) {
                continue;
            }
            final double distance = levelRunner.getPlayer().getLocation().distance(entity.getLocation());
            if (distance > levelRunner.getLevel().getMaxDistance()) {
                continue;
            }
            levelRunner.getStage().onLivingEntitySpawn(event, entity);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    void onEntityDeath(final EntityDeathEvent event) {
        final LivingEntity entity = event.getEntity();
        final World world = entity.getWorld();
        if (this.levelArenaService.getWorldSession(world).isEmpty()) {
            return;
        }
        final Iterator<LevelRunner> iterator = this.levelRunnerService.getRunners().iterator();
        LevelRunner levelRunner = null;
        while (iterator.hasNext()) {
            levelRunner = iterator.next();
            if (!levelRunner.isRegistered()) {
                continue;
            }
            final Player player = levelRunner.getPlayer();
            if (world != player.getWorld()) {
                continue;
            }
            final double distance = player.getLocation().distance(entity.getLocation());
            if (distance > levelRunner.getLevel().getMaxDistance()) {
                continue;
            }
            levelRunner.getStage().onEntityDeath(event, entity);
        }
        final Player killer = entity.getKiller();
        if (killer == null) {
            return;
        }
        this.levelRunnerService.getRunner(killer).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onPlayerKillEntity(event, killer, entity);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onPlayerDamageEntity(final EntityDamageByEntityEvent event) {
        final Entity entity2 = event.getEntity();
        if (!(entity2 instanceof LivingEntity)) {
            return;
        }
        final LivingEntity entity = (LivingEntity)entity2;
        final Entity damager = event.getDamager();
        if (damager instanceof final Player player) {
            this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
                if (!(!levelRunner.isRegistered())) {
                    levelRunner.getStage().onPlayerDamageEntity(event, player, entity);
                }
            });
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    void onPlayerTakeDamage(final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof final Player player) {
            this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
                if (!(!levelRunner.isRegistered())) {
                    levelRunner.getStage().onPlayerTakeDamage(event, player);
                }
            });
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    void onPlayerTeleport(final PlayerTeleportEvent event) {
        final Player player = event.getPlayer();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onPlayerTeleport(event, player);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onPlayerFoodLevelChange(final FoodLevelChangeEvent event) {
        final HumanEntity entity = event.getEntity();
        if (entity instanceof final Player player) {
            this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
                if (!(!levelRunner.isRegistered())) {
                    levelRunner.getStage().onPlayerFoodLevelChange(event, player);
                }
            });
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    void onPlayerExpChange(final PlayerExpChangeEvent event) {
        final Player player = event.getPlayer();
        final int amount = event.getAmount();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onPlayerExpChange(event, player, amount);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onPlayerInteractAtEntity(final PlayerInteractAtEntityEvent event) {
        final Player player = event.getPlayer();
        final Entity entity = event.getRightClicked();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onPlayerInteractAtEntity(event, player, entity);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onPlayerLevelChange(final PlayerLevelChangeEvent event) {
        final Player player = event.getPlayer();
        final int oldLevel = event.getOldLevel();
        final int newLevel = event.getNewLevel();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onPlayerLevelChange(event, player, oldLevel, newLevel);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onAbilityBookOpen(final AbilityBookOpenEvent event) {
        final Player player = event.getPlayer();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onAbilityBookOpen(event, player);
            }
        });
    }
    
    @EventHandler
    void onElementsMenuOpen(final ElementsMenuOpenEvent event) {
        final Player player = event.getPlayer();
        final ElementsViewSettings settings = event.getSettings();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onElementsMenuOpen(event, player, settings);
            }
        });
    }
    
    @EventHandler
    void onAbilitiesMenuTitleBuild(final AbilitiesMenuTitleBuildEvent event) {
        final Player player = event.getPlayer();
        final String element = event.getElement();
        final StringBuilder titleBuilder = event.getTitleBuilder();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onAbilitiesMenuTitleBuild(event, player, element, titleBuilder);
            }
        });
    }
    
    @EventHandler
    void onAbilitiesMenuOpen(final AbilitiesMenuOpenEvent event) {
        final Player player = event.getPlayer();
        final String element = event.getElement();
        final AbilitiesViewSettings settings = event.getSettings();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onAbilitiesMenuOpen(event, player, element, settings);
            }
        });
    }
    
    @EventHandler
    void onBindChange(final BindChangeEvent event) {
        final Player player = event.getPlayer();
        final String ability = event.getAbility();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onBindChange(event, player, ability);
            }
        });
    }
    
    @EventHandler
    void onHudSlotBuild(final HudSlotBuildEvent event) {
        final Player player = event.getPlayer();
        final CoreAbility ability = event.getAbility();
        final int slot = event.getSlot();
        final boolean isActive = event.isActive();
        final StringBuilder slotBuilder = event.getSlotBuilder();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onHudSlotBuild(event, player, ability, slot, isActive, slotBuilder);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onSkillUpdate(final AsyncSkillUpgradeEvent event) {
        final Player player = event.getPlayer();
        final UpgradeMode mode = event.getUpgradeMode();
        final int newLevel = event.getNewLevel();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onSkillUpgrade(event, player, mode, (Class<CoreAbility>)event.getSkill(), newLevel);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onSkillItemTake(final SkillItemTakeEvent event) {
        final Player player = event.getPlayer();
        final ItemStack itemStack = event.getItemStack();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onSkillItemTake(event, player, event.getSkill(), itemStack);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onSkillItemInventoryClick(final SkillItemInventoryClickEvent event) {
        final Player player = event.getPlayer();
        final ItemStack itemStack = event.getItemStack();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onSkillItemInventoryClick(event, player, event.getSkill(), itemStack);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onSkillItemDrop(final SkillItemDropEvent event) {
        final Player player = event.getPlayer();
        final ItemStack itemStack = event.getItemStack();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onSkillItemDrop(event, player, event.getSkill(), itemStack);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onPlayerChangeElement(final PlayerChangeElementEvent event) {
        final Player player = event.getTarget();
        final Element element = event.getElement();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onPlayerChangeElement(event, player, element);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onAbilityStart(final AbilityStartEvent event) {
        final BendingPlayer bendingPlayer = event.getBendingPlayer();
        final Player player = bendingPlayer.getPlayer();
        final Ability ability = event.getAbility();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onAbilityStart(event, player, bendingPlayer, ability);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onPlayerCooldownChange(final PlayerCooldownChangeEvent event) {
        final Player player = event.getPlayer();
        final CoreAbility ability = CoreAbility.getAbility(event.getAbility());
        final long cooldown = event.getCooldown();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onPlayerCooldownChange(event, player, Optional.ofNullable(ability), cooldown);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onPlayerDropItem(final PlayerDropItemEvent event) {
        final Player player = event.getPlayer();
        final Item item = event.getItemDrop();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onPlayerDropItem(event, player, item);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onSecondHotbarSwap(final SecondHotbarSwapEvent event) {
        final Player player = event.getPlayer();
        final ItemStack[] secondHotbar = event.getSecondHotbar();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onSecondHotbarSwap(event, player, secondHotbar);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onBlockPlace(final BlockPlaceEvent event) {
        final Player player = event.getPlayer();
        final Block block = event.getBlock();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onBlockPlace(event, player, block);
            }
        });
    }
    
    @EventHandler(ignoreCancelled = true)
    void onBlockBreak(final BlockBreakEvent event) {
        final Player player = event.getPlayer();
        final Block block = event.getBlock();
        this.levelRunnerService.getRunner(player).ifPresent(levelRunner -> {
            if (!(!levelRunner.isRegistered())) {
                levelRunner.getStage().onBlockBreak(event, player, block);
            }
        });
    }
}
