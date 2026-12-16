// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum SendIntent implements EnumParam<String>
{
    @SerializedName("account_update")
    ACCOUNT_UPDATE("account_update"), 
    @SerializedName("bot_ad_invite")
    BOT_AD_INVITE("bot_ad_invite"), 
    @SerializedName("bot_ad_promo")
    BOT_AD_PROMO("bot_ad_promo"), 
    @SerializedName("confirmed_notification")
    CONFIRMED_NOTIFICATION("confirmed_notification"), 
    @SerializedName("customer_support")
    CUSTOMER_SUPPORT("customer_support"), 
    @SerializedName("default")
    DEFAULT("default"), 
    @SerializedName("finance_notification")
    FINANCE_NOTIFICATION("finance_notification"), 
    @SerializedName("game_notification")
    GAME_NOTIFICATION("game_notification"), 
    @SerializedName("moderated_newsletter")
    MODERATED_NEWSLETTER("moderated_newsletter"), 
    @SerializedName("non_promo_newsletter")
    NON_PROMO_NEWSLETTER("non_promo_newsletter"), 
    @SerializedName("promo_newsletter")
    PROMO_NEWSLETTER("promo_newsletter"), 
    @SerializedName("purchase_update")
    PURCHASE_UPDATE("purchase_update");
    
    private final String value;
    
    private SendIntent(final String value) {
        this.value = value;
    }
    
    @Override
    public String getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return this.value.toLowerCase();
    }
}
