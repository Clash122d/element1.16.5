// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetIntentUsersIntent implements EnumParam<String>
{
    @SerializedName("confirmed_notification")
    CONFIRMED_NOTIFICATION("confirmed_notification"), 
    @SerializedName("non_promo_newsletter")
    NON_PROMO_NEWSLETTER("non_promo_newsletter"), 
    @SerializedName("promo_newsletter")
    PROMO_NEWSLETTER("promo_newsletter");
    
    private final String value;
    
    private GetIntentUsersIntent(final String value) {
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
