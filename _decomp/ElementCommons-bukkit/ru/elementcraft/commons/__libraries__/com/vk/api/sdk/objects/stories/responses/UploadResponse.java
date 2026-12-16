// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UploadResponse implements Validable
{
    @SerializedName("upload_result")
    private String uploadResult;
    
    public String getUploadResult() {
        return this.uploadResult;
    }
    
    public UploadResponse setUploadResult(final String uploadResult) {
        this.uploadResult = uploadResult;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.uploadResult);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UploadResponse uploadResponse = (UploadResponse)o;
        return Objects.equals(this.uploadResult, uploadResponse.uploadResult);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UploadResponse{");
        sb.append("uploadResult='").append(this.uploadResult).append("'");
        sb.append('}');
        return sb.toString();
    }
}
