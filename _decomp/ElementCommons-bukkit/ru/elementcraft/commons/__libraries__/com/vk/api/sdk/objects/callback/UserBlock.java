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

public class UserBlock implements Validable, CallbackEvent
{
    @SerializedName("admin_id")
    @Required
    private Long adminId;
    @SerializedName("comment")
    private String comment;
    @SerializedName("reason")
    @Required
    private Integer reason;
    @SerializedName("unblock_date")
    @Required
    private Integer unblockDate;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Long getAdminId() {
        return this.adminId;
    }
    
    public UserBlock setAdminId(final Long adminId) {
        this.adminId = adminId;
        return this;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public UserBlock setComment(final String comment) {
        this.comment = comment;
        return this;
    }
    
    public Integer getReason() {
        return this.reason;
    }
    
    public UserBlock setReason(final Integer reason) {
        this.reason = reason;
        return this;
    }
    
    public Integer getUnblockDate() {
        return this.unblockDate;
    }
    
    public UserBlock setUnblockDate(final Integer unblockDate) {
        this.unblockDate = unblockDate;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public UserBlock setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.reason, this.adminId, this.comment, this.userId, this.unblockDate);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserBlock userBlock = (UserBlock)o;
        return Objects.equals(this.reason, userBlock.reason) && Objects.equals(this.unblockDate, userBlock.unblockDate) && Objects.equals(this.userId, userBlock.userId) && Objects.equals(this.adminId, userBlock.adminId) && Objects.equals(this.comment, userBlock.comment);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserBlock{");
        sb.append("reason=").append(this.reason);
        sb.append(", unblockDate=").append(this.unblockDate);
        sb.append(", userId=").append(this.userId);
        sb.append(", adminId=").append(this.adminId);
        sb.append(", comment='").append(this.comment).append("'");
        sb.append('}');
        return sb.toString();
    }
}
