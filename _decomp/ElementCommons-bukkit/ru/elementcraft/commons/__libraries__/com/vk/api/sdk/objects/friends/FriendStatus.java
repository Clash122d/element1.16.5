// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class FriendStatus implements Validable
{
    @SerializedName("friend_status")
    @Required
    private FriendStatusStatus friendStatus;
    @SerializedName("sign")
    private String sign;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public FriendStatusStatus getFriendStatus() {
        return this.friendStatus;
    }
    
    public FriendStatus setFriendStatus(final FriendStatusStatus friendStatus) {
        this.friendStatus = friendStatus;
        return this;
    }
    
    public String getSign() {
        return this.sign;
    }
    
    public FriendStatus setSign(final String sign) {
        this.sign = sign;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public FriendStatus setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.friendStatus, this.sign, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FriendStatus friendStatus = (FriendStatus)o;
        return Objects.equals(friendStatus, friendStatus.friendStatus) && Objects.equals(this.userId, friendStatus.userId) && Objects.equals(this.sign, friendStatus.sign);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("FriendStatus{");
        sb.append("friendStatus=").append(this.friendStatus);
        sb.append(", userId=").append(this.userId);
        sb.append(", sign='").append(this.sign).append("'");
        sb.append('}');
        return sb.toString();
    }
}
