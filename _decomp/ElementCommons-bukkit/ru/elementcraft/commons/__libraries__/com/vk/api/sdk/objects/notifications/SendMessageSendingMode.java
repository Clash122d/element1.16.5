// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notifications;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum SendMessageSendingMode implements EnumParam<String>
{
    @SerializedName("delayed")
    DELAYED("delayed"), 
    @SerializedName("delayed_push")
    DELAYED_PUSH("delayed_push"), 
    @SerializedName("immediately")
    IMMEDIATELY("immediately"), 
    @SerializedName("without_push")
    WITHOUT_PUSH("without_push");
    
    private final String value;
    
    private SendMessageSendingMode(final String value) {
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
