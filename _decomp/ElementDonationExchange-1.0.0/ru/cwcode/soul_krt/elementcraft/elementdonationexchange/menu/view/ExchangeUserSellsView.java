// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.view;

import org.bukkit.OfflinePlayer;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ExchangeBuyMenu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.MenuButton;
import org.bukkit.entity.Player;
import net.milkbowl.vault.economy.Economy;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.CoinExchangeService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.UserSellsMenuService;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.UserSellsMenuConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.ExchangeMenuConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.UserSellsDonateIngredient;
import ru.cwcode.tkach.refreshmenu.inventory.view.PagedView;

public class ExchangeUserSellsView extends PagedView<UserSellsDonateIngredient>
{
    private static ExchangeMenuConfig exchangeMenuConfig;
    private static UserSellsMenuConfig userSellsMenuConfig;
    private static MenuManager menuManager;
    private static UserSellsMenuService userSellsMenuService;
    private static CoinExchangeService coinExchangeService;
    private static Economy economy;
    
    public ExchangeUserSellsView(final Player player) {
        this.setShape(ExchangeUserSellsView.userSellsMenuConfig.getShape(ExchangeUserSellsView.exchangeMenuConfig.getCloseMenuIngredient(__ -> ExchangeUserSellsView.menuManager.open((Menu)new ExchangeBuyMenu(), player)), ExchangeUserSellsView.exchangeMenuConfig.getNextPageMenuIngredient(), ExchangeUserSellsView.exchangeMenuConfig.getPrevPageMenuIngredient()));
        this.setDynamic((List)ExchangeUserSellsView.userSellsMenuService.getUserSellsDonateIngredients(player));
    }
    
    public void open(final Player player) {
        this.placeholders.add("coins-balance", ExchangeUserSellsView.coinExchangeService.getCachedCoins(player)).add("money-balance", ExchangeUserSellsView.economy.getBalance((OfflinePlayer)player));
        super.open(player);
    }
}
