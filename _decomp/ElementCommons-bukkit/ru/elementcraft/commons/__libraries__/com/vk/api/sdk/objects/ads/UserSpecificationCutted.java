// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UserSpecificationCutted implements Validable
{
    @SerializedName("client_id")
    private Integer clientId;
    @SerializedName("role")
    @Required
    private AccessRolePublic role;
    @SerializedName("user_id")
    @Required
    private Long userId;
    @SerializedName("view_budget")
    private Boolean viewBudget;
    
    public Integer getClientId() {
        return this.clientId;
    }
    
    public UserSpecificationCutted setClientId(final Integer clientId) {
        this.clientId = clientId;
        return this;
    }
    
    public AccessRolePublic getRole() {
        return this.role;
    }
    
    public UserSpecificationCutted setRole(final AccessRolePublic role) {
        this.role = role;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public UserSpecificationCutted setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    public Boolean getViewBudget() {
        return this.viewBudget;
    }
    
    public UserSpecificationCutted setViewBudget(final Boolean viewBudget) {
        this.viewBudget = viewBudget;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.role, this.clientId, this.userId, this.viewBudget);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserSpecificationCutted userSpecificationCutted = (UserSpecificationCutted)o;
        return Objects.equals(this.role, userSpecificationCutted.role) && Objects.equals(this.userId, userSpecificationCutted.userId) && Objects.equals(this.clientId, userSpecificationCutted.clientId) && Objects.equals(this.viewBudget, userSpecificationCutted.viewBudget);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserSpecificationCutted{");
        sb.append("role=").append(this.role);
        sb.append(", userId=").append(this.userId);
        sb.append(", clientId=").append(this.clientId);
        sb.append(", viewBudget=").append(this.viewBudget);
        sb.append('}');
        return sb.toString();
    }
}
