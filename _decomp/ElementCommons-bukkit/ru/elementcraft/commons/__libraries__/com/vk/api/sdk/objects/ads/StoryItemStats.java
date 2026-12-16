// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StoryItemStats implements Validable
{
    @SerializedName("follow")
    private StoryItemStatsFollow follow;
    @SerializedName("url_view")
    private StoryItemStatsUrlView urlView;
    
    public StoryItemStatsFollow getFollow() {
        return this.follow;
    }
    
    public StoryItemStats setFollow(final StoryItemStatsFollow follow) {
        this.follow = follow;
        return this;
    }
    
    public StoryItemStatsUrlView getUrlView() {
        return this.urlView;
    }
    
    public StoryItemStats setUrlView(final StoryItemStatsUrlView urlView) {
        this.urlView = urlView;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.urlView, this.follow);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StoryItemStats storyItemStats = (StoryItemStats)o;
        return Objects.equals(this.urlView, storyItemStats.urlView) && Objects.equals(this.follow, storyItemStats.follow);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StoryItemStats{");
        sb.append("urlView=").append(this.urlView);
        sb.append(", follow=").append(this.follow);
        sb.append('}');
        return sb.toString();
    }
}
