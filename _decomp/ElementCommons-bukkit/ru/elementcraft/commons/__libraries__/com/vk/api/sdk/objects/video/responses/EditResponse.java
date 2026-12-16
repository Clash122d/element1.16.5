// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class EditResponse implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("success")
    @Required
    private BoolInt success;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public EditResponse setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public boolean isSuccess() {
        return this.success == BoolInt.YES;
    }
    
    public BoolInt getSuccess() {
        return this.success;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.accessKey, this.success);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EditResponse editResponse = (EditResponse)o;
        return Objects.equals(this.success, editResponse.success) && Objects.equals(this.accessKey, editResponse.accessKey);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("EditResponse{");
        sb.append("success=").append(this.success);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append('}');
        return sb.toString();
    }
}
