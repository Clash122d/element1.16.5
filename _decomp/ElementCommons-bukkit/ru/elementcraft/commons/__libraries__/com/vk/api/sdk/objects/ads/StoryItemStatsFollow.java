// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StoryItemStatsFollow implements Validable
{
    @SerializedName("event_type")
    private String eventType;
    @SerializedName("rhash")
    private String rhash;
    
    public String getEventType() {
        return this.eventType;
    }
    
    public StoryItemStatsFollow setEventType(final String eventType) {
        this.eventType = eventType;
        return this;
    }
    
    public String getRhash() {
        return this.rhash;
    }
    
    public StoryItemStatsFollow setRhash(final String rhash) {
        this.rhash = rhash;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.rhash, this.eventType);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StoryItemStatsFollow storyItemStatsFollow = (StoryItemStatsFollow)o;
        return Objects.equals(this.eventType, storyItemStatsFollow.eventType) && Objects.equals(this.rhash, storyItemStatsFollow.rhash);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StoryItemStatsFollow{");
        sb.append("eventType='").append(this.eventType).append("'");
        sb.append(", rhash='").append(this.rhash).append("'");
        sb.append('}');
        return sb.toString();
    }
}
