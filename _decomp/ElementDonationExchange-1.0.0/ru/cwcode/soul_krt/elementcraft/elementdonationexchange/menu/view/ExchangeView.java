// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.view;

import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.MenuButton;
import net.milkbowl.vault.economy.Economy;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.CoinExchangeService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.ExchangeMenuConfig;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;

public class ExchangeView extends View
{
    private static ExchangeMenuConfig exchangeMenuConfig;
    private static CoinExchangeService coinExchangeService;
    private static Economy economy;
    
    public ExchangeView() {
        this.setShape(ExchangeView.exchangeMenuConfig.getShape(ExchangeView.exchangeMenuConfig.getBuyMenuIngredient(), ExchangeView.exchangeMenuConfig.getSellMenuIngredient()));
    }
    
    public void open(final Player player) {
        this.placeholders.add("coins-balance", ExchangeView.coinExchangeService.getCachedCoins(player)).add("money-balance", ExchangeView.economy.getBalance((OfflinePlayer)player));
        super.open(player);
    }
}
