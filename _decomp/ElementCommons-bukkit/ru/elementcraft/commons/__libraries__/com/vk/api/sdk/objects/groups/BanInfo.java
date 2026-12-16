// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class BanInfo implements Validable
{
    @SerializedName("admin_id")
    private Integer adminId;
    @SerializedName("comment")
    private String comment;
    @SerializedName("comment_visible")
    private Boolean commentVisible;
    @SerializedName("date")
    private Integer date;
    @SerializedName("end_date")
    private Integer endDate;
    @SerializedName("is_closed")
    private Boolean isClosed;
    @SerializedName("reason")
    private BanInfoReason reason;
    
    public Integer getAdminId() {
        return this.adminId;
    }
    
    public BanInfo setAdminId(final Integer adminId) {
        this.adminId = adminId;
        return this;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public BanInfo setComment(final String comment) {
        this.comment = comment;
        return this;
    }
    
    public Boolean getCommentVisible() {
        return this.commentVisible;
    }
    
    public BanInfo setCommentVisible(final Boolean commentVisible) {
        this.commentVisible = commentVisible;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public BanInfo setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getEndDate() {
        return this.endDate;
    }
    
    public BanInfo setEndDate(final Integer endDate) {
        this.endDate = endDate;
        return this;
    }
    
    public Boolean getIsClosed() {
        return this.isClosed;
    }
    
    public BanInfo setIsClosed(final Boolean isClosed) {
        this.isClosed = isClosed;
        return this;
    }
    
    public BanInfoReason getReason() {
        return this.reason;
    }
    
    public BanInfo setReason(final BanInfoReason reason) {
        this.reason = reason;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.reason, this.isClosed, this.endDate, this.adminId, this.comment, this.commentVisible);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BanInfo banInfo = (BanInfo)o;
        return Objects.equals(this.date, banInfo.date) && Objects.equals(this.endDate, banInfo.endDate) && Objects.equals(this.reason, banInfo.reason) && Objects.equals(this.adminId, banInfo.adminId) && Objects.equals(this.comment, banInfo.comment) && Objects.equals(this.commentVisible, banInfo.commentVisible) && Objects.equals(this.isClosed, banInfo.isClosed);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("BanInfo{");
        sb.append("date=").append(this.date);
        sb.append(", endDate=").append(this.endDate);
        sb.append(", reason=").append(this.reason);
        sb.append(", adminId=").append(this.adminId);
        sb.append(", comment='").append(this.comment).append("'");
        sb.append(", commentVisible=").append(this.commentVisible);
        sb.append(", isClosed=").append(this.isClosed);
        sb.append('}');
        return sb.toString();
    }
}
