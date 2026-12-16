// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;

public class GroupActor implements Actor<Long>
{
    private Long groupId;
    private String accessToken;
    private String coveredAccessToken;
    
    public GroupActor(final Long groupId, final String accessToken) {
        this.accessToken = accessToken;
        this.groupId = groupId;
        this.coveredAccessToken = Utils.coverAccessToken(accessToken);
    }
    
    @Override
    public String getAccessToken() {
        return this.accessToken;
    }
    
    @Override
    public Long getId() {
        return -this.groupId;
    }
    
    public Long getGroupId() {
        return this.groupId;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupActor that = (GroupActor)o;
        return Objects.equals(this.groupId, that.groupId) && Objects.equals(this.accessToken, that.accessToken);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.groupId, this.accessToken);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("GroupActor{");
        sb.append("groupId=").append(this.groupId);
        sb.append(", accessToken='").append(this.coveredAccessToken).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
