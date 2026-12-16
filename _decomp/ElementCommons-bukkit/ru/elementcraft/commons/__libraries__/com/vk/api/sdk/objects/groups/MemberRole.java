// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MemberRole implements Validable
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_call_operator")
    private Boolean isCallOperator;
    @SerializedName("permissions")
    private List<MemberRolePermission> permissions;
    @SerializedName("role")
    private MemberRoleStatus role;
    
    public Integer getId() {
        return this.id;
    }
    
    public MemberRole setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsCallOperator() {
        return this.isCallOperator;
    }
    
    public MemberRole setIsCallOperator(final Boolean isCallOperator) {
        this.isCallOperator = isCallOperator;
        return this;
    }
    
    public List<MemberRolePermission> getPermissions() {
        return this.permissions;
    }
    
    public MemberRole setPermissions(final List<MemberRolePermission> permissions) {
        this.permissions = permissions;
        return this;
    }
    
    public MemberRoleStatus getRole() {
        return this.role;
    }
    
    public MemberRole setRole(final MemberRoleStatus role) {
        this.role = role;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.role, this.isCallOperator, this.permissions, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MemberRole memberRole = (MemberRole)o;
        return Objects.equals(this.role, memberRole.role) && Objects.equals(this.isCallOperator, memberRole.isCallOperator) && Objects.equals(this.permissions, memberRole.permissions) && Objects.equals(this.id, memberRole.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MemberRole{");
        sb.append("role=").append(this.role);
        sb.append(", isCallOperator=").append(this.isCallOperator);
        sb.append(", permissions=").append(this.permissions);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
