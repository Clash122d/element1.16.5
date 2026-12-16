// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient;

import lombok.Generated;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.cwutils.datetime.TimeFormatter;
import java.time.Duration;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.Order;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.BuyMenuService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.GeneralConfig;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public class BuyDonateIngredient implements Ingredient
{
    private static GeneralConfig generalConfig;
    private static BuyMenuService buyMenuService;
    private final Order order;
    private final String playerName;
    private final String recipientName;
    private final int coinsPrice;
    private final int moneyOffered;
    
    protected Placeholders getPlaceholders(final MenuContext context) {
        final int profit = (int)Math.floor(this.getOrder().calculateProfit());
        final long lifetime = this.getOrder().getDonate().getLifetime() - (System.currentTimeMillis() - this.getOrder().getCreationTime());
        final Placeholders placeholders = Placeholder.add("customer", this.getPlayerName()).add("recipient", this.getRecipientName()).add("coins-cost", this.getCoinsPrice()).add("money-offered", this.getMoneyOffered()).add("profit", profit).add("lifetime", TimeFormatter.getFormattedTime(Duration.ofMillis(lifetime)));
        placeholders.merge(context.view().getPlaceholders());
        return placeholders;
    }
    
    public ItemStack getItem(final MenuContext context) {
        final Placeholders placeholders = this.getPlaceholders(context);
        final ItemStack itemStack = this.getOrder().getDonate().getBuyMenuItem().getItem(placeholders);
        return itemStack;
    }
    
    public void onClick(final MenuContext context, final ClickType clickType) {
        if (context.player().getName().equals(this.getPlayerName())) {
            return;
        }
        switch (clickType) {
            case LEFT: {
                BuyDonateIngredient.buyMenuService.buyDonate(context.player(), this.getOrder(), this.getCoinsPrice());
                context.player().closeInventory();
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
    public BuyDonateIngredient(final Order order, final String playerName, final String recipientName, final int coinsPrice, final int moneyOffered) {
        this.order = order;
        this.playerName = playerName;
        this.recipientName = recipientName;
        this.coinsPrice = coinsPrice;
        this.moneyOffered = moneyOffered;
    }
}
