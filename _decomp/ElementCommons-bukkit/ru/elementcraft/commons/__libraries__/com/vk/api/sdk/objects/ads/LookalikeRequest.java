// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LookalikeRequest implements Validable
{
    @SerializedName("audience_count")
    private Integer audienceCount;
    @SerializedName("create_time")
    @Required
    private Integer createTime;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("save_audience_levels")
    private List<LookalikeRequestSaveAudienceLevel> saveAudienceLevels;
    @SerializedName("scheduled_delete_time")
    private Integer scheduledDeleteTime;
    @SerializedName("source_name")
    private String sourceName;
    @SerializedName("source_retargeting_group_id")
    private Integer sourceRetargetingGroupId;
    @SerializedName("source_type")
    @Required
    private LookalikeRequestSourceType sourceType;
    @SerializedName("status")
    @Required
    private LookalikeRequestStatus status;
    @SerializedName("update_time")
    @Required
    private Integer updateTime;
    
    public Integer getAudienceCount() {
        return this.audienceCount;
    }
    
    public LookalikeRequest setAudienceCount(final Integer audienceCount) {
        this.audienceCount = audienceCount;
        return this;
    }
    
    public Integer getCreateTime() {
        return this.createTime;
    }
    
    public LookalikeRequest setCreateTime(final Integer createTime) {
        this.createTime = createTime;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public LookalikeRequest setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public List<LookalikeRequestSaveAudienceLevel> getSaveAudienceLevels() {
        return this.saveAudienceLevels;
    }
    
    public LookalikeRequest setSaveAudienceLevels(final List<LookalikeRequestSaveAudienceLevel> saveAudienceLevels) {
        this.saveAudienceLevels = saveAudienceLevels;
        return this;
    }
    
    public Integer getScheduledDeleteTime() {
        return this.scheduledDeleteTime;
    }
    
    public LookalikeRequest setScheduledDeleteTime(final Integer scheduledDeleteTime) {
        this.scheduledDeleteTime = scheduledDeleteTime;
        return this;
    }
    
    public String getSourceName() {
        return this.sourceName;
    }
    
    public LookalikeRequest setSourceName(final String sourceName) {
        this.sourceName = sourceName;
        return this;
    }
    
    public Integer getSourceRetargetingGroupId() {
        return this.sourceRetargetingGroupId;
    }
    
    public LookalikeRequest setSourceRetargetingGroupId(final Integer sourceRetargetingGroupId) {
        this.sourceRetargetingGroupId = sourceRetargetingGroupId;
        return this;
    }
    
    public LookalikeRequestSourceType getSourceType() {
        return this.sourceType;
    }
    
    public LookalikeRequest setSourceType(final LookalikeRequestSourceType sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    
    public LookalikeRequestStatus getStatus() {
        return this.status;
    }
    
    public LookalikeRequest setStatus(final LookalikeRequestStatus status) {
        this.status = status;
        return this;
    }
    
    public Integer getUpdateTime() {
        return this.updateTime;
    }
    
    public LookalikeRequest setUpdateTime(final Integer updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.scheduledDeleteTime, this.createTime, this.sourceType, this.sourceRetargetingGroupId, this.saveAudienceLevels, this.audienceCount, this.updateTime, this.id, this.sourceName, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LookalikeRequest lookalikeRequest = (LookalikeRequest)o;
        return Objects.equals(this.saveAudienceLevels, lookalikeRequest.saveAudienceLevels) && Objects.equals(this.updateTime, lookalikeRequest.updateTime) && Objects.equals(this.createTime, lookalikeRequest.createTime) && Objects.equals(this.audienceCount, lookalikeRequest.audienceCount) && Objects.equals(this.scheduledDeleteTime, lookalikeRequest.scheduledDeleteTime) && Objects.equals(this.sourceType, lookalikeRequest.sourceType) && Objects.equals(this.id, lookalikeRequest.id) && Objects.equals(this.sourceRetargetingGroupId, lookalikeRequest.sourceRetargetingGroupId) && Objects.equals(this.sourceName, lookalikeRequest.sourceName) && Objects.equals(this.status, lookalikeRequest.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LookalikeRequest{");
        sb.append("saveAudienceLevels=").append(this.saveAudienceLevels);
        sb.append(", updateTime=").append(this.updateTime);
        sb.append(", createTime=").append(this.createTime);
        sb.append(", audienceCount=").append(this.audienceCount);
        sb.append(", scheduledDeleteTime=").append(this.scheduledDeleteTime);
        sb.append(", sourceType='").append(this.sourceType).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", sourceRetargetingGroupId=").append(this.sourceRetargetingGroupId);
        sb.append(", sourceName='").append(this.sourceName).append("'");
        sb.append(", status='").append(this.status).append("'");
        sb.append('}');
        return sb.toString();
    }
}
