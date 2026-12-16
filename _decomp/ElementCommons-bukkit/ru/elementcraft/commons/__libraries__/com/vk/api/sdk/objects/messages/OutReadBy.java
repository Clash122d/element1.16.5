// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class OutReadBy implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("member_ids")
    private List<Long> memberIds;
    
    public Integer getCount() {
        return this.count;
    }
    
    public OutReadBy setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<Long> getMemberIds() {
        return this.memberIds;
    }
    
    public OutReadBy setMemberIds(final List<Long> memberIds) {
        this.memberIds = memberIds;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.memberIds);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final OutReadBy outReadBy = (OutReadBy)o;
        return Objects.equals(this.memberIds, outReadBy.memberIds) && Objects.equals(this.count, outReadBy.count);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("OutReadBy{");
        sb.append("memberIds=").append(this.memberIds);
        sb.append(", count=").append(this.count);
        sb.append('}');
        return sb.toString();
    }
}
