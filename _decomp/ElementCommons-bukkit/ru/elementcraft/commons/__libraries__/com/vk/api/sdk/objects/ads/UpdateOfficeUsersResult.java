// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UpdateOfficeUsersResult implements Validable
{
    @SerializedName("error")
    private Error error;
    @SerializedName("is_success")
    @Required
    private Boolean isSuccess;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Error getError() {
        return this.error;
    }
    
    public UpdateOfficeUsersResult setError(final Error error) {
        this.error = error;
        return this;
    }
    
    public Boolean getIsSuccess() {
        return this.isSuccess;
    }
    
    public UpdateOfficeUsersResult setIsSuccess(final Boolean isSuccess) {
        this.isSuccess = isSuccess;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public UpdateOfficeUsersResult setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.error, this.userId, this.isSuccess);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UpdateOfficeUsersResult updateOfficeUsersResult = (UpdateOfficeUsersResult)o;
        return Objects.equals(this.userId, updateOfficeUsersResult.userId) && Objects.equals(this.error, updateOfficeUsersResult.error) && Objects.equals(this.isSuccess, updateOfficeUsersResult.isSuccess);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UpdateOfficeUsersResult{");
        sb.append("userId=").append(this.userId);
        sb.append(", error=").append(this.error);
        sb.append(", isSuccess=").append(this.isSuccess);
        sb.append('}');
        return sb.toString();
    }
}
