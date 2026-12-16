// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.TokenPermissionSetting;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetTokenPermissionsResponse implements Validable
{
    @SerializedName("mask")
    @Required
    private Integer mask;
    @SerializedName("permissions")
    @Required
    private List<TokenPermissionSetting> permissions;
    
    public Integer getMask() {
        return this.mask;
    }
    
    public GetTokenPermissionsResponse setMask(final Integer mask) {
        this.mask = mask;
        return this;
    }
    
    public List<TokenPermissionSetting> getPermissions() {
        return this.permissions;
    }
    
    public GetTokenPermissionsResponse setPermissions(final List<TokenPermissionSetting> permissions) {
        this.permissions = permissions;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.permissions, this.mask);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetTokenPermissionsResponse getTokenPermissionsResponse = (GetTokenPermissionsResponse)o;
        return Objects.equals(this.permissions, getTokenPermissionsResponse.permissions) && Objects.equals(this.mask, getTokenPermissionsResponse.mask);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetTokenPermissionsResponse{");
        sb.append("permissions=").append(this.permissions);
        sb.append(", mask=").append(this.mask);
        sb.append('}');
        return sb.toString();
    }
}
