// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum EditAlbumPrivacy implements EnumParam<String>
{
    @SerializedName("0")
    ALL("0"), 
    @SerializedName("1")
    FRIENDS("1"), 
    @SerializedName("2")
    FRIENDS_OF_FRIENDS("2"), 
    @SerializedName("3")
    ONLY_ME("3");
    
    private final String value;
    
    private EditAlbumPrivacy(final String value) {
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
