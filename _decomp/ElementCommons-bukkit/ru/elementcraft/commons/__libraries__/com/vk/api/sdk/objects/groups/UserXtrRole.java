// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;

public class UserXtrRole extends UserFull implements Validable
{
    @SerializedName("permissions")
    private List<MemberRolePermission> permissions;
    @SerializedName("role")
    private RoleOptions role;
    
    public List<MemberRolePermission> getPermissions() {
        return this.permissions;
    }
    
    public UserXtrRole setPermissions(final List<MemberRolePermission> permissions) {
        this.permissions = permissions;
        return this;
    }
    
    public RoleOptions getRole() {
        return this.role;
    }
    
    public UserXtrRole setRole(final RoleOptions role) {
        this.role = role;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.role, this.permissions);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserXtrRole userXtrRole = (UserXtrRole)o;
        return Objects.equals(this.role, userXtrRole.role) && Objects.equals(this.permissions, userXtrRole.permissions);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserXtrRole{");
        sb.append("role=").append(this.role);
        sb.append(", permissions=").append(this.permissions);
        sb.append('}');
        return sb.toString();
    }
}
