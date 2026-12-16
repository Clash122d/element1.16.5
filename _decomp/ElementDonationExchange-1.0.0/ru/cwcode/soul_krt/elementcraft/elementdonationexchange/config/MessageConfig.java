// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config;

import lombok.Generated;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config(path = "config/messages")
public class MessageConfig extends ReloadableYmlConfig
{
    @JsonProperty("you-have-reached-your-order-limit")
    public Message youHaveReachedYourOrderLimit;
    @JsonProperty("your-order-has-destroyed-you-got-$money")
    public Message yourOrderHasDestroyedYouGot$MoneyOffered;
    @JsonProperty("cant-create-order")
    public Message cantCreateOrder;
    @JsonProperty("order-created-successfully")
    public Message orderCreatedSuccessfully;
    @JsonProperty("not-enough-coins")
    public Message notEnoughCoins;
    @JsonProperty("not-enough-money")
    public Message notEnoughMoney;
    @JsonProperty("order-succefully-completed-buyer")
    public Message orderSuccessfullyCompletedBuyer;
    @JsonProperty("order-succefully-completed-customer")
    public Message orderSuccessfullyCompletedCustomer;
    @JsonProperty("order-invalid")
    public Message orderInvalid;
    @JsonProperty("order-not-updated")
    public Message orderNotUpdated;
    @JsonProperty("order-updated-successfully")
    public Message orderUpdatedSuccessfully;
    
    private MessageConfig() {
        this.youHaveReachedYourOrderLimit = new Message("\u0412\u044b \u0434\u043e\u0441\u0442\u0438\u0433\u043b\u0438 \u043b\u0438\u043c\u0438\u0442\u0430 \u043f\u043e \u0437\u0430\u043a\u0430\u0437\u0430\u043c");
        this.yourOrderHasDestroyedYouGot$MoneyOffered = new Message("\u0412\u0430\u0448 \u0437\u0430\u043a\u0430\u0437 \u0431\u044b\u043b \u0443\u0434\u0430\u043b\u0451\u043d, <money-offered>$ \u0432\u043e\u0437\u0432\u0440\u0430\u0449\u0435\u043d\u044b \u043d\u0430 \u0432\u0430\u0448 \u0441\u0447\u0451\u0442");
        this.cantCreateOrder = new Message("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043e\u0437\u0434\u0430\u0442\u044c \u0437\u0430\u043a\u0430\u0437, \u043f\u043e\u043f\u0440\u043e\u0431\u0443\u0439\u0442\u0435 \u043f\u043e\u0437\u0436\u0435");
        this.orderCreatedSuccessfully = new Message("\u0412\u0430\u0448 \u0437\u0430\u043a\u0430\u0437 \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0440\u0430\u0437\u043c\u0435\u0449\u0451\u043d");
        this.notEnoughCoins = new Message("<yellow>\u041d\u0435\u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u0431\u0438\u0440\u0436\u0430-\u043a\u043e\u0438\u043d\u043e\u0432");
        this.notEnoughMoney = new Message("<yellow>\u041d\u0435\u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u043c\u043e\u043d\u0435\u0442");
        this.orderSuccessfullyCompletedBuyer = new Message("\u0412\u044b \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u043a\u0443\u043f\u0438\u043b\u0438 <donate-item> \u0434\u043b\u044f <customer> \u0437\u0430 <coins-price>, \u0438 \u043f\u043e\u043b\u0443\u0447\u0438\u043b\u0438 <money-offered>$");
        this.orderSuccessfullyCompletedCustomer = new Message("\u0418\u0433\u0440\u043e\u043a <buyer> \u043a\u0443\u043f\u0438\u043b \u0412\u0430\u043c <donate-item>!");
        this.orderInvalid = new Message("<yellow>\u042d\u0442\u043e\u0442 \u0437\u0430\u043a\u0430\u0437 \u0431\u043e\u043b\u044c\u0448\u0435 \u043d\u0435\u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0442\u0435\u043b\u0435\u043d");
        this.orderNotUpdated = new Message("<yellow>\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043e\u0431\u043d\u043e\u0432\u0438\u0442\u044c \u0437\u0430\u043a\u0430\u0437");
        this.orderUpdatedSuccessfully = new Message("\u0417\u0430\u043a\u0430\u0437 \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u043e\u0431\u043d\u043e\u0432\u043b\u0451\u043d");
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    @Generated
    public Message getYouHaveReachedYourOrderLimit() {
        return this.youHaveReachedYourOrderLimit;
    }
    
    @Generated
    public Message getYourOrderHasDestroyedYouGot$MoneyOffered() {
        return this.yourOrderHasDestroyedYouGot$MoneyOffered;
    }
    
    @Generated
    public Message getCantCreateOrder() {
        return this.cantCreateOrder;
    }
    
    @Generated
    public Message getOrderCreatedSuccessfully() {
        return this.orderCreatedSuccessfully;
    }
    
    @Generated
    public Message getNotEnoughCoins() {
        return this.notEnoughCoins;
    }
    
    @Generated
    public Message getNotEnoughMoney() {
        return this.notEnoughMoney;
    }
    
    @Generated
    public Message getOrderSuccessfullyCompletedBuyer() {
        return this.orderSuccessfullyCompletedBuyer;
    }
    
    @Generated
    public Message getOrderSuccessfullyCompletedCustomer() {
        return this.orderSuccessfullyCompletedCustomer;
    }
    
    @Generated
    public Message getOrderInvalid() {
        return this.orderInvalid;
    }
    
    @Generated
    public Message getOrderNotUpdated() {
        return this.orderNotUpdated;
    }
    
    @Generated
    public Message getOrderUpdatedSuccessfully() {
        return this.orderUpdatedSuccessfully;
    }
}
