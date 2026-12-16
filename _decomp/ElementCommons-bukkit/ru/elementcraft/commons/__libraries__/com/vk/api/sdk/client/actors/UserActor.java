// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;

public class UserActor implements Actor<Long>
{
    private Long userId;
    private String accessToken;
    private String coveredAccessToken;
    private String phone;
    private String password;
    
    public UserActor(final Long userId, final String accessToken) {
        this.accessToken = accessToken;
        this.coveredAccessToken = Utils.coverAccessToken(accessToken);
        this.userId = userId;
    }
    
    @Override
    public String getAccessToken() {
        return this.accessToken;
    }
    
    @Override
    public Long getId() {
        return this.userId;
    }
    
    public String getPhone() {
        return this.phone;
    }
    
    public UserActor setPhone(final String phone) {
        this.phone = phone;
        return this;
    }
    
    public UserActor setPassword(final String password) {
        this.password = password;
        return this;
    }
    
    public String getPassword() {
        return this.password;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserActor userActor = (UserActor)o;
        return Objects.equals(this.userId, userActor.userId) && Objects.equals(this.accessToken, userActor.accessToken);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.userId, this.accessToken);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("UserActor{");
        sb.append("userId=").append(this.userId);
        sb.append(", accessToken='").append(this.coveredAccessToken).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
