// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.search;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum HintType implements EnumParam<String>
{
    @SerializedName("group")
    GROUP("group"), 
    @SerializedName("profile")
    PROFILE("profile"), 
    @SerializedName("vk_app")
    VK_APP("vk_app"), 
    @SerializedName("app")
    APP("app"), 
    @SerializedName("html5_game")
    HTML5_GAME("html5_game"), 
    @SerializedName("link")
    LINK("link");
    
    private final String value;
    
    private HintType(final String value) {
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
