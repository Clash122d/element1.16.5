// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.menu.ingredient;

import lombok.Generated;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.comprador.data.player.PlayerData;
import net.kyori.adventure.text.Component;
import ru.cwcode.cwutils.items.ItemBuilderFactory;
import ru.cwcode.cwutils.datetime.TimeFormatter;
import java.time.Duration;
import ru.cwcode.tkach.locale.Placeholder;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.Material;
import ru.cwcode.tkach.comprador.service.HotItemsService;
import ru.cwcode.tkach.comprador.service.PlayerDataService;
import ru.cwcode.tkach.comprador.service.SellService;
import ru.cwcode.tkach.comprador.config.MenuConfig;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public class HotItemIngredient implements Ingredient
{
    private static List<Integer> sellModes;
    private static MenuConfig menuConfig;
    private static SellService sellService;
    private static PlayerDataService playerDataService;
    private static HotItemsService hotItemsService;
    private final Material material;
    
    public ItemStack getItem(final MenuContext context) {
        final PlayerData playerData = HotItemIngredient.playerDataService.getPlayerData(context.player());
        final Integer sold = playerData.getHotItemSoldAmountMap().getOrDefault(this.material, 0);
        final int limit = HotItemIngredient.hotItemsService.getLimit(this.material);
        final Placeholders placeholders = Placeholder.add("price", HotItemIngredient.hotItemsService.getPrice(context.player(), this.material)).add("sell_mode_1", this.getSellModeMessage(playerData.getClickSellAmount(), 1)).add("sell_mode_16", this.getSellModeMessage(playerData.getClickSellAmount(), 16)).add("sell_mode_64", this.getSellModeMessage(playerData.getClickSellAmount(), 64)).add("sell_mode_all", this.getSellModeMessage(playerData.getClickSellAmount(), -1)).add("sold", (Object)sold).add("limit", limit).add("refresh", TimeFormatter.getFormattedTime(Duration.ofMillis(HotItemIngredient.hotItemsService.getNextItemsTime() - System.currentTimeMillis())));
        return ItemBuilderFactory.of(HotItemIngredient.menuConfig.sellItemHotIngredient.getItem(placeholders)).type(this.material).name((Component)Component.translatable(this.material.getTranslationKey())).build();
    }
    
    public void onClick(final MenuContext context, final ClickType clickType) {
        switch (clickType) {
            case LEFT: {
                HotItemIngredient.hotItemsService.sell(context.player(), this.material);
                break;
            }
            case RIGHT: {
                final PlayerData playerData = HotItemIngredient.playerDataService.getPlayerData(context.player());
                final int currentMode = playerData.getClickSellAmount();
                final int currentIndex = HotItemIngredient.sellModes.indexOf(currentMode);
                final int nextModeIndex = (currentIndex + 1 >= HotItemIngredient.sellModes.size()) ? 0 : (currentIndex + 1);
                playerData.setClickSellAmount(HotItemIngredient.sellModes.get(nextModeIndex));
                playerData.markForUpdate();
                context.view().drawInventory(context.player());
                break;
            }
        }
    }
    
    private String getSellModeMessage(final int selected, final int expected) {
        return ((selected == expected) ? HotItemIngredient.menuConfig.sellModeEnabled : HotItemIngredient.menuConfig.sellModeDisabled).serialize();
    }
    
    @Generated
    public HotItemIngredient(final Material material) {
        this.material = material;
    }
    
    static {
        HotItemIngredient.sellModes = List.of(1, 16, 64, -1);
    }
}
