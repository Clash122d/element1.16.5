// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum CountersFilter implements EnumParam<String>
{
    @SerializedName("app_requests")
    APP_REQUESTS("app_requests"), 
    @SerializedName("events")
    EVENTS("events"), 
    @SerializedName("friends")
    FRIENDS("friends"), 
    @SerializedName("friends_recommendations")
    FRIENDS_RECOMMENDATIONS("friends_recommendations"), 
    @SerializedName("games")
    GAMES("games"), 
    @SerializedName("gifts")
    GIFTS("gifts"), 
    @SerializedName("groups")
    GROUPS("groups"), 
    @SerializedName("messages")
    MESSAGES("messages"), 
    @SerializedName("notes")
    NOTES("notes"), 
    @SerializedName("notifications")
    NOTIFICATIONS("notifications"), 
    @SerializedName("photos")
    PHOTOS("photos"), 
    @SerializedName("faves")
    FAVES("faves"), 
    @SerializedName("memories")
    MEMORIES("memories");
    
    private final String value;
    
    private CountersFilter(final String value) {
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
