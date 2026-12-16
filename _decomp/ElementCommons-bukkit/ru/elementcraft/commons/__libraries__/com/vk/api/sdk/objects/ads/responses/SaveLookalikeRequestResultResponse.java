// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SaveLookalikeRequestResultResponse implements Validable
{
    @SerializedName("audience_count")
    @Required
    private Integer audienceCount;
    @SerializedName("retargeting_group_id")
    @Required
    private Integer retargetingGroupId;
    
    public Integer getAudienceCount() {
        return this.audienceCount;
    }
    
    public SaveLookalikeRequestResultResponse setAudienceCount(final Integer audienceCount) {
        this.audienceCount = audienceCount;
        return this;
    }
    
    public Integer getRetargetingGroupId() {
        return this.retargetingGroupId;
    }
    
    public SaveLookalikeRequestResultResponse setRetargetingGroupId(final Integer retargetingGroupId) {
        this.retargetingGroupId = retargetingGroupId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.retargetingGroupId, this.audienceCount);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SaveLookalikeRequestResultResponse saveLookalikeRequestResultResponse = (SaveLookalikeRequestResultResponse)o;
        return Objects.equals(this.retargetingGroupId, saveLookalikeRequestResultResponse.retargetingGroupId) && Objects.equals(this.audienceCount, saveLookalikeRequestResultResponse.audienceCount);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SaveLookalikeRequestResultResponse{");
        sb.append("retargetingGroupId=").append(this.retargetingGroupId);
        sb.append(", audienceCount=").append(this.audienceCount);
        sb.append('}');
        return sb.toString();
    }
}
