// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class IsMemberExtendedResponse implements Validable
{
    @SerializedName("can_invite")
    private BoolInt canInvite;
    @SerializedName("can_recall")
    private BoolInt canRecall;
    @SerializedName("invitation")
    private BoolInt invitation;
    @SerializedName("member")
    @Required
    private BoolInt member;
    @SerializedName("request")
    private BoolInt request;
    
    public boolean canInvite() {
        return this.canInvite == BoolInt.YES;
    }
    
    public BoolInt getCanInvite() {
        return this.canInvite;
    }
    
    public boolean canRecall() {
        return this.canRecall == BoolInt.YES;
    }
    
    public BoolInt getCanRecall() {
        return this.canRecall;
    }
    
    public boolean isInvitation() {
        return this.invitation == BoolInt.YES;
    }
    
    public BoolInt getInvitation() {
        return this.invitation;
    }
    
    public boolean isMember() {
        return this.member == BoolInt.YES;
    }
    
    public BoolInt getMember() {
        return this.member;
    }
    
    public boolean isRequest() {
        return this.request == BoolInt.YES;
    }
    
    public BoolInt getRequest() {
        return this.request;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canRecall, this.request, this.canInvite, this.invitation, this.member);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IsMemberExtendedResponse isMemberExtendedResponse = (IsMemberExtendedResponse)o;
        return Objects.equals(this.canInvite, isMemberExtendedResponse.canInvite) && Objects.equals(this.request, isMemberExtendedResponse.request) && Objects.equals(this.invitation, isMemberExtendedResponse.invitation) && Objects.equals(this.member, isMemberExtendedResponse.member) && Objects.equals(this.canRecall, isMemberExtendedResponse.canRecall);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("IsMemberExtendedResponse{");
        sb.append("canInvite=").append(this.canInvite);
        sb.append(", request=").append(this.request);
        sb.append(", invitation=").append(this.invitation);
        sb.append(", member=").append(this.member);
        sb.append(", canRecall=").append(this.canRecall);
        sb.append('}');
        return sb.toString();
    }
}
