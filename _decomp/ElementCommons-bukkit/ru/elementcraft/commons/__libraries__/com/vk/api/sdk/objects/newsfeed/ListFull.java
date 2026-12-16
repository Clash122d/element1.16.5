// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ListFull extends List implements Validable
{
    @SerializedName("no_reposts")
    private BoolInt noReposts;
    @SerializedName("source_ids")
    private java.util.List<Long> sourceIds;
    
    public boolean isNoReposts() {
        return this.noReposts == BoolInt.YES;
    }
    
    public BoolInt getNoReposts() {
        return this.noReposts;
    }
    
    public java.util.List<Long> getSourceIds() {
        return this.sourceIds;
    }
    
    public ListFull setSourceIds(final java.util.List<Long> sourceIds) {
        this.sourceIds = sourceIds;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.sourceIds, this.noReposts);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ListFull listFull = (ListFull)o;
        return Objects.equals(this.sourceIds, listFull.sourceIds) && Objects.equals(this.noReposts, listFull.noReposts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ListFull{");
        sb.append("sourceIds=").append(this.sourceIds);
        sb.append(", noReposts=").append(this.noReposts);
        sb.append('}');
        return sb.toString();
    }
}
