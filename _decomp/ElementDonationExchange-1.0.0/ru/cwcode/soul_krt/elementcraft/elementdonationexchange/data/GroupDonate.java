// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data;

import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.BuyDonateIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.SellDonateIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.UserSellsDonateIngredient;
import lombok.Generated;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.GroupUserSellsDonateIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.GroupSellDonateIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.GroupBuyDonateIngredient;
import java.util.List;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonCreator;
import java.util.LinkedHashMap;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import java.util.Map;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.GroupDonateService;

public class GroupDonate extends Donate
{
    private static GroupDonateService groupDonateService;
    @JsonProperty("group")
    private final String group;
    private final int priority;
    @JsonProperty("timed-command")
    private final Message timedCommand;
    private final Map<Integer, Integer> variants;
    
    @JsonCreator
    public GroupDonate(@JsonProperty("name") final String name, @JsonProperty("view-name") final Message viewName, @JsonProperty("group") final String group, @JsonProperty("priority") final int priority, @JsonProperty("coins-price") final int exchangePrice, @JsonProperty("lifetime") final long lifetime, @JsonProperty("menu-category") final String menuCategory, @JsonProperty("sell-menu-item") final Ingredient sellMenuItem, @JsonProperty("buy-menu-item") final Ingredient buyMenuItem, @JsonProperty("user-sells-menu-item") final Ingredient userSellsMenuItem, @JsonProperty("can-by-for-other") final boolean canBuyForOther, @JsonProperty("command") final Message command, @JsonProperty("timed-command") final Message timedCommand) {
        super(name, viewName, exchangePrice, lifetime, menuCategory, sellMenuItem, buyMenuItem, userSellsMenuItem, canBuyForOther, command);
        this.variants = new LinkedHashMap<Integer, Integer>() {
            {
                this.put(30, 20);
                this.put(90, 50);
            }
        };
        this.priority = priority;
        this.group = group;
        this.timedCommand = timedCommand;
    }
    
    public int getCoinsPrice(final String recipientName, final int time) {
        return this.getVariants().getOrDefault(time, this.getCoinsPrice());
    }
    
    @Override
    public int calculateCoinsPrice(final String recipientName, final String... params) {
        return GroupDonate.groupDonateService.calculateCoinsPrice(this, recipientName, params);
    }
    
    @Override
    public int getCoinsPrice(final String recipient, final String... params) {
        return GroupDonate.groupDonateService.getCoinsPrice(this, recipient, params);
    }
    
    @Override
    public List<String> getCommands(final String recipient, final String... params) {
        return GroupDonate.groupDonateService.getCommands(this, recipient, params);
    }
    
    @Override
    public GroupBuyDonateIngredient toBuyIngredient(final Order order) {
        return GroupDonate.groupDonateService.getGroupBuyDonateIngredient(order);
    }
    
    @Override
    public GroupSellDonateIngredient toSellIngredient(final String playerName) {
        return GroupDonate.groupDonateService.getGroupSellDonateIngredient(this, playerName);
    }
    
    @Override
    public GroupUserSellsDonateIngredient toUserSellsIngredient(final Order order) {
        return GroupDonate.groupDonateService.getGroupUserSellsDonateIngredient(order);
    }
    
    @Generated
    public String getGroup() {
        return this.group;
    }
    
    @Generated
    public int getPriority() {
        return this.priority;
    }
    
    @Generated
    public Message getTimedCommand() {
        return this.timedCommand;
    }
    
    @Generated
    public Map<Integer, Integer> getVariants() {
        return this.variants;
    }
}
