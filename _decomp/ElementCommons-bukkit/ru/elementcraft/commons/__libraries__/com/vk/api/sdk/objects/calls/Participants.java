// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.calls;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Participants implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("list")
    private List<Long> list;
    
    public Integer getCount() {
        return this.count;
    }
    
    public Participants setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<Long> getList() {
        return this.list;
    }
    
    public Participants setList(final List<Long> list) {
        this.list = list;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.list);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Participants participants = (Participants)o;
        return Objects.equals(this.count, participants.count) && Objects.equals(this.list, participants.list);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Participants{");
        sb.append("count=").append(this.count);
        sb.append(", list=").append(this.list);
        sb.append('}');
        return sb.toString();
    }
}
