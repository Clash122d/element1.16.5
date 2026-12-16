// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetConversationsFilter implements EnumParam<String>
{
    @SerializedName("all")
    ALL("all"), 
    @SerializedName("archive")
    ARCHIVE("archive"), 
    @SerializedName("important")
    IMPORTANT("important"), 
    @SerializedName("sorted_chats")
    SORTED_CHATS("sorted_chats"), 
    @SerializedName("unanswered")
    UNANSWERED("unanswered"), 
    @SerializedName("unread")
    UNREAD("unread");
    
    private final String value;
    
    private GetConversationsFilter(final String value) {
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
