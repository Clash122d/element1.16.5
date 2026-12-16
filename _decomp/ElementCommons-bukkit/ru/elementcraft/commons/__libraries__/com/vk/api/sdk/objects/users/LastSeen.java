// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LastSeen implements Validable
{
    @SerializedName("platform")
    private Integer platform;
    @SerializedName("time")
    private Integer time;
    
    public Integer getPlatform() {
        return this.platform;
    }
    
    public LastSeen setPlatform(final Integer platform) {
        this.platform = platform;
        return this;
    }
    
    public Integer getTime() {
        return this.time;
    }
    
    public LastSeen setTime(final Integer time) {
        this.time = time;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.time, this.platform);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LastSeen lastSeen = (LastSeen)o;
        return Objects.equals(this.time, lastSeen.time) && Objects.equals(this.platform, lastSeen.platform);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LastSeen{");
        sb.append("time=").append(this.time);
        sb.append(", platform=").append(this.platform);
        sb.append('}');
        return sb.toString();
    }
}
