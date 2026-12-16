// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CreateLookalikeRequestResponse implements Validable
{
    @SerializedName("request_id")
    private Integer requestId;
    
    public Integer getRequestId() {
        return this.requestId;
    }
    
    public CreateLookalikeRequestResponse setRequestId(final Integer requestId) {
        this.requestId = requestId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.requestId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CreateLookalikeRequestResponse createLookalikeRequestResponse = (CreateLookalikeRequestResponse)o;
        return Objects.equals(this.requestId, createLookalikeRequestResponse.requestId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CreateLookalikeRequestResponse{");
        sb.append("requestId=").append(this.requestId);
        sb.append('}');
        return sb.toString();
    }
}
