// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.view;

import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ExchangeMenu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.MenuButton;
import java.util.function.Function;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.CategoryMenuIngredient;
import java.util.List;
import net.milkbowl.vault.economy.Economy;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.CoinExchangeService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.BuyMenuService;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.repository.CategoryMenuRepository;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.BuyMenuConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.ExchangeMenuConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.BuyDonateIngredient;
import ru.cwcode.tkach.refreshmenu.inventory.view.PagedView;

public class ExchangeBuyView extends PagedView<BuyDonateIngredient>
{
    private static ExchangeMenuConfig exchangeMenuConfig;
    private static BuyMenuConfig buyMenuConfig;
    private static CategoryMenuRepository categoryMenuRepository;
    private static MenuManager menuManager;
    private static BuyMenuService buyMenuService;
    private static CoinExchangeService coinExchangeService;
    private static Economy economy;
    private final List<String> categories;
    private int selected;
    
    public ExchangeBuyView() {
        this.selected = 0;
        this.categories = ExchangeBuyView.categoryMenuRepository.copyOf().stream().map(CategoryMenuIngredient::getCategory).toList();
        this.setShape(ExchangeBuyView.buyMenuConfig.getShape(ExchangeBuyView.exchangeMenuConfig.getUserSellsMenuIngredient(), ExchangeBuyView.exchangeMenuConfig.getCloseMenuIngredient(__ -> ExchangeBuyView.menuManager.open((Menu)new ExchangeMenu(), this.player)), ExchangeBuyView.exchangeMenuConfig.getUpdateMenuIngredient(), ExchangeBuyView.exchangeMenuConfig.getNextPageMenuIngredient(), ExchangeBuyView.exchangeMenuConfig.getPrevPageMenuIngredient()));
        final char menuChar = ExchangeBuyView.exchangeMenuConfig.getUpdateMenuIngredient().getMenuChar();
        this.getBehavior().bind(menuChar, ClickType.LEFT, this::updateOrdersAndReDraw);
        this.getBehavior().bind(menuChar, ClickType.RIGHT, this::reSortOrders);
        this.updateOrders();
    }
    
    private void updateOrders() {
        final String[] categories = (this.selected > 0) ? new String[] { this.categories.get(this.selected - 1) } : new String[0];
        this.setDynamic((List)ExchangeBuyView.buyMenuService.getBuyDonateIngredients(categories));
    }
    
    private void updateOrdersAndReDraw() {
        this.updateOrders();
        this.drawInventory(this.player);
    }
    
    private void reSortOrders() {
        ++this.selected;
        if (this.selected > this.categories.size()) {
            this.selected = 0;
        }
        this.placeholders.add("select", this.selected);
        this.updateOrdersAndReDraw();
    }
    
    public void open(final Player player) {
        this.placeholders.add("coins-balance", ExchangeBuyView.coinExchangeService.getCachedCoins(player)).add("money-balance", ExchangeBuyView.economy.getBalance((OfflinePlayer)player));
        super.open(player);
    }
}
