// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ReactionCountersResponseItem implements Validable
{
    @SerializedName("cmid")
    @Required
    private Integer cmid;
    @SerializedName("counters")
    @Required
    private List<ReactionCounterResponseItem> counters;
    
    public Integer getCmid() {
        return this.cmid;
    }
    
    public ReactionCountersResponseItem setCmid(final Integer cmid) {
        this.cmid = cmid;
        return this;
    }
    
    public List<ReactionCounterResponseItem> getCounters() {
        return this.counters;
    }
    
    public ReactionCountersResponseItem setCounters(final List<ReactionCounterResponseItem> counters) {
        this.counters = counters;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.counters, this.cmid);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ReactionCountersResponseItem reactionCountersResponseItem = (ReactionCountersResponseItem)o;
        return Objects.equals(this.counters, reactionCountersResponseItem.counters) && Objects.equals(this.cmid, reactionCountersResponseItem.cmid);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ReactionCountersResponseItem{");
        sb.append("counters=").append(this.counters);
        sb.append(", cmid=").append(this.cmid);
        sb.append('}');
        return sb.toString();
    }
}
