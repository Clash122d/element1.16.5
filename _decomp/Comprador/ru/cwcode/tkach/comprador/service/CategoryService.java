// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.service;

import org.bukkit.event.EventHandler;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.tkach.comprador.event.SellItemEvent;
import java.util.stream.Stream;
import ru.cwcode.tkach.comprador.data.Product;
import java.util.LinkedHashMap;
import ru.cwcode.tkach.comprador.data.CategoryLevel;
import ru.cwcode.tkach.comprador.data.player.PlayerData;
import ru.cwcode.tkach.comprador.data.player.SellItemData;
import java.util.function.Predicate;
import java.util.Map;
import java.util.Objects;
import org.bukkit.entity.Player;
import java.util.Iterator;
import ru.cwcode.tkach.comprador.data.Category;
import java.util.Optional;
import org.bukkit.Material;
import ru.cwcode.tkach.comprador.config.Messages;
import ru.cwcode.tkach.comprador.config.BuyerCategoriesRepository;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class CategoryService implements Listener
{
    BuyerCategoriesRepository categoriesRepository;
    PlayerDataService playerDataService;
    Messages messages;
    
    public Optional<Category> findCategory(final Material material) {
        for (final Category category : this.categoriesRepository.list()) {
            if (category.getItems().containsKey(material)) {
                return Optional.of(category);
            }
        }
        return Optional.empty();
    }
    
    public int getCategoryProgress(final Player player, final Category category) {
        final PlayerData playerData = this.playerDataService.getPlayerData(player);
        final CategoryLevel playerCategoryLevel = playerData.getCategoryLevel(category);
        final Map<Material, SellItemData> sellItemDataMap = playerData.getSellItemDataMap();
        final LinkedHashMap<Material, Product> categoryItems = category.getItems();
        final Stream<Object> stream = categoryItems.keySet().stream();
        final Map<Material, SellItemData> obj = sellItemDataMap;
        Objects.requireNonNull(obj);
        return stream.filter(obj::containsKey).mapToInt(x -> Math.min(sellItemDataMap.get(x).getSold(), playerCategoryLevel.getMaxStacksForItem() * 64)).sum();
    }
    
    @EventHandler
    private void onSellItem(final SellItemEvent event) {
        final Category category = event.getCategory();
        final PlayerData playerData = this.playerDataService.getPlayerData(event.getPlayer());
        final Integer categoryLevel = playerData.getCategoryLevels().getOrDefault(category.getKey(), 1);
        if (!category.getLevels().containsKey(categoryLevel + 1)) {
            return;
        }
        final CategoryLevel playerCategoryLevel = category.getLevels().get(categoryLevel);
        final int categorySoldSum = this.getCategoryProgress(event.getPlayer(), category);
        if (categorySoldSum >= playerCategoryLevel.getStacksToUpgrade() * 64) {
            playerData.getCategoryLevels().put(category.getKey(), categoryLevel + 1);
            for (final Material material : category.getItems().keySet()) {
                playerData.getSellItemData(material).setSold(0);
            }
            playerData.markForUpdate();
            this.messages.categoryLevelUpgraded.send((Audience)event.getPlayer(), Placeholder.add("category", event.getCategory().getDisplay().getTitle().get()).add("level", categoryLevel + 1));
        }
    }
}
