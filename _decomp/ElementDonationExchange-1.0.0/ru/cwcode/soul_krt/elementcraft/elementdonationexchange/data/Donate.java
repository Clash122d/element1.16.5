// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data;

import lombok.Generated;
import java.util.Objects;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.UserSellsDonateIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.SellDonateIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.BuyDonateIngredient;
import java.util.Arrays;
import ru.cwcode.tkach.locale.Placeholder;
import java.util.List;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonCreator;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.UserSellsMenuService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.BuyMenuService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.SellMenuService;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSubTypes;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.cwcode.tkach.config.repository.RepositoryEntry;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({ @JsonSubTypes.Type(value = Donate.class, name = "Donate"), @JsonSubTypes.Type(value = GroupDonate.class, name = "GroupDonate") })
public class Donate implements RepositoryEntry<String>
{
    private static SellMenuService sellMenuService;
    private static BuyMenuService buyMenuService;
    private static UserSellsMenuService userSellsMenuService;
    private final String name;
    @JsonProperty("view-name")
    private final Message viewName;
    @JsonProperty("coins-price")
    private final int coinsPrice;
    private final long lifetime;
    @JsonProperty("menu-category")
    private final String menuCategory;
    @JsonProperty("sell-menu-item")
    private final Ingredient sellMenuItem;
    @JsonProperty("buy-menu-item")
    private final Ingredient buyMenuItem;
    @JsonProperty("user-sells-menu-item")
    private final Ingredient userSellsMenuItem;
    @JsonProperty("can-buy-for-other")
    private final boolean canBuyForOther;
    private final Message command;
    
    @JsonCreator
    public Donate(@JsonProperty("name") final String name, @JsonProperty("view-name") final Message viewName, @JsonProperty("coins-price") final int coinsPrice, @JsonProperty("lifetime") final long lifetime, @JsonProperty("menu-category") final String menuCategory, @JsonProperty("sell-menu-item") final Ingredient sellMenuItem, @JsonProperty("buy-menu-item") final Ingredient buyMenuItem, @JsonProperty("user-sells-menu-item") final Ingredient userSellsMenuItem, @JsonProperty("can-by-for-other") final boolean canBuyForOther, @JsonProperty("command") final Message command) {
        this.name = name;
        this.viewName = viewName;
        this.coinsPrice = coinsPrice;
        this.lifetime = lifetime;
        this.menuCategory = menuCategory;
        this.sellMenuItem = sellMenuItem;
        this.buyMenuItem = buyMenuItem;
        this.userSellsMenuItem = userSellsMenuItem;
        this.canBuyForOther = canBuyForOther;
        this.command = command;
    }
    
    public int calculateCoinsPrice(final String playerName, final String... params) {
        return this.getCoinsPrice(playerName, params);
    }
    
    public int getCoinsPrice(final String playerName, final String... params) {
        return this.coinsPrice;
    }
    
    public List<String> getCommands(final String recipient, final String... params) {
        return Arrays.asList(this.getCommand().getLegacySection(Placeholder.add("recipient", recipient)).split(";"));
    }
    
    public BuyDonateIngredient toBuyIngredient(final Order order) {
        return Donate.buyMenuService.getBuyDonateIngredient(order);
    }
    
    public SellDonateIngredient toSellIngredient(final String playerName) {
        return Donate.sellMenuService.getSellDonateIngredient(this, playerName);
    }
    
    public UserSellsDonateIngredient toUserSellsIngredient(final Order order) {
        return Donate.userSellsMenuService.getUserSellsDonateIngredient(order);
    }
    
    public String getKey() {
        return this.getName();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o instanceof final Donate donate) {
            return Objects.equals(this.name, donate.name);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.name);
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public Message getViewName() {
        return this.viewName;
    }
    
    @Generated
    public int getCoinsPrice() {
        return this.coinsPrice;
    }
    
    @Generated
    public long getLifetime() {
        return this.lifetime;
    }
    
    @Generated
    public String getMenuCategory() {
        return this.menuCategory;
    }
    
    @Generated
    public Ingredient getSellMenuItem() {
        return this.sellMenuItem;
    }
    
    @Generated
    public Ingredient getBuyMenuItem() {
        return this.buyMenuItem;
    }
    
    @Generated
    public Ingredient getUserSellsMenuItem() {
        return this.userSellsMenuItem;
    }
    
    @Generated
    public boolean isCanBuyForOther() {
        return this.canBuyForOther;
    }
    
    @Generated
    public Message getCommand() {
        return this.command;
    }
}
