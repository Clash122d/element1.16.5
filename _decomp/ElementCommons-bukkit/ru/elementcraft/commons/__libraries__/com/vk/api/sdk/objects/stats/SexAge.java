// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stats;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SexAge implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("count_subscribers")
    private Integer countSubscribers;
    @SerializedName("reach")
    private Integer reach;
    @SerializedName("reach_subscribers")
    private Integer reachSubscribers;
    @SerializedName("value")
    @Required
    private String value;
    
    public Integer getCount() {
        return this.count;
    }
    
    public SexAge setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Integer getCountSubscribers() {
        return this.countSubscribers;
    }
    
    public SexAge setCountSubscribers(final Integer countSubscribers) {
        this.countSubscribers = countSubscribers;
        return this;
    }
    
    public Integer getReach() {
        return this.reach;
    }
    
    public SexAge setReach(final Integer reach) {
        this.reach = reach;
        return this;
    }
    
    public Integer getReachSubscribers() {
        return this.reachSubscribers;
    }
    
    public SexAge setReachSubscribers(final Integer reachSubscribers) {
        this.reachSubscribers = reachSubscribers;
        return this;
    }
    
    public String getValue() {
        return this.value;
    }
    
    public SexAge setValue(final String value) {
        this.value = value;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.countSubscribers, this.reachSubscribers, this.reach, this.count, this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SexAge sexAge = (SexAge)o;
        return Objects.equals(this.reachSubscribers, sexAge.reachSubscribers) && Objects.equals(this.countSubscribers, sexAge.countSubscribers) && Objects.equals(this.reach, sexAge.reach) && Objects.equals(this.count, sexAge.count) && Objects.equals(this.value, sexAge.value);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SexAge{");
        sb.append("reachSubscribers=").append(this.reachSubscribers);
        sb.append(", countSubscribers=").append(this.countSubscribers);
        sb.append(", reach=").append(this.reach);
        sb.append(", count=").append(this.count);
        sb.append(", value='").append(this.value).append("'");
        sb.append('}');
        return sb.toString();
    }
}
