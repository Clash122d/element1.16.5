// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.streaming.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetServerUrlResponse implements Validable
{
    @SerializedName("endpoint")
    private String endpoint;
    @SerializedName("key")
    private String key;
    
    public String getEndpoint() {
        return this.endpoint;
    }
    
    public GetServerUrlResponse setEndpoint(final String endpoint) {
        this.endpoint = endpoint;
        return this;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public GetServerUrlResponse setKey(final String key) {
        this.key = key;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.endpoint, this.key);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetServerUrlResponse getServerUrlResponse = (GetServerUrlResponse)o;
        return Objects.equals(this.endpoint, getServerUrlResponse.endpoint) && Objects.equals(this.key, getServerUrlResponse.key);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetServerUrlResponse{");
        sb.append("endpoint='").append(this.endpoint).append("'");
        sb.append(", key='").append(this.key).append("'");
        sb.append('}');
        return sb.toString();
    }
}
