// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient;

import lombok.Generated;
import net.kyori.adventure.text.Component;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.cwutils.datetime.TimeFormatter;
import java.time.Duration;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.plugin.Plugin;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ExchangeUserSellsMenu;
import org.bukkit.Bukkit;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.OrderDTO;
import org.bukkit.entity.Player;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.Order;
import net.milkbowl.vault.economy.Economy;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.CoinExchangeService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.OrderService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.SellMenuService;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.GeneralConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.ElementDonationExchange;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public class UserSellsDonateIngredient implements Ingredient
{
    private static ElementDonationExchange elementDonationExchange;
    private static GeneralConfig generalConfig;
    private static MenuManager menuManager;
    private static SellMenuService sellMenuService;
    private static OrderService orderService;
    private static CoinExchangeService coinExchangeService;
    private static Economy economy;
    private final Order order;
    private final String playerName;
    private final String recipientName;
    private final int coinsPrice;
    private final int moneyOffered;
    
    public void requestMoneysAndUpdateOrder(final Player player, final int minMoneyCost) {
        UserSellsDonateIngredient.sellMenuService.requestMoneys(player, minMoneyCost, this.getOrder().getMoneyOffered(), moneyOffered -> {
            final OrderDTO orderDTO = new OrderDTO(this.getOrder().getId(), this.getOrder().getPlayerName(), this.getOrder().getDonateItem(), this.getOrder().getRecipientName(), moneyOffered, this.getOrder().getCreationTime());
            UserSellsDonateIngredient.orderService.updateOrder(player, this.getOrder(), orderDTO).thenAcceptAsync(isUpdated -> {
                if (!(!isUpdated)) {
                    Bukkit.getScheduler().runTask((Plugin)UserSellsDonateIngredient.elementDonationExchange, () -> UserSellsDonateIngredient.menuManager.open((Menu)new ExchangeUserSellsMenu(player), player));
                }
            });
        }, () -> UserSellsDonateIngredient.menuManager.open((Menu)new ExchangeUserSellsMenu(player), player));
    }
    
    protected Placeholders getPlaceholders(final MenuContext context) {
        final int profit = (int)Math.floor(this.getOrder().calculateProfit());
        final long lifetime = this.getOrder().getDonate().getLifetime() - (System.currentTimeMillis() - this.getOrder().getCreationTime());
        final Placeholders placeholders = Placeholder.add("recipient", this.getRecipientName()).add("money-cost", this.getCoinsPrice() * UserSellsDonateIngredient.generalConfig.getMoneyPerCoin()).add("money-offered", this.getMoneyOffered()).add("profit", profit).add("lifetime", TimeFormatter.getFormattedTime(Duration.ofMillis(lifetime)));
        placeholders.merge(context.view().getPlaceholders());
        return placeholders;
    }
    
    public ItemStack getItem(final MenuContext context) {
        final Placeholders placeholders = this.getPlaceholders(context);
        final ItemStack itemStack = this.getOrder().getDonate().getUserSellsMenuItem().getItem(placeholders);
        return itemStack;
    }
    
    public void onClick(final MenuContext context, final ClickType clickType) {
        final Player player = context.player();
        switch (clickType) {
            case LEFT: {
                final int coinsCost = this.getCoinsPrice();
                if (coinsCost <= 0) {
                    return;
                }
                final int minMoneyCost = coinsCost * UserSellsDonateIngredient.generalConfig.getMoneyPerCoin();
                this.requestMoneysAndUpdateOrder(player, minMoneyCost);
                break;
            }
            case RIGHT: {
                player.closeInventory();
                UserSellsDonateIngredient.orderService.destroyOrder(this.getOrder()).thenAccept(isDestroyed -> {
                    if (!isDestroyed) {
                        player.sendMessage((Component)Component.text("\u041f\u0440\u043e\u0438\u0437\u043e\u0448\u043b\u0430 \u043e\u0448\u0438\u0431\u043a\u0430"));
                        return;
                    }
                    else {
                        Bukkit.getScheduler().runTask((Plugin)UserSellsDonateIngredient.elementDonationExchange, () -> UserSellsDonateIngredient.menuManager.open((Menu)new ExchangeUserSellsMenu(player), player));
                        return;
                    }
                });
                break;
            }
        }
    }
    
    @Generated
    public Order getOrder() {
        return this.order;
    }
    
    @Generated
    public String getPlayerName() {
        return this.playerName;
    }
    
    @Generated
    public String getRecipientName() {
        return this.recipientName;
    }
    
    @Generated
    public int getCoinsPrice() {
        return this.coinsPrice;
    }
    
    @Generated
    public int getMoneyOffered() {
        return this.moneyOffered;
    }
    
    @Generated
    public UserSellsDonateIngredient(final Order order, final String playerName, final String recipientName, final int coinsPrice, final int moneyOffered) {
        this.order = order;
        this.playerName = playerName;
        this.recipientName = recipientName;
        this.coinsPrice = coinsPrice;
        this.moneyOffered = moneyOffered;
    }
}
