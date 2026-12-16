// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddCompanyGroupsMembersError implements Validable
{
    @SerializedName("group_id")
    @Required
    private Long groupId;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Long getGroupId() {
        return this.groupId;
    }
    
    public AddCompanyGroupsMembersError setGroupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public AddCompanyGroupsMembersError setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.groupId, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AddCompanyGroupsMembersError addCompanyGroupsMembersError = (AddCompanyGroupsMembersError)o;
        return Objects.equals(this.groupId, addCompanyGroupsMembersError.groupId) && Objects.equals(this.userId, addCompanyGroupsMembersError.userId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddCompanyGroupsMembersError{");
        sb.append("groupId=").append(this.groupId);
        sb.append(", userId=").append(this.userId);
        sb.append('}');
        return sb.toString();
    }
}
