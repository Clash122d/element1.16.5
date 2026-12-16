// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.view;

import org.bukkit.OfflinePlayer;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ExchangeSellCategoryMenu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.MenuButton;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.CategoryMenuIngredient;
import org.bukkit.entity.Player;
import net.milkbowl.vault.economy.Economy;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.CoinExchangeService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.SellMenuService;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.repository.CategoryMenuRepository;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.ExchangeMenuConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.SellDonateIngredient;
import ru.cwcode.tkach.refreshmenu.inventory.view.PagedView;

public class ExchangeSellView extends PagedView<SellDonateIngredient>
{
    private static ExchangeMenuConfig exchangeMenuConfig;
    private static CategoryMenuRepository categoryMenuRepository;
    private static MenuManager menuManager;
    private static SellMenuService sellMenuService;
    private static CoinExchangeService coinExchangeService;
    private static Economy economy;
    
    public ExchangeSellView(final Player player, final String category) {
        final CategoryMenuIngredient categoryMenuIngredient = ExchangeSellView.categoryMenuRepository.get((Object)category).orElseThrow();
        this.setShape(categoryMenuIngredient.getShape(ExchangeSellView.exchangeMenuConfig.getCloseMenuIngredient(__ -> ExchangeSellView.menuManager.open((Menu)new ExchangeSellCategoryMenu(), player)), ExchangeSellView.exchangeMenuConfig.getNextPageMenuIngredient(), ExchangeSellView.exchangeMenuConfig.getPrevPageMenuIngredient()));
        this.setDynamic((List)ExchangeSellView.sellMenuService.getSellDonateIngredients(category, player.getName()));
    }
    
    public void open(final Player player) {
        this.placeholders.add("coins-balance", ExchangeSellView.coinExchangeService.getCachedCoins(player)).add("money-balance", ExchangeSellView.economy.getBalance((OfflinePlayer)player));
        super.open(player);
    }
}
