// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient;

import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.locale.Placeholders;
import org.bukkit.inventory.meta.ItemMeta;
import net.kyori.adventure.text.format.TextDecoration;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.tkach.locale.Message;
import net.kyori.adventure.text.Component;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.Donate;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.GroupDonate;
import java.util.List;
import java.util.Map;
import net.milkbowl.vault.economy.Economy;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.CoinExchangeService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.SellMenuService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.SellMenuConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.ExchangeMenuConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.GeneralConfig;

public class GroupSellDonateIngredient extends SellDonateIngredient
{
    private static GeneralConfig generalConfig;
    private static ExchangeMenuConfig exchangeMenuConfig;
    private static SellMenuConfig sellMenuConfig;
    private static SellMenuService sellMenuService;
    private static CoinExchangeService coinExchangeService;
    private static Economy economy;
    private final Map<Integer, Integer> variants;
    private final List<Integer> times;
    private final int variantsCount;
    private int selected;
    
    public GroupSellDonateIngredient(final GroupDonate groupDonate, final int coinsCost, final int moneyCost, final Map<Integer, Integer> variants) {
        super(groupDonate, coinsCost, moneyCost);
        this.selected = 0;
        this.variants = variants;
        this.times = variants.keySet().stream().toList();
        this.variantsCount = variants.size() + 1;
    }
    
    @Override
    public String getDonateItem() {
        final boolean isForever = this.selected == this.variantsCount - 1;
        return isForever ? this.getDonate().getName() : this.getDonate().getName().concat(":%s".formatted(this.times.get(this.selected)));
    }
    
    @Override
    public ItemStack getItem(final MenuContext context) {
        final ItemStack itemStack = this.getDonate().getSellMenuItem().getItem(context);
        final ItemMeta itemMeta = itemStack.getItemMeta();
        final List<Component> lore = itemMeta.lore();
        if (lore == null || lore.isEmpty()) {
            return itemStack;
        }
        final Message line = new Message((Component)lore.remove(0));
        for (int index = 0; index < this.variantsCount; ++index) {
            final boolean isForever = index == this.variantsCount - 1;
            final int coinsCost = isForever ? this.getCoinsCost() : this.variants.get(this.times.get(index));
            final int moneyCost = coinsCost * GroupSellDonateIngredient.generalConfig.getMoneyPerCoin();
            final String time = isForever ? "\u043d\u0430\u0432\u0441\u0435\u0433\u0434\u0430" : (String.valueOf(this.times.get(index)) + "\u0434\u043d.");
            final Message prefix = (this.selected == index) ? GroupSellDonateIngredient.exchangeMenuConfig.getIfSelected() : GroupSellDonateIngredient.exchangeMenuConfig.getIfNotSelected();
            final Placeholders placeholders = Placeholder.add("time", time).add("money-cost", moneyCost).add("selected", prefix.get());
            final Message groupMinPrice = (coinsCost > 0) ? GroupSellDonateIngredient.sellMenuConfig.getGroupMinPriceCanBuy() : GroupSellDonateIngredient.sellMenuConfig.getGroupMinPriceCantBuy();
            placeholders.add("group-min-price", groupMinPrice.get(placeholders));
            lore.add(index, line.get(placeholders).decoration(TextDecoration.ITALIC, false));
        }
        itemMeta.lore((List)lore);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
    
    @Override
    public void onClick(final MenuContext context, final ClickType clickType) {
        switch (clickType) {
            case LEFT: {
                final boolean isForever = this.selected == this.variantsCount - 1;
                final int coinsCost = isForever ? this.getCoinsCost() : this.variants.get(this.times.get(this.selected));
                if (coinsCost <= 0) {
                    return;
                }
                final int minMoneyCost = coinsCost * GroupSellDonateIngredient.generalConfig.getMoneyPerCoin();
                this.requestAndCreateOrder(context.player(), minMoneyCost);
                break;
            }
            case RIGHT: {
                ++this.selected;
                if (this.selected >= this.variantsCount) {
                    this.selected = 0;
                    break;
                }
                break;
            }
        }
    }
}
