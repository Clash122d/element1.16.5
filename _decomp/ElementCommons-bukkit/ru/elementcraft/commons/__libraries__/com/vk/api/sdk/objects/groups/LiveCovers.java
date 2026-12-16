// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LiveCovers implements Validable
{
    @SerializedName("is_enabled")
    @Required
    private Boolean isEnabled;
    @SerializedName("is_scalable")
    private Boolean isScalable;
    @SerializedName("story_ids")
    private List<String> storyIds;
    
    public Boolean getIsEnabled() {
        return this.isEnabled;
    }
    
    public LiveCovers setIsEnabled(final Boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }
    
    public Boolean getIsScalable() {
        return this.isScalable;
    }
    
    public LiveCovers setIsScalable(final Boolean isScalable) {
        this.isScalable = isScalable;
        return this;
    }
    
    public List<String> getStoryIds() {
        return this.storyIds;
    }
    
    public LiveCovers setStoryIds(final List<String> storyIds) {
        this.storyIds = storyIds;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.storyIds, this.isScalable, this.isEnabled);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LiveCovers liveCovers = (LiveCovers)o;
        return Objects.equals(this.isEnabled, liveCovers.isEnabled) && Objects.equals(this.storyIds, liveCovers.storyIds) && Objects.equals(this.isScalable, liveCovers.isScalable);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LiveCovers{");
        sb.append("isEnabled=").append(this.isEnabled);
        sb.append(", storyIds='").append(this.storyIds).append("'");
        sb.append(", isScalable=").append(this.isScalable);
        sb.append('}');
        return sb.toString();
    }
}
