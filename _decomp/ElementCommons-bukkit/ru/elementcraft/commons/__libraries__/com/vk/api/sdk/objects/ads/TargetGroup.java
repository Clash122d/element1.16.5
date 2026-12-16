// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TargetGroup implements Validable
{
    @SerializedName("api_source")
    private Boolean apiSource;
    @SerializedName("audience_count")
    private Integer audienceCount;
    @SerializedName("domain")
    private String domain;
    @SerializedName("file_source")
    private Boolean fileSource;
    @SerializedName("id")
    private Integer id;
    @SerializedName("is_audience")
    private Boolean isAudience;
    @SerializedName("is_shared")
    private Boolean isShared;
    @SerializedName("last_updated")
    private Integer lastUpdated;
    @SerializedName("lifetime")
    private Integer lifetime;
    @SerializedName("lookalike_source")
    private Boolean lookalikeSource;
    @SerializedName("name")
    private String name;
    @SerializedName("pixel")
    private String pixel;
    @SerializedName("target_pixel_id")
    private Integer targetPixelId;
    @SerializedName("target_pixel_rules")
    private List<TargetGroupTargetPixelRule> targetPixelRules;
    
    public Boolean getApiSource() {
        return this.apiSource;
    }
    
    public TargetGroup setApiSource(final Boolean apiSource) {
        this.apiSource = apiSource;
        return this;
    }
    
    public Integer getAudienceCount() {
        return this.audienceCount;
    }
    
    public TargetGroup setAudienceCount(final Integer audienceCount) {
        this.audienceCount = audienceCount;
        return this;
    }
    
    public String getDomain() {
        return this.domain;
    }
    
    public TargetGroup setDomain(final String domain) {
        this.domain = domain;
        return this;
    }
    
    public Boolean getFileSource() {
        return this.fileSource;
    }
    
    public TargetGroup setFileSource(final Boolean fileSource) {
        this.fileSource = fileSource;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public TargetGroup setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsAudience() {
        return this.isAudience;
    }
    
    public TargetGroup setIsAudience(final Boolean isAudience) {
        this.isAudience = isAudience;
        return this;
    }
    
    public Boolean getIsShared() {
        return this.isShared;
    }
    
    public TargetGroup setIsShared(final Boolean isShared) {
        this.isShared = isShared;
        return this;
    }
    
    public Integer getLastUpdated() {
        return this.lastUpdated;
    }
    
    public TargetGroup setLastUpdated(final Integer lastUpdated) {
        this.lastUpdated = lastUpdated;
        return this;
    }
    
    public Integer getLifetime() {
        return this.lifetime;
    }
    
    public TargetGroup setLifetime(final Integer lifetime) {
        this.lifetime = lifetime;
        return this;
    }
    
    public Boolean getLookalikeSource() {
        return this.lookalikeSource;
    }
    
    public TargetGroup setLookalikeSource(final Boolean lookalikeSource) {
        this.lookalikeSource = lookalikeSource;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public TargetGroup setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getPixel() {
        return this.pixel;
    }
    
    public TargetGroup setPixel(final String pixel) {
        this.pixel = pixel;
        return this;
    }
    
    public Integer getTargetPixelId() {
        return this.targetPixelId;
    }
    
    public TargetGroup setTargetPixelId(final Integer targetPixelId) {
        this.targetPixelId = targetPixelId;
        return this;
    }
    
    public List<TargetGroupTargetPixelRule> getTargetPixelRules() {
        return this.targetPixelRules;
    }
    
    public TargetGroup setTargetPixelRules(final List<TargetGroupTargetPixelRule> targetPixelRules) {
        this.targetPixelRules = targetPixelRules;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.apiSource, this.lifetime, this.fileSource, this.isAudience, this.lastUpdated, this.targetPixelId, this.domain, this.audienceCount, this.name, this.targetPixelRules, this.id, this.lookalikeSource, this.pixel, this.isShared);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TargetGroup targetGroup = (TargetGroup)o;
        return Objects.equals(this.apiSource, targetGroup.apiSource) && Objects.equals(this.lastUpdated, targetGroup.lastUpdated) && Objects.equals(this.targetPixelRules, targetGroup.targetPixelRules) && Objects.equals(this.lifetime, targetGroup.lifetime) && Objects.equals(this.fileSource, targetGroup.fileSource) && Objects.equals(this.targetPixelId, targetGroup.targetPixelId) && Objects.equals(this.isAudience, targetGroup.isAudience) && Objects.equals(this.domain, targetGroup.domain) && Objects.equals(this.isShared, targetGroup.isShared) && Objects.equals(this.lookalikeSource, targetGroup.lookalikeSource) && Objects.equals(this.audienceCount, targetGroup.audienceCount) && Objects.equals(this.name, targetGroup.name) && Objects.equals(this.id, targetGroup.id) && Objects.equals(this.pixel, targetGroup.pixel);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TargetGroup{");
        sb.append("apiSource=").append(this.apiSource);
        sb.append(", lastUpdated=").append(this.lastUpdated);
        sb.append(", targetPixelRules=").append(this.targetPixelRules);
        sb.append(", lifetime=").append(this.lifetime);
        sb.append(", fileSource=").append(this.fileSource);
        sb.append(", targetPixelId=").append(this.targetPixelId);
        sb.append(", isAudience=").append(this.isAudience);
        sb.append(", domain='").append(this.domain).append("'");
        sb.append(", isShared=").append(this.isShared);
        sb.append(", lookalikeSource=").append(this.lookalikeSource);
        sb.append(", audienceCount=").append(this.audienceCount);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", pixel='").append(this.pixel).append("'");
        sb.append('}');
        return sb.toString();
    }
}
