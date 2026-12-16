// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StoryStatsStat implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("state")
    @Required
    private StoryStatsState state;
    
    public Integer getCount() {
        return this.count;
    }
    
    public StoryStatsStat setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public StoryStatsState getState() {
        return this.state;
    }
    
    public StoryStatsStat setState(final StoryStatsState state) {
        this.state = state;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.state);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StoryStatsStat storyStatsStat = (StoryStatsStat)o;
        return Objects.equals(this.count, storyStatsStat.count) && Objects.equals(this.state, storyStatsStat.state);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StoryStatsStat{");
        sb.append("count=").append(this.count);
        sb.append(", state=").append(this.state);
        sb.append('}');
        return sb.toString();
    }
}
