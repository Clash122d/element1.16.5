// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UserUnblock implements Validable, CallbackEvent
{
    @SerializedName("admin_id")
    @Required
    private Long adminId;
    @SerializedName("by_end_date")
    @Required
    private Integer byEndDate;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Long getAdminId() {
        return this.adminId;
    }
    
    public UserUnblock setAdminId(final Long adminId) {
        this.adminId = adminId;
        return this;
    }
    
    public Integer getByEndDate() {
        return this.byEndDate;
    }
    
    public UserUnblock setByEndDate(final Integer byEndDate) {
        this.byEndDate = byEndDate;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public UserUnblock setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.byEndDate, this.adminId, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserUnblock userUnblock = (UserUnblock)o;
        return Objects.equals(this.byEndDate, userUnblock.byEndDate) && Objects.equals(this.userId, userUnblock.userId) && Objects.equals(this.adminId, userUnblock.adminId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserUnblock{");
        sb.append("byEndDate=").append(this.byEndDate);
        sb.append(", userId=").append(this.userId);
        sb.append(", adminId=").append(this.adminId);
        sb.append('}');
        return sb.toString();
    }
}
