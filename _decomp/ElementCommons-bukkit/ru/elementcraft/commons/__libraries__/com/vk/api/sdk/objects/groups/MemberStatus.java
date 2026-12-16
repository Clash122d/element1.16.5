// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MemberStatus implements Validable
{
    @SerializedName("member")
    @Required
    private BoolInt member;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public boolean isMember() {
        return this.member == BoolInt.YES;
    }
    
    public BoolInt getMember() {
        return this.member;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public MemberStatus setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.member, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MemberStatus memberStatus = (MemberStatus)o;
        return Objects.equals(this.userId, memberStatus.userId) && Objects.equals(this.member, memberStatus.member);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MemberStatus{");
        sb.append("userId=").append(this.userId);
        sb.append(", member=").append(this.member);
        sb.append('}');
        return sb.toString();
    }
}
