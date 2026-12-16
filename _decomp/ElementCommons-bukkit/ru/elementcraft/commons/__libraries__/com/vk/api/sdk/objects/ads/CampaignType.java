// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum CampaignType implements EnumParam<String>
{
    @SerializedName("normal")
    NORMAL("normal"), 
    @SerializedName("vk_apps_managed")
    VK_APPS_MANAGED("vk_apps_managed"), 
    @SerializedName("mobile_apps")
    MOBILE_APPS("mobile_apps"), 
    @SerializedName("promoted_posts")
    PROMOTED_POSTS("promoted_posts"), 
    @SerializedName("adaptive_ads")
    ADAPTIVE_ADS("adaptive_ads"), 
    @SerializedName("stories")
    STORIES("stories");
    
    private final String value;
    
    private CampaignType(final String value) {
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
