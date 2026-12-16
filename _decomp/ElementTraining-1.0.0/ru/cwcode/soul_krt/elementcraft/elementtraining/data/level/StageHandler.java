// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.data.level;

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
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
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
import org.bukkit.entity.Entity;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerExpChangeEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public interface StageHandler
{
    default void onTickPassedAsync() {
    }
    
    default void onTickPassedSync() {
    }
    
    default void onSecondPassedAsync() {
    }
    
    default void onSecondPassedSync() {
    }
    
    default void onCommandPreprocess(final PlayerCommandPreprocessEvent event, final Player player, final String message) {
    }
    
    default void onLivingEntitySpawn(final EntitySpawnEvent event, final LivingEntity entity) {
    }
    
    default void onEntityDeath(final EntityDeathEvent event, final LivingEntity entity) {
    }
    
    default void onPlayerKillEntity(final EntityDeathEvent event, final Player killer, final LivingEntity entity) {
    }
    
    default void onPlayerDamageEntity(final EntityDamageByEntityEvent event, final Player damager, final LivingEntity entity) {
    }
    
    default void onPlayerTakeDamage(final EntityDamageEvent event, final Player player) {
    }
    
    default void onPlayerTeleport(final PlayerTeleportEvent event, final Player player) {
    }
    
    default void onPlayerFoodLevelChange(final FoodLevelChangeEvent event, final Player player) {
    }
    
    default void onPlayerExpChange(final PlayerExpChangeEvent event, final Player player, final int amount) {
    }
    
    default void onPlayerInteractAtEntity(final PlayerInteractAtEntityEvent event, final Player player, final Entity entity) {
    }
    
    default void onPlayerLevelChange(final PlayerLevelChangeEvent event, final Player player, final int oldLevel, final int newLevel) {
    }
    
    default void onAbilityBookOpen(final AbilityBookOpenEvent event, final Player player) {
    }
    
    default void onElementsMenuOpen(final ElementsMenuOpenEvent event, final Player player, final ElementsViewSettings settings) {
    }
    
    default void onAbilitiesMenuTitleBuild(final AbilitiesMenuTitleBuildEvent event, final Player player, final String element, final StringBuilder titleBuilder) {
    }
    
    default void onAbilitiesMenuOpen(final AbilitiesMenuOpenEvent event, final Player player, final String element, final AbilitiesViewSettings settings) {
    }
    
    default void onBindChange(final BindChangeEvent event, final Player player, final String ability) {
    }
    
    default void onHudSlotBuild(final HudSlotBuildEvent event, final Player player, final CoreAbility ability, final int slot, final boolean isActive, final StringBuilder slotBuilder) {
    }
    
    default <T extends CoreAbility & Upgradeable> void onSkillUpgrade(final AsyncSkillUpgradeEvent event, final Player player, final UpgradeMode mode, final Class<T> skill, final int newLevel) {
    }
    
    default <T extends CoreAbility & Upgradeable> void onSkillItemTake(final SkillItemTakeEvent event, final Player player, final T skill, final ItemStack itemStack) {
    }
    
    default <T extends CoreAbility & Upgradeable> void onSkillItemInventoryClick(final SkillItemInventoryClickEvent event, final Player player, final T skill, final ItemStack itemStack) {
    }
    
    default <T extends CoreAbility & Upgradeable> void onSkillItemDrop(final SkillItemDropEvent event, final Player player, final T skill, final ItemStack itemStack) {
    }
    
    default void onPlayerChangeElement(final PlayerChangeElementEvent event, final Player player, final Element element) {
    }
    
    default void onAbilityStart(final AbilityStartEvent event, final Player player, final BendingPlayer bendingPlayer, final Ability ability) {
    }
    
    default void onPlayerCooldownChange(final PlayerCooldownChangeEvent event, final Player player, final Optional<CoreAbility> ability, final long cooldown) {
    }
    
    default void onPlayerDropItem(final PlayerDropItemEvent event, final Player player, final Item item) {
    }
    
    default void onSecondHotbarSwap(final SecondHotbarSwapEvent event, final Player player, final ItemStack[] secondHotbar) {
    }
    
    default void onBlockPlace(final BlockPlaceEvent event, final Player player, final Block block) {
    }
    
    default void onBlockBreak(final BlockBreakEvent event, final Player player, final Block block) {
    }
}
