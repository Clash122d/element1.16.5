// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CreatedGroupResponse implements Validable
{
    @SerializedName("group_id")
    @Required
    private Long groupId;
    
    public Long getGroupId() {
        return this.groupId;
    }
    
    public CreatedGroupResponse setGroupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.groupId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CreatedGroupResponse createdGroupResponse = (CreatedGroupResponse)o;
        return Objects.equals(this.groupId, createdGroupResponse.groupId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CreatedGroupResponse{");
        sb.append("groupId=").append(this.groupId);
        sb.append('}');
        return sb.toString();
    }
}
