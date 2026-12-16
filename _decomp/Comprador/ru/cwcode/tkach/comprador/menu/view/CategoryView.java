// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.menu.view;

import org.bukkit.Material;
import java.util.Map;
import ru.cwcode.tkach.comprador.data.CategoryLevel;
import ru.cwcode.tkach.comprador.data.player.PlayerData;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.comprador.data.Category;
import ru.cwcode.tkach.comprador.service.CategoryService;
import ru.cwcode.tkach.comprador.service.PlayerDataService;
import ru.cwcode.tkach.comprador.config.MenuConfig;
import ru.cwcode.tkach.comprador.menu.ingredient.SellItemIngredient;
import ru.cwcode.tkach.refreshmenu.inventory.view.PagedView;

public class CategoryView extends PagedView<SellItemIngredient>
{
    private static MenuConfig menuConfig;
    private static PlayerDataService playerDataService;
    private static CategoryService categoryService;
    private final Category category;
    
    public CategoryView(final Player player, final Category category) {
        this.player = player;
        this.category = category;
        this.shape = CategoryView.menuConfig.categoryShapeOverride.getOrDefault(category.getShape(), CategoryView.menuConfig.defaultCategoryShape);
        this.setDynamic((List)category.getItems().keySet().stream().map(x -> new SellItemIngredient(category, x)).toList());
    }
    
    public void updatePlaceholders() {
        super.updatePlaceholders();
        final PlayerData playerData = CategoryView.playerDataService.getPlayerData(this.player);
        final CategoryLevel categoryLevel = playerData.getCategoryLevel(this.category);
        final Map<String, Integer> categoryLevels = playerData.getCategoryLevels();
        final Integer categoryLevelNumber = categoryLevels.getOrDefault(this.category.getKey(), 1);
        this.getPlaceholders().add("category", this.category.getDisplay().getTitle().get()).add("level", (Object)categoryLevelNumber).add("progress", "%.2f".formatted(CategoryView.categoryService.getCategoryProgress(this.player, this.category) / 64.0)).add("max_progress", categoryLevel.getStacksToUpgrade()).add("multiplier", "%.2f".formatted(categoryLevel.getMultiplier()));
    }
}
