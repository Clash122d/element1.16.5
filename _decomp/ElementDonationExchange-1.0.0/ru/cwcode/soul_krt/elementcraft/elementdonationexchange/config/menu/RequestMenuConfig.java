// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu;

import lombok.Generated;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config(path = "config/menu/request")
public class RequestMenuConfig extends ReloadableYmlConfig
{
    @JsonProperty("money-request-title")
    private Message moneyRequestTitle;
    @JsonProperty("money-request-title-if-incorrect")
    private Message moneyRequestTitleIfIncorrect;
    @JsonProperty("money-request-message-if-incorrect")
    private Message moneyRequestMessageIfIncorrect;
    @JsonProperty("money-request-title-if-small-offer")
    private Message moneyRequestTitleIfSmallOffer;
    @JsonProperty("money-request-message-if-small-offer")
    private Message moneyRequestMessageIfSmallOffer;
    @JsonProperty("money-request-title-if-not-money")
    private Message moneyRequestTitleIfNotMoney;
    @JsonProperty("money-request-message-if-not-money")
    private Message moneyRequestMessageIfNotMoney;
    @JsonProperty("money-request-item")
    private Ingredient moneyRequestItem;
    @JsonProperty("recipient-request-title")
    private Message recipientRequestTitle;
    @JsonProperty("recipient-request-title-if-not-recipient")
    private Message recipientRequestTitleIfNotMoney;
    @JsonProperty("recipient-request-message-if-not-recipient")
    private Message recipientRequestMessageIfNotMoney;
    @JsonProperty("recipient-request-item")
    private Ingredient recipientRequestItem;
    
    public RequestMenuConfig() {
        this.moneyRequestTitle = new Message("\u0421\u043a\u043e\u043b\u044c\u043a\u043e \u043c\u043e\u043d\u0435\u0442?");
        this.moneyRequestTitleIfIncorrect = new Message("\u0412\u0432\u0435\u0434\u0438\u0442\u0435 \u0447\u0438\u0441\u043b\u043e");
        this.moneyRequestMessageIfIncorrect = new Message("\u0412\u0432\u0435\u0434\u0438\u0442\u0435 \u0447\u0438\u0441\u043b\u043e");
        this.moneyRequestTitleIfSmallOffer = new Message("\u042d\u0442\u043e\u0433\u043e \u043c\u0430\u043b\u043e");
        this.moneyRequestMessageIfSmallOffer = new Message("\u042d\u0442\u043e\u0433\u043e \u043c\u0430\u043b\u043e");
        this.moneyRequestTitleIfNotMoney = new Message("\u0423 \u0432\u0430\u0441 \u0441\u0442\u043e\u043b\u044c\u043a\u043e \u043d\u0435\u0442");
        this.moneyRequestMessageIfNotMoney = new Message("\u0423 \u0432\u0430\u0441 \u0441\u0442\u043e\u043b\u044c\u043a\u043e \u043d\u0435\u0442");
        this.moneyRequestItem = (Ingredient)Ingredient.builder().type(Material.GOLD_BLOCK).name("<yellow>\u0417\u0430\u043a\u0430\u0437\u0430\u0442\u044c \u0437\u0430 <gold><money-offered>").description("<gray>\u043d\u0430\u0436\u043c\u0438\u0442\u0435, \u0447\u0442\u043e\u0431\u044b \u043f\u043e\u0434\u0442\u0432\u0435\u0440\u0434\u0438\u0442\u044c \u0437\u0430\u043a\u0430\u0437\u0430\u0442\u044c").customModelData(0).build();
        this.recipientRequestTitle = new Message("\u041a\u0430\u043a\u043e\u043c\u0443 \u0438\u0433\u0440\u043e\u043a\u0443?");
        this.recipientRequestTitleIfNotMoney = new Message("\u0422\u0430\u043a\u043e\u0433\u043e \u0438\u0433\u0440\u043e\u043a\u0430 \u043d\u0435\u0442");
        this.recipientRequestMessageIfNotMoney = new Message("\u0422\u0430\u043a\u043e\u0433\u043e \u0438\u0433\u0440\u043e\u043a\u0430 \u043d\u0435\u0442");
        this.recipientRequestItem = (Ingredient)Ingredient.builder().type(Material.ARMOR_STAND).description("<gold>\u041f\u043e\u0434\u0442\u0432\u0435\u0440\u0434\u0438\u0442\u044c").customModelData(0).build();
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    @Generated
    public Message getMoneyRequestTitle() {
        return this.moneyRequestTitle;
    }
    
    @Generated
    public Message getMoneyRequestTitleIfIncorrect() {
        return this.moneyRequestTitleIfIncorrect;
    }
    
    @Generated
    public Message getMoneyRequestMessageIfIncorrect() {
        return this.moneyRequestMessageIfIncorrect;
    }
    
    @Generated
    public Message getMoneyRequestTitleIfSmallOffer() {
        return this.moneyRequestTitleIfSmallOffer;
    }
    
    @Generated
    public Message getMoneyRequestMessageIfSmallOffer() {
        return this.moneyRequestMessageIfSmallOffer;
    }
    
    @Generated
    public Message getMoneyRequestTitleIfNotMoney() {
        return this.moneyRequestTitleIfNotMoney;
    }
    
    @Generated
    public Message getMoneyRequestMessageIfNotMoney() {
        return this.moneyRequestMessageIfNotMoney;
    }
    
    @Generated
    public Ingredient getMoneyRequestItem() {
        return this.moneyRequestItem;
    }
    
    @Generated
    public Message getRecipientRequestTitle() {
        return this.recipientRequestTitle;
    }
    
    @Generated
    public Message getRecipientRequestTitleIfNotMoney() {
        return this.recipientRequestTitleIfNotMoney;
    }
    
    @Generated
    public Message getRecipientRequestMessageIfNotMoney() {
        return this.recipientRequestMessageIfNotMoney;
    }
    
    @Generated
    public Ingredient getRecipientRequestItem() {
        return this.recipientRequestItem;
    }
}
