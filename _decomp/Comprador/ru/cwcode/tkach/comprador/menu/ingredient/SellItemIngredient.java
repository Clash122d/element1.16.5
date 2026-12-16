// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.menu.ingredient;

import lombok.Generated;
import java.util.Collection;
import java.util.Set;
import ru.cwcode.tkach.comprador.menu.view.CategoryView;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.IngredientImpl;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.comprador.data.CategoryLevel;
import ru.cwcode.tkach.comprador.data.player.SellItemData;
import ru.cwcode.tkach.comprador.data.player.PlayerData;
import net.kyori.adventure.text.Component;
import ru.cwcode.cwutils.items.ItemBuilderFactory;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.tkach.comprador.data.Product;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.Material;
import ru.cwcode.tkach.comprador.data.Category;
import ru.cwcode.tkach.comprador.service.PlayerDataService;
import ru.cwcode.tkach.comprador.service.SellService;
import ru.cwcode.tkach.comprador.config.MenuConfig;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public class SellItemIngredient implements Ingredient
{
    private static final List<Integer> sellModes;
    private static MenuConfig menuConfig;
    private static SellService sellService;
    private static PlayerDataService playerDataService;
    private final Category category;
    private final Material material;
    
    public ItemStack getItem(final MenuContext context) {
        final PlayerData playerData = SellItemIngredient.playerDataService.getPlayerData(context.player());
        final SellItemData sellItemData = playerData.getSellItemData(this.material);
        final CategoryLevel categoryLevel = playerData.getCategoryLevel(this.category);
        final int categoryPerItemMaxStacks = categoryLevel.getMaxStacksForItem();
        final int countsAs = this.category.getItems().get(this.material).countsAs();
        final Placeholders placeholders = Placeholder.add("price", SellItemIngredient.sellService.getPrice(context.player(), this.category, this.material)).add("auto_sell_status", (sellItemData.isAutoSellEnabled() ? SellItemIngredient.menuConfig.autoSellEnabled : SellItemIngredient.menuConfig.autoSellDisabled).get()).add("sell_mode_1", this.getSellModeMessage(playerData.getClickSellAmount(), 1)).add("sell_mode_16", this.getSellModeMessage(playerData.getClickSellAmount(), 16)).add("sell_mode_64", this.getSellModeMessage(playerData.getClickSellAmount(), 64)).add("sell_mode_all", this.getSellModeMessage(playerData.getClickSellAmount(), -1)).add("progress", "%.2f".formatted(Math.min(sellItemData.getSold() / 64.0, categoryPerItemMaxStacks))).add("max_progress", categoryPerItemMaxStacks).add("counts_as", countsAs);
        final IngredientImpl ingredient = (countsAs == 0) ? SellItemIngredient.menuConfig.sellItemNoProgressIngredient : ((countsAs == 1) ? SellItemIngredient.menuConfig.sellItemCountsAs1Ingredient : SellItemIngredient.menuConfig.sellItemIngredient);
        return ItemBuilderFactory.of(ingredient.getItem(placeholders)).type(this.material).name((Component)Component.translatable(this.material.getTranslationKey())).build();
    }
    
    public void onClick(final MenuContext context, final ClickType clickType) {
        switch (clickType) {
            case LEFT: {
                SellItemIngredient.sellService.sell(context.player(), this.category, this.material);
                final CategoryView view = (CategoryView)context.view();
                view.updatePlaceholders();
                view.getDrawer().drawChars(context, (Collection)Set.of('U'));
                break;
            }
            case RIGHT: {
                final PlayerData playerData = SellItemIngredient.playerDataService.getPlayerData(context.player());
                final int currentMode = playerData.getClickSellAmount();
                final int currentIndex = SellItemIngredient.sellModes.indexOf(currentMode);
                final int nextModeIndex = (currentIndex + 1 >= SellItemIngredient.sellModes.size()) ? 0 : (currentIndex + 1);
                playerData.setClickSellAmount(SellItemIngredient.sellModes.get(nextModeIndex));
                playerData.markForUpdate();
                context.view().drawInventory(context.player());
                break;
            }
            case DROP:
            case MIDDLE: {
                final PlayerData playerData = SellItemIngredient.playerDataService.getPlayerData(context.player());
                final SellItemData sellItemData = playerData.getSellItemData(this.material);
                sellItemData.setAutoSellEnabled(!sellItemData.isAutoSellEnabled());
                playerData.markForUpdate();
                break;
            }
        }
    }
    
    private String getSellModeMessage(final int selected, final int expected) {
        return ((selected == expected) ? SellItemIngredient.menuConfig.sellModeEnabled : SellItemIngredient.menuConfig.sellModeDisabled).serialize();
    }
    
    @Generated
    public SellItemIngredient(final Category category, final Material material) {
        this.category = category;
        this.material = material;
    }
    
    static {
        sellModes = List.of(1, 16, 64, -1);
    }
}
