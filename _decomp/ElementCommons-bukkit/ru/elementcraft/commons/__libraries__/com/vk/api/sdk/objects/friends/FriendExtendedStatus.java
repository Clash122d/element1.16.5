// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class FriendExtendedStatus extends FriendStatus implements Validable
{
    @SerializedName("is_request_unread")
    private Boolean isRequestUnread;
    
    public Boolean getIsRequestUnread() {
        return this.isRequestUnread;
    }
    
    public FriendExtendedStatus setIsRequestUnread(final Boolean isRequestUnread) {
        this.isRequestUnread = isRequestUnread;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isRequestUnread);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FriendExtendedStatus friendExtendedStatus = (FriendExtendedStatus)o;
        return Objects.equals(this.isRequestUnread, friendExtendedStatus.isRequestUnread);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("FriendExtendedStatus{");
        sb.append("isRequestUnread=").append(this.isRequestUnread);
        sb.append('}');
        return sb.toString();
    }
}
