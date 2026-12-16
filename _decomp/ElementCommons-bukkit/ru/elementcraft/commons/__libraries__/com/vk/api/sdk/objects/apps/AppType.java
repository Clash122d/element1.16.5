// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum AppType implements EnumParam<String>
{
    @SerializedName("app")
    APP("app"), 
    @SerializedName("game")
    GAME("game"), 
    @SerializedName("site")
    SITE("site"), 
    @SerializedName("standalone")
    STANDALONE("standalone"), 
    @SerializedName("vk_app")
    VK_APP("vk_app"), 
    @SerializedName("community_app")
    COMMUNITY_APP("community_app"), 
    @SerializedName("html5_game")
    HTML5_GAME("html5_game"), 
    @SerializedName("mini_app")
    MINI_APP("mini_app");
    
    private final String value;
    
    private AppType(final String value) {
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
