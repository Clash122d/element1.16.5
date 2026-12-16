// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.view;

import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.CategoryMenuIngredient;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ExchangeMenu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.MenuButton;
import net.milkbowl.vault.economy.Economy;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.CoinExchangeService;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.repository.CategoryMenuRepository;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.SellMenuConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.ExchangeMenuConfig;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;

public class ExchangeSellCategoryView extends View
{
    private static ExchangeMenuConfig exchangeMenuConfig;
    private static SellMenuConfig sellMenuConfig;
    private static CategoryMenuRepository categoryMenuRepository;
    private static MenuManager menuManager;
    private static CoinExchangeService coinExchangeService;
    private static Economy economy;
    
    public ExchangeSellCategoryView() {
        this.setShape(ExchangeSellCategoryView.sellMenuConfig.getShape(ExchangeSellCategoryView.exchangeMenuConfig.getCloseMenuIngredient(player -> ExchangeSellCategoryView.menuManager.open((Menu)new ExchangeMenu(), player))));
        ExchangeSellCategoryView.categoryMenuRepository.copyOf().forEach(category -> this.getShape().getIngredientMap().put(category.getMenuChar(), category));
    }
    
    public void open(final Player player) {
        this.placeholders.add("coins-balance", ExchangeSellCategoryView.coinExchangeService.getCachedCoins(player)).add("money-balance", ExchangeSellCategoryView.economy.getBalance((OfflinePlayer)player));
        super.open(player);
    }
}
