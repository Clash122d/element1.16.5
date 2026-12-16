// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notifications;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetFilters implements EnumParam<String>
{
    @SerializedName("wall")
    WALL("wall"), 
    @SerializedName("mentions")
    MENTIONS("mentions"), 
    @SerializedName("comments")
    COMMENTS("comments"), 
    @SerializedName("likes")
    LIKES("likes"), 
    @SerializedName("reposted")
    REPOSTED("reposted"), 
    @SerializedName("followers")
    FOLLOWERS("followers"), 
    @SerializedName("friends")
    FRIENDS("friends");
    
    private final String value;
    
    private GetFilters(final String value) {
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
