// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.menu.ingredient.skill;

import lombok.Generated;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.upgrade.skill.SkillUpgradeService;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.concurrent.CompletableFuture;
import com.projectkorra.projectkorra.data.skill.upgrade.UpgradeMode;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.Optional;
import ru.cwcode.cwutils.items.ItemBuilder;
import ru.cwcode.tkach.locale.Placeholders;
import com.projectkorra.projectkorra.data.skill.upgrade.UpgradeItem;
import java.util.List;
import java.util.Collection;
import net.kyori.adventure.text.Component;
import java.util.ArrayList;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Placeholder;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.data.skill.upgrade.LevelData;
import com.projectkorra.projectkorra.config.menu.SkillsMenuConfig;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import org.bukkit.event.inventory.ClickType;
import java.util.Set;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public final class UpgradeIngredient implements Ingredient
{
    private static final Set<ClickType> processingClicks;
    private final SkillConfig<?> skillConfig;
    private boolean canUpgrade;
    private boolean processing;
    
    public ItemStack getItem(final MenuContext context) {
        final UpgradeItem upgradeItem = SkillsMenuConfig.getInstance().getUpgradeItem();
        Placeholders placeholders = context.view().getPlaceholders();
        final LevelData levelData = ProjectKorra.getSkillUpgradeService().getLevelData(this.getSkillConfig().getSkillClass()).orElse(null);
        if (levelData == null) {
            return upgradeItem.item().getItemBuilder(placeholders).build();
        }
        final int needLevel = ProjectKorra.getSkillUpgradeService().getLevel(context.player(), this.getSkillConfig().getSkillClass()) + 1;
        if (needLevel > levelData.maxLevel()) {
            final ItemBuilder itemBuilder = upgradeItem.itemIfMaxLevel().getItemBuilder(placeholders);
            return itemBuilder.build();
        }
        final Placeholders costPlaceholders = Placeholder.add("levels", levelData.levelCost(needLevel).costExpLevels()).add("gems", levelData.levelCost(needLevel).costGems());
        placeholders = costPlaceholders.merge(placeholders);
        placeholders = this.getSkillConfig().getPlaceholders(needLevel).merge(placeholders);
        final List<Component> description = this.getSkillConfig().getUpgradeItemDescription(needLevel).orElse(this.getSkillConfig().getItemData().getDescription()).get(placeholders);
        final ItemBuilder upgradeItemBuilder = upgradeItem.item().getItemBuilder(placeholders);
        final List<Component> upgradeItemDescription = new ArrayList<Component>(upgradeItemBuilder.description());
        upgradeItemDescription.add((Component)Component.empty());
        upgradeItemDescription.addAll(description);
        upgradeItemBuilder.description((List)upgradeItemDescription);
        upgradeItemBuilder.customModelData(upgradeItem.modelDataIfCantUpgrade());
        final ItemStack itemStack = upgradeItemBuilder.build();
        ProjectKorra.getSkillUpgradeService().canUpgrade(context.player(), this.getSkillConfig().getSkillClass()).thenAccept(canUpgrade -> {
            this.canUpgrade = canUpgrade;
            this.unlock(context);
            return;
        });
        return itemStack;
    }
    
    private Optional<ItemStack> getItemStackInMenu(final MenuContext context) {
        final char upgradeChar = this.getSkillConfig().getSkillType().getUpgradeChar();
        final int index = context.view().getShape().getJoinedShape().indexOf(upgradeChar);
        final ItemStack itemStack = context.view().getInventory().getItem(index);
        return Optional.ofNullable(itemStack);
    }
    
    private void lock(final MenuContext context) {
        this.setProcessing(true);
        this.getItemStackInMenu(context).ifPresent(itemStack -> {
            final UpgradeItem upgradeItem = SkillsMenuConfig.getInstance().getUpgradeItem();
            final int model = upgradeItem.modelDataIfCantUpgrade();
            itemStack.setCustomModelData(Integer.valueOf(model));
        });
    }
    
    private void unlock(final MenuContext context, final int attempt) {
        Bukkit.getScheduler().runTaskLater((Plugin)ProjectKorra.getPlugin(), () -> {
            if (attempt < 3) {
                final ItemStack itemStack = this.getItemStackInMenu(context).orElse(null);
                if (itemStack == null) {
                    this.unlock(context, attempt + 1);
                    return;
                }
                else {
                    final UpgradeItem upgradeItem = SkillsMenuConfig.getInstance().getUpgradeItem();
                    final int model = this.canUpgrade ? upgradeItem.item().getCustomModelData() : upgradeItem.modelDataIfCantUpgrade();
                    itemStack.setCustomModelData(Integer.valueOf(model));
                }
            }
            this.setProcessing(false);
        }, 3L + 2L * attempt);
    }
    
    private void unlock(final MenuContext context) {
        this.unlock(context, 0);
    }
    
    public void onClick(final MenuContext context, final ClickType clickType) {
        if (this.isProcessing()) {
            return;
        }
        if (!UpgradeIngredient.processingClicks.contains(clickType)) {
            return;
        }
        final SkillUpgradeService upgradeService = ProjectKorra.getSkillUpgradeService();
        final Player player = context.player();
        this.lock(context);
        final CompletableFuture<Boolean> isUpgradedTask = switch (clickType) {
            case LEFT -> upgradeService.tryUpgrade(UpgradeMode.LEVELS, player, this.getSkillConfig().getSkillClass());
            case RIGHT -> upgradeService.tryUpgrade(UpgradeMode.GEMS, player, this.getSkillConfig().getSkillClass());
            default -> CompletableFuture.completedFuture(false);
        };
        isUpgradedTask.thenAccept(isUpgraded -> {
            if (!isUpgraded) {
                this.unlock(context);
            }
            else {
                context.view().drawInventory(player);
                player.getInventory().getContents();
                final ItemStack[] array;
                int i = 0;
                for (int length = array.length; i < length; ++i) {
                    final ItemStack itemStack = array[i];
                    GeneralMethods.updateSkillItem(player, itemStack, this.getSkillConfig());
                }
                final ItemStack[] savedHotbarItems;
                final ItemStack[] savedHotbar = savedHotbarItems = ProjectKorra.getSecondHotbarService().getSavedHotbarItems(player);
                int j = 0;
                for (int length2 = savedHotbarItems.length; j < length2; ++j) {
                    final ItemStack itemStack2 = savedHotbarItems[j];
                    GeneralMethods.updateSkillItem(player, itemStack2, this.getSkillConfig());
                }
                ProjectKorra.getSecondHotbarService().setSavedHotbarItems(player, savedHotbar);
            }
        });
    }
    
    @Generated
    public SkillConfig<?> getSkillConfig() {
        return this.skillConfig;
    }
    
    @Generated
    public boolean isCanUpgrade() {
        return this.canUpgrade;
    }
    
    @Generated
    public boolean isProcessing() {
        return this.processing;
    }
    
    @Generated
    public void setCanUpgrade(final boolean canUpgrade) {
        this.canUpgrade = canUpgrade;
    }
    
    @Generated
    public void setProcessing(final boolean processing) {
        this.processing = processing;
    }
    
    @Generated
    public UpgradeIngredient(final SkillConfig<?> skillConfig) {
        this.canUpgrade = false;
        this.processing = true;
        this.skillConfig = skillConfig;
    }
    
    static {
        processingClicks = Set.of(ClickType.LEFT, ClickType.RIGHT);
    }
}
