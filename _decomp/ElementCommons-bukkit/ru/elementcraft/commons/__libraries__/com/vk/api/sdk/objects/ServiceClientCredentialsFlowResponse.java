// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class ServiceClientCredentialsFlowResponse
{
    @SerializedName("access_token")
    private String accessToken;
    
    public String getAccessToken() {
        return this.accessToken;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ServiceClientCredentialsFlowResponse that = (ServiceClientCredentialsFlowResponse)o;
        return Objects.equals(this.accessToken, that.accessToken);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.accessToken);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("ServiceClientCredentialsFlowResponse{");
        sb.append("accessToken='").append(this.accessToken).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
