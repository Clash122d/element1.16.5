// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LookalikeRequestSaveAudienceLevel implements Validable
{
    @SerializedName("audience_count")
    private Integer audienceCount;
    @SerializedName("level")
    private Integer level;
    
    public Integer getAudienceCount() {
        return this.audienceCount;
    }
    
    public LookalikeRequestSaveAudienceLevel setAudienceCount(final Integer audienceCount) {
        this.audienceCount = audienceCount;
        return this;
    }
    
    public Integer getLevel() {
        return this.level;
    }
    
    public LookalikeRequestSaveAudienceLevel setLevel(final Integer level) {
        this.level = level;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.level, this.audienceCount);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LookalikeRequestSaveAudienceLevel lookalikeRequestSaveAudienceLevel = (LookalikeRequestSaveAudienceLevel)o;
        return Objects.equals(this.level, lookalikeRequestSaveAudienceLevel.level) && Objects.equals(this.audienceCount, lookalikeRequestSaveAudienceLevel.audienceCount);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LookalikeRequestSaveAudienceLevel{");
        sb.append("level=").append(this.level);
        sb.append(", audienceCount=").append(this.audienceCount);
        sb.append('}');
        return sb.toString();
    }
}
