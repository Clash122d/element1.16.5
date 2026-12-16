// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupItemsResponse implements Validable
{
    @SerializedName("item_group_id")
    @Required
    private Integer itemGroupId;
    
    public Integer getItemGroupId() {
        return this.itemGroupId;
    }
    
    public GroupItemsResponse setItemGroupId(final Integer itemGroupId) {
        this.itemGroupId = itemGroupId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.itemGroupId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupItemsResponse groupItemsResponse = (GroupItemsResponse)o;
        return Objects.equals(this.itemGroupId, groupItemsResponse.itemGroupId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupItemsResponse{");
        sb.append("itemGroupId=").append(this.itemGroupId);
        sb.append('}');
        return sb.toString();
    }
}
