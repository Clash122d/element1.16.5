// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum TemplateActionTypeNames implements EnumParam<String>
{
    @SerializedName("text")
    TEXT("text"), 
    @SerializedName("start")
    START("start"), 
    @SerializedName("location")
    LOCATION("location"), 
    @SerializedName("vkpay")
    VKPAY("vkpay"), 
    @SerializedName("open_app")
    OPEN_APP("open_app"), 
    @SerializedName("open_photo")
    OPEN_PHOTO("open_photo"), 
    @SerializedName("open_link")
    OPEN_LINK("open_link"), 
    @SerializedName("callback")
    CALLBACK("callback"), 
    @SerializedName("intent_subscribe")
    INTENT_SUBSCRIBE("intent_subscribe"), 
    @SerializedName("intent_unsubscribe")
    INTENT_UNSUBSCRIBE("intent_unsubscribe"), 
    @SerializedName("open_modal_view")
    OPEN_MODAL_VIEW("open_modal_view");
    
    private final String value;
    
    private TemplateActionTypeNames(final String value) {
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
