// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.auth.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class RestoreResponse implements Validable
{
    @SerializedName("sid")
    private String sid;
    @SerializedName("success")
    private RestoreResponseSuccess success;
    
    public String getSid() {
        return this.sid;
    }
    
    public RestoreResponse setSid(final String sid) {
        this.sid = sid;
        return this;
    }
    
    public RestoreResponseSuccess getSuccess() {
        return this.success;
    }
    
    public RestoreResponse setSuccess(final RestoreResponseSuccess success) {
        this.success = success;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.success, this.sid);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RestoreResponse restoreResponse = (RestoreResponse)o;
        return Objects.equals(this.success, restoreResponse.success) && Objects.equals(this.sid, restoreResponse.sid);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("RestoreResponse{");
        sb.append("success=").append(this.success);
        sb.append(", sid='").append(this.sid).append("'");
        sb.append('}');
        return sb.toString();
    }
}
