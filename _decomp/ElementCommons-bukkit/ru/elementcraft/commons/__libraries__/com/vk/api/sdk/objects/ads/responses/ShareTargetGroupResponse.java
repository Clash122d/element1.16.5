// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ShareTargetGroupResponse implements Validable
{
    @SerializedName("id")
    @Required
    private Integer id;
    
    public Integer getId() {
        return this.id;
    }
    
    public ShareTargetGroupResponse setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ShareTargetGroupResponse shareTargetGroupResponse = (ShareTargetGroupResponse)o;
        return Objects.equals(this.id, shareTargetGroupResponse.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ShareTargetGroupResponse{");
        sb.append("id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
