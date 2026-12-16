// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ConversationPeerType implements EnumParam<String>
{
    @SerializedName("chat")
    CHAT("chat"), 
    @SerializedName("email")
    EMAIL("email"), 
    @SerializedName("user")
    USER("user"), 
    @SerializedName("group")
    GROUP("group");
    
    private final String value;
    
    private ConversationPeerType(final String value) {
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
