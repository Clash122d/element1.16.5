// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupBanInfo implements Validable
{
    @SerializedName("comment")
    private String comment;
    @SerializedName("end_date")
    private Integer endDate;
    @SerializedName("reason")
    private BanInfoReason reason;
    
    public String getComment() {
        return this.comment;
    }
    
    public GroupBanInfo setComment(final String comment) {
        this.comment = comment;
        return this;
    }
    
    public Integer getEndDate() {
        return this.endDate;
    }
    
    public GroupBanInfo setEndDate(final Integer endDate) {
        this.endDate = endDate;
        return this;
    }
    
    public BanInfoReason getReason() {
        return this.reason;
    }
    
    public GroupBanInfo setReason(final BanInfoReason reason) {
        this.reason = reason;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.reason, this.endDate, this.comment);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupBanInfo groupBanInfo = (GroupBanInfo)o;
        return Objects.equals(this.endDate, groupBanInfo.endDate) && Objects.equals(this.reason, groupBanInfo.reason) && Objects.equals(this.comment, groupBanInfo.comment);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupBanInfo{");
        sb.append("endDate=").append(this.endDate);
        sb.append(", reason=").append(this.reason);
        sb.append(", comment='").append(this.comment).append("'");
        sb.append('}');
        return sb.toString();
    }
}
