// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notifications;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SendMessageItem implements Validable
{
    @SerializedName("error")
    private SendMessageError error;
    @SerializedName("status")
    private Boolean status;
    @SerializedName("user_id")
    private Long userId;
    
    public SendMessageError getError() {
        return this.error;
    }
    
    public SendMessageItem setError(final SendMessageError error) {
        this.error = error;
        return this;
    }
    
    public Boolean getStatus() {
        return this.status;
    }
    
    public SendMessageItem setStatus(final Boolean status) {
        this.status = status;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public SendMessageItem setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.error, this.userId, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SendMessageItem sendMessageItem = (SendMessageItem)o;
        return Objects.equals(this.userId, sendMessageItem.userId) && Objects.equals(this.error, sendMessageItem.error) && Objects.equals(this.status, sendMessageItem.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SendMessageItem{");
        sb.append("userId=").append(this.userId);
        sb.append(", error=").append(this.error);
        sb.append(", status=").append(this.status);
        sb.append('}');
        return sb.toString();
    }
}
