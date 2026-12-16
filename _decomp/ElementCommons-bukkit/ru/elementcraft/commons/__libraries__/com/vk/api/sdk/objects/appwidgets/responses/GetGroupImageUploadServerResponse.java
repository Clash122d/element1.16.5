// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetGroupImageUploadServerResponse implements Validable
{
    @SerializedName("upload_url")
    private String uploadUrl;
    
    public String getUploadUrl() {
        return this.uploadUrl;
    }
    
    public GetGroupImageUploadServerResponse setUploadUrl(final String uploadUrl) {
        this.uploadUrl = uploadUrl;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.uploadUrl);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetGroupImageUploadServerResponse getGroupImageUploadServerResponse = (GetGroupImageUploadServerResponse)o;
        return Objects.equals(this.uploadUrl, getGroupImageUploadServerResponse.uploadUrl);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetGroupImageUploadServerResponse{");
        sb.append("uploadUrl='").append(this.uploadUrl).append("'");
        sb.append('}');
        return sb.toString();
    }
}
