// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserXtrType;

public class UserXtrInvitedBy extends UserXtrType implements Validable
{
    @SerializedName("invited_by")
    private Long invitedBy;
    @SerializedName("name")
    private String name;
    
    public Long getInvitedBy() {
        return this.invitedBy;
    }
    
    public UserXtrInvitedBy setInvitedBy(final Long invitedBy) {
        this.invitedBy = invitedBy;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public UserXtrInvitedBy setName(final String name) {
        this.name = name;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.invitedBy, this.name);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserXtrInvitedBy userXtrInvitedBy = (UserXtrInvitedBy)o;
        return Objects.equals(this.name, userXtrInvitedBy.name) && Objects.equals(this.invitedBy, userXtrInvitedBy.invitedBy);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserXtrInvitedBy{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", invitedBy=").append(this.invitedBy);
        sb.append('}');
        return sb.toString();
    }
}
