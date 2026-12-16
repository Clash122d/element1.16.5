// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TargetPixelInfo implements Validable
{
    @SerializedName("category_id")
    @Required
    private Integer categoryId;
    @SerializedName("domain")
    @Required
    private String domain;
    @SerializedName("last_updated")
    @Required
    private Integer lastUpdated;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("pixel")
    @Required
    private String pixel;
    @SerializedName("target_pixel_id")
    @Required
    private Integer targetPixelId;
    
    public Integer getCategoryId() {
        return this.categoryId;
    }
    
    public TargetPixelInfo setCategoryId(final Integer categoryId) {
        this.categoryId = categoryId;
        return this;
    }
    
    public String getDomain() {
        return this.domain;
    }
    
    public TargetPixelInfo setDomain(final String domain) {
        this.domain = domain;
        return this;
    }
    
    public Integer getLastUpdated() {
        return this.lastUpdated;
    }
    
    public TargetPixelInfo setLastUpdated(final Integer lastUpdated) {
        this.lastUpdated = lastUpdated;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public TargetPixelInfo setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getPixel() {
        return this.pixel;
    }
    
    public TargetPixelInfo setPixel(final String pixel) {
        this.pixel = pixel;
        return this;
    }
    
    public Integer getTargetPixelId() {
        return this.targetPixelId;
    }
    
    public TargetPixelInfo setTargetPixelId(final Integer targetPixelId) {
        this.targetPixelId = targetPixelId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.lastUpdated, this.targetPixelId, this.domain, this.name, this.pixel, this.categoryId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TargetPixelInfo targetPixelInfo = (TargetPixelInfo)o;
        return Objects.equals(this.lastUpdated, targetPixelInfo.lastUpdated) && Objects.equals(this.categoryId, targetPixelInfo.categoryId) && Objects.equals(this.domain, targetPixelInfo.domain) && Objects.equals(this.name, targetPixelInfo.name) && Objects.equals(this.targetPixelId, targetPixelInfo.targetPixelId) && Objects.equals(this.pixel, targetPixelInfo.pixel);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TargetPixelInfo{");
        sb.append("lastUpdated=").append(this.lastUpdated);
        sb.append(", categoryId=").append(this.categoryId);
        sb.append(", domain='").append(this.domain).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", targetPixelId=").append(this.targetPixelId);
        sb.append(", pixel='").append(this.pixel).append("'");
        sb.append('}');
        return sb.toString();
    }
}
