// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service;

import java.util.List;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.BuyDonateIngredient;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.Order;
import org.bukkit.entity.Player;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.MessageConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.GeneralConfig;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class BuyMenuService
{
    private GeneralConfig generalConfig;
    private MessageConfig messages;
    private CoinExchangeService coinExchangeService;
    private OrderService orderService;
    
    private BuyMenuService() {
    }
    
    public void buyDonate(final Player player, final Order order, final int coinsCost) {
        if (this.coinExchangeService.getCachedCoins(player) < coinsCost) {
            this.messages.notEnoughCoins.send((Audience)player);
            return;
        }
        if (order.getMoneyOffered() < coinsCost * this.generalConfig.getMoneyPerCoin()) {
            this.messages.orderInvalid.send((Audience)player);
            this.orderService.destroyOrder(order.toDTO());
            return;
        }
        this.orderService.completeOrder(player, order);
    }
    
    public BuyDonateIngredient getBuyDonateIngredient(final Order order) {
        final String playerName = order.getPlayerName();
        final String recipientName = order.getRecipientName();
        final int coinsPrice = order.getDonate().calculateCoinsPrice(recipientName, order.getParams());
        final int moneyCost = order.getMoneyOffered();
        return new BuyDonateIngredient(order, playerName, recipientName, coinsPrice, moneyCost);
    }
    
    public List<BuyDonateIngredient> getBuyDonateIngredients(final String... category) {
        return this.orderService.getCachedOrders(category).stream().map(order -> order.getDonate().toBuyIngredient(order)).toList();
    }
}
