// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetPhotoUploadServerResponse implements Validable
{
    @SerializedName("upload_url")
    @Required
    private String uploadUrl;
    @SerializedName("user_ids")
    @Required
    private List<Integer> userIds;
    
    public String getUploadUrl() {
        return this.uploadUrl;
    }
    
    public GetPhotoUploadServerResponse setUploadUrl(final String uploadUrl) {
        this.uploadUrl = uploadUrl;
        return this;
    }
    
    public List<Integer> getUserIds() {
        return this.userIds;
    }
    
    public GetPhotoUploadServerResponse setUserIds(final List<Integer> userIds) {
        this.userIds = userIds;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.uploadUrl, this.userIds);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetPhotoUploadServerResponse getPhotoUploadServerResponse = (GetPhotoUploadServerResponse)o;
        return Objects.equals(this.userIds, getPhotoUploadServerResponse.userIds) && Objects.equals(this.uploadUrl, getPhotoUploadServerResponse.uploadUrl);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetPhotoUploadServerResponse{");
        sb.append("userIds=").append(this.userIds);
        sb.append(", uploadUrl='").append(this.uploadUrl).append("'");
        sb.append('}');
        return sb.toString();
    }
}
