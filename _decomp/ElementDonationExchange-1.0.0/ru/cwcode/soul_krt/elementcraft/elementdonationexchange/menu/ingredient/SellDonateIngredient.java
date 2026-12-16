// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient;

import lombok.Generated;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.locale.Placeholder;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import java.util.function.Consumer;
import org.bukkit.plugin.Plugin;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ExchangeUserSellsMenu;
import org.bukkit.Bukkit;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.OrderDTO;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ExchangeSellMenu;
import org.bukkit.entity.Player;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.Donate;
import net.milkbowl.vault.economy.Economy;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.CoinExchangeService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.OrderService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.SellMenuService;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.GeneralConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.ElementDonationExchange;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public class SellDonateIngredient implements Ingredient
{
    private static ElementDonationExchange elementDonationExchange;
    private static GeneralConfig generalConfig;
    private static MenuManager menuManager;
    private static SellMenuService sellMenuService;
    private static OrderService orderService;
    private static CoinExchangeService coinExchangeService;
    private static Economy economy;
    private final Donate donate;
    private final int coinsCost;
    private final int moneyCost;
    
    public String getDonateItem() {
        return this.donate.getName();
    }
    
    public void requestAndCreateOrder(final Player player, final int minMoneyCost) {
        final String playerName = player.getName();
        final Runnable onClose = () -> SellDonateIngredient.menuManager.open((Menu)new ExchangeSellMenu(player, this.donate.getMenuCategory()), player);
        final Consumer<String> requestRecipient = recipientName -> SellDonateIngredient.sellMenuService.requestMoneys(player, minMoneyCost, 0, moneyOffered -> {
            final OrderDTO orderDTO = new OrderDTO(playerName, this.getDonateItem(), recipientName, moneyOffered, System.currentTimeMillis());
            SellDonateIngredient.orderService.createOrder(player, orderDTO).thenAcceptAsync(isCreated -> {
                if (!(!isCreated)) {
                    Bukkit.getScheduler().runTask((Plugin)SellDonateIngredient.elementDonationExchange, () -> SellDonateIngredient.menuManager.open((Menu)new ExchangeUserSellsMenu(player), player));
                }
            });
        }, onClose);
        if (!this.donate.isCanBuyForOther()) {
            requestRecipient.accept(playerName);
            return;
        }
        SellDonateIngredient.sellMenuService.requestRecipient(player, requestRecipient, onClose);
    }
    
    public ItemStack getItem(final MenuContext context) {
        final Placeholders placeholders = Placeholder.add("money-cost", this.getMoneyCost());
        placeholders.merge(context.view().getPlaceholders());
        final ItemStack itemStack = this.getDonate().getSellMenuItem().getItem(placeholders);
        return itemStack;
    }
    
    public void onClick(final MenuContext context, final ClickType clickType) {
        switch (clickType) {
            case LEFT: {
                final int coinsCost = this.getCoinsCost();
                if (coinsCost <= 0) {
                    return;
                }
                final int minMoneyCost = coinsCost * SellDonateIngredient.generalConfig.getMoneyPerCoin();
                this.requestAndCreateOrder(context.player(), minMoneyCost);
                break;
            }
        }
    }
    
    @Generated
    public Donate getDonate() {
        return this.donate;
    }
    
    @Generated
    public int getCoinsCost() {
        return this.coinsCost;
    }
    
    @Generated
    public int getMoneyCost() {
        return this.moneyCost;
    }
    
    @Generated
    public SellDonateIngredient(final Donate donate, final int coinsCost, final int moneyCost) {
        this.donate = donate;
        this.coinsCost = coinsCost;
        this.moneyCost = moneyCost;
    }
}
