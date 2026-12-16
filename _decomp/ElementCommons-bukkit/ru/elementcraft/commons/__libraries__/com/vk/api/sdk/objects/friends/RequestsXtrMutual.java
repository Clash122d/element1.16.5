// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;

public class RequestsXtrMutual extends UserFull implements Validable
{
    @SerializedName("from")
    private String from;
    @SerializedName("message")
    private String message;
    @SerializedName("timestamp")
    private Integer timestamp;
    @SerializedName("track_code")
    private String trackCode;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public String getFrom() {
        return this.from;
    }
    
    public RequestsXtrMutual setFrom(final String from) {
        this.from = from;
        return this;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public RequestsXtrMutual setMessage(final String message) {
        this.message = message;
        return this;
    }
    
    public Integer getTimestamp() {
        return this.timestamp;
    }
    
    public RequestsXtrMutual setTimestamp(final Integer timestamp) {
        this.timestamp = timestamp;
        return this;
    }
    
    public String getTrackCode() {
        return this.trackCode;
    }
    
    public RequestsXtrMutual setTrackCode(final String trackCode) {
        this.trackCode = trackCode;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public RequestsXtrMutual setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.trackCode, this.from, this.message, this.userId, this.timestamp);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RequestsXtrMutual requestsXtrMutual = (RequestsXtrMutual)o;
        return Objects.equals(this.userId, requestsXtrMutual.userId) && Objects.equals(this.from, requestsXtrMutual.from) && Objects.equals(this.trackCode, requestsXtrMutual.trackCode) && Objects.equals(this.message, requestsXtrMutual.message) && Objects.equals(this.timestamp, requestsXtrMutual.timestamp);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("RequestsXtrMutual{");
        sb.append("userId=").append(this.userId);
        sb.append(", from='").append(this.from).append("'");
        sb.append(", trackCode='").append(this.trackCode).append("'");
        sb.append(", message='").append(this.message).append("'");
        sb.append(", timestamp=").append(this.timestamp);
        sb.append('}');
        return sb.toString();
    }
}
