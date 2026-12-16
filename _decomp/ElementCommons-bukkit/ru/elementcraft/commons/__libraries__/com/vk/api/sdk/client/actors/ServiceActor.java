// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;

public class ServiceActor implements Actor<Integer>
{
    private Integer appId;
    private String clientSecret;
    private String coveredClientSecret;
    private String accessToken;
    private String coveredAccessToken;
    
    public ServiceActor(final Integer appId, final String accessToken) {
        this.accessToken = accessToken;
        this.coveredAccessToken = Utils.coverAccessToken(accessToken);
        this.appId = appId;
    }
    
    public ServiceActor(final Integer appId, final String clientSecret, final String accessToken) {
        this.accessToken = accessToken;
        this.coveredAccessToken = Utils.coverAccessToken(accessToken);
        this.appId = appId;
        this.clientSecret = clientSecret;
        this.coveredClientSecret = Utils.coverAccessToken(clientSecret);
    }
    
    public String getClientSecret() {
        return this.clientSecret;
    }
    
    @Override
    public String getAccessToken() {
        return this.accessToken;
    }
    
    @Override
    public Integer getId() {
        return this.appId;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ServiceActor that = (ServiceActor)o;
        return Objects.equals(this.appId, that.appId) && Objects.equals(this.clientSecret, that.clientSecret) && Objects.equals(this.accessToken, that.accessToken);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.appId, this.clientSecret, this.accessToken);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("ServiceActor{");
        sb.append("appId=").append(this.appId);
        sb.append(", clientSecret='").append(this.coveredClientSecret).append('\'');
        sb.append(", accessToken='").append(this.coveredAccessToken).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
