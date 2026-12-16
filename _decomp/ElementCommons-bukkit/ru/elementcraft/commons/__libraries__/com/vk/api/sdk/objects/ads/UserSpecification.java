// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UserSpecification implements Validable
{
    @SerializedName("client_ids")
    private List<Integer> clientIds;
    @SerializedName("grant_access_to_all_clients")
    private Boolean grantAccessToAllClients;
    @SerializedName("role")
    @Required
    private AccessRolePublic role;
    @SerializedName("user_id")
    @Required
    private Long userId;
    @SerializedName("view_budget")
    private Boolean viewBudget;
    
    public List<Integer> getClientIds() {
        return this.clientIds;
    }
    
    public UserSpecification setClientIds(final List<Integer> clientIds) {
        this.clientIds = clientIds;
        return this;
    }
    
    public Boolean getGrantAccessToAllClients() {
        return this.grantAccessToAllClients;
    }
    
    public UserSpecification setGrantAccessToAllClients(final Boolean grantAccessToAllClients) {
        this.grantAccessToAllClients = grantAccessToAllClients;
        return this;
    }
    
    public AccessRolePublic getRole() {
        return this.role;
    }
    
    public UserSpecification setRole(final AccessRolePublic role) {
        this.role = role;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public UserSpecification setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    public Boolean getViewBudget() {
        return this.viewBudget;
    }
    
    public UserSpecification setViewBudget(final Boolean viewBudget) {
        this.viewBudget = viewBudget;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.grantAccessToAllClients, this.role, this.clientIds, this.userId, this.viewBudget);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserSpecification userSpecification = (UserSpecification)o;
        return Objects.equals(this.grantAccessToAllClients, userSpecification.grantAccessToAllClients) && Objects.equals(this.role, userSpecification.role) && Objects.equals(this.userId, userSpecification.userId) && Objects.equals(this.clientIds, userSpecification.clientIds) && Objects.equals(this.viewBudget, userSpecification.viewBudget);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserSpecification{");
        sb.append("grantAccessToAllClients=").append(this.grantAccessToAllClients);
        sb.append(", role=").append(this.role);
        sb.append(", userId=").append(this.userId);
        sb.append(", clientIds=").append(this.clientIds);
        sb.append(", viewBudget=").append(this.viewBudget);
        sb.append('}');
        return sb.toString();
    }
}
