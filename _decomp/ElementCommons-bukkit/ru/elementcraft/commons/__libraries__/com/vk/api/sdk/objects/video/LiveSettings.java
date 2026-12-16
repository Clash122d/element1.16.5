// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LiveSettings implements Validable
{
    @SerializedName("can_rewind")
    private BoolInt canRewind;
    @SerializedName("is_clips_live")
    private BoolInt isClipsLive;
    @SerializedName("is_endless")
    private BoolInt isEndless;
    @SerializedName("max_duration")
    private Integer maxDuration;
    
    public boolean canRewind() {
        return this.canRewind == BoolInt.YES;
    }
    
    public BoolInt getCanRewind() {
        return this.canRewind;
    }
    
    public boolean isClipsLive() {
        return this.isClipsLive == BoolInt.YES;
    }
    
    public BoolInt getIsClipsLive() {
        return this.isClipsLive;
    }
    
    public boolean isEndless() {
        return this.isEndless == BoolInt.YES;
    }
    
    public BoolInt getIsEndless() {
        return this.isEndless;
    }
    
    public Integer getMaxDuration() {
        return this.maxDuration;
    }
    
    public LiveSettings setMaxDuration(final Integer maxDuration) {
        this.maxDuration = maxDuration;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canRewind, this.isEndless, this.isClipsLive, this.maxDuration);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LiveSettings liveSettings = (LiveSettings)o;
        return Objects.equals(this.isClipsLive, liveSettings.isClipsLive) && Objects.equals(this.isEndless, liveSettings.isEndless) && Objects.equals(this.maxDuration, liveSettings.maxDuration) && Objects.equals(this.canRewind, liveSettings.canRewind);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LiveSettings{");
        sb.append("isClipsLive=").append(this.isClipsLive);
        sb.append(", isEndless=").append(this.isEndless);
        sb.append(", maxDuration=").append(this.maxDuration);
        sb.append(", canRewind=").append(this.canRewind);
        sb.append('}');
        return sb.toString();
    }
}
