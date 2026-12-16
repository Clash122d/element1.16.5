// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient;

import ru.cwcode.cwutils.numbers.NumbersUtils;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.Order;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.BuyMenuService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.GeneralConfig;

public class GroupUserSellsDonateIngredient extends UserSellsDonateIngredient
{
    private static GeneralConfig generalConfig;
    private static BuyMenuService buyMenuService;
    
    public GroupUserSellsDonateIngredient(final Order order, final String playerName, final String recipientName, final int coinsPrice, final int moneyOffered) {
        super(order, playerName, recipientName, coinsPrice, moneyOffered);
    }
    
    @Override
    protected Placeholders getPlaceholders(final MenuContext context) {
        final Placeholders placeholders = super.getPlaceholders(context);
        final String[] params = this.getOrder().getParams();
        final boolean isForever = params.length != 1 || !NumbersUtils.isInteger(params[0]);
        final String time = isForever ? "\u043d\u0430\u0432\u0441\u0435\u0433\u0434\u0430" : (params[0] + " \u0434\u043d\u0435\u0439");
        return placeholders.add("time", time);
    }
}
