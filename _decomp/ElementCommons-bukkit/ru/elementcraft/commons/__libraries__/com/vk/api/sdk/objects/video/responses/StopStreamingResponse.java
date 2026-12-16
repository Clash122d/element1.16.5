// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StopStreamingResponse implements Validable
{
    @SerializedName("unique_viewers")
    private Integer uniqueViewers;
    
    public Integer getUniqueViewers() {
        return this.uniqueViewers;
    }
    
    public StopStreamingResponse setUniqueViewers(final Integer uniqueViewers) {
        this.uniqueViewers = uniqueViewers;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.uniqueViewers);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StopStreamingResponse stopStreamingResponse = (StopStreamingResponse)o;
        return Objects.equals(this.uniqueViewers, stopStreamingResponse.uniqueViewers);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StopStreamingResponse{");
        sb.append("uniqueViewers=").append(this.uniqueViewers);
        sb.append('}');
        return sb.toString();
    }
}
