// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.secure;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SmsNotification implements Validable
{
    @SerializedName("app_id")
    private String appId;
    @SerializedName("date")
    private String date;
    @SerializedName("id")
    private String id;
    @SerializedName("message")
    private String message;
    @SerializedName("user_id")
    private String userId;
    
    public String getAppId() {
        return this.appId;
    }
    
    public SmsNotification setAppId(final String appId) {
        this.appId = appId;
        return this;
    }
    
    public String getDate() {
        return this.date;
    }
    
    public SmsNotification setDate(final String date) {
        this.date = date;
        return this;
    }
    
    public String getId() {
        return this.id;
    }
    
    public SmsNotification setId(final String id) {
        this.id = id;
        return this;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public SmsNotification setMessage(final String message) {
        this.message = message;
        return this;
    }
    
    public String getUserId() {
        return this.userId;
    }
    
    public SmsNotification setUserId(final String userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.appId, this.id, this.message, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SmsNotification smsNotification = (SmsNotification)o;
        return Objects.equals(this.date, smsNotification.date) && Objects.equals(this.userId, smsNotification.userId) && Objects.equals(this.id, smsNotification.id) && Objects.equals(this.message, smsNotification.message) && Objects.equals(this.appId, smsNotification.appId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SmsNotification{");
        sb.append("date='").append(this.date).append("'");
        sb.append(", userId='").append(this.userId).append("'");
        sb.append(", id='").append(this.id).append("'");
        sb.append(", message='").append(this.message).append("'");
        sb.append(", appId='").append(this.appId).append("'");
        sb.append('}');
        return sb.toString();
    }
}
