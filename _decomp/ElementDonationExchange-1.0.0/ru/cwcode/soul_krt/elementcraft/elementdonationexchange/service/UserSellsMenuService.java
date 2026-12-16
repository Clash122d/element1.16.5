// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service;

import java.util.List;
import org.bukkit.entity.Player;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.UserSellsDonateIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.Order;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class UserSellsMenuService
{
    private OrderService orderService;
    
    private UserSellsMenuService() {
    }
    
    public UserSellsDonateIngredient getUserSellsDonateIngredient(final Order order) {
        final String playerName = order.getPlayerName();
        final String recipientName = order.getRecipientName();
        final int coinsPrice = order.getDonate().calculateCoinsPrice(recipientName, order.getParams());
        final int moneyOffered = order.getMoneyOffered();
        return new UserSellsDonateIngredient(order, playerName, recipientName, coinsPrice, moneyOffered);
    }
    
    public List<UserSellsDonateIngredient> getUserSellsDonateIngredients(final Player player) {
        return this.orderService.getCachedOrders(player).stream().map(order -> order.getDonate().toUserSellsIngredient(order)).toList();
    }
}
