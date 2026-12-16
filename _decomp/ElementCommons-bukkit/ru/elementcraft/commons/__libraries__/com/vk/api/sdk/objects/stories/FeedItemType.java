// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum FeedItemType implements EnumParam<String>
{
    @SerializedName("promo_stories")
    PROMO_STORIES("promo_stories"), 
    @SerializedName("stories")
    STORIES("stories"), 
    @SerializedName("live_active")
    LIVE_ACTIVE("live_active"), 
    @SerializedName("live_finished")
    LIVE_FINISHED("live_finished"), 
    @SerializedName("app_grouped_stories")
    APP_GROUPED_STORIES("app_grouped_stories"), 
    @SerializedName("discover")
    DISCOVER("discover");
    
    private final String value;
    
    private FeedItemType(final String value) {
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
