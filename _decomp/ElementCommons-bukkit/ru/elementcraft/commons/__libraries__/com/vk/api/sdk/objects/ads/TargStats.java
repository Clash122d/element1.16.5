// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TargStats implements Validable
{
    @SerializedName("audience_count")
    @Required
    private Integer audienceCount;
    @SerializedName("recommended_cpc")
    private String recommendedCpc;
    @SerializedName("recommended_cpc_50")
    private String recommendedCpc50;
    @SerializedName("recommended_cpc_70")
    private String recommendedCpc70;
    @SerializedName("recommended_cpc_90")
    private String recommendedCpc90;
    @SerializedName("recommended_cpm")
    private String recommendedCpm;
    @SerializedName("recommended_cpm_50")
    private String recommendedCpm50;
    @SerializedName("recommended_cpm_70")
    private String recommendedCpm70;
    @SerializedName("recommended_cpm_90")
    private String recommendedCpm90;
    @SerializedName("total_alive_audience")
    private Integer totalAliveAudience;
    
    public Integer getAudienceCount() {
        return this.audienceCount;
    }
    
    public TargStats setAudienceCount(final Integer audienceCount) {
        this.audienceCount = audienceCount;
        return this;
    }
    
    public String getRecommendedCpc() {
        return this.recommendedCpc;
    }
    
    public TargStats setRecommendedCpc(final String recommendedCpc) {
        this.recommendedCpc = recommendedCpc;
        return this;
    }
    
    public String getRecommendedCpc50() {
        return this.recommendedCpc50;
    }
    
    public TargStats setRecommendedCpc50(final String recommendedCpc50) {
        this.recommendedCpc50 = recommendedCpc50;
        return this;
    }
    
    public String getRecommendedCpc70() {
        return this.recommendedCpc70;
    }
    
    public TargStats setRecommendedCpc70(final String recommendedCpc70) {
        this.recommendedCpc70 = recommendedCpc70;
        return this;
    }
    
    public String getRecommendedCpc90() {
        return this.recommendedCpc90;
    }
    
    public TargStats setRecommendedCpc90(final String recommendedCpc90) {
        this.recommendedCpc90 = recommendedCpc90;
        return this;
    }
    
    public String getRecommendedCpm() {
        return this.recommendedCpm;
    }
    
    public TargStats setRecommendedCpm(final String recommendedCpm) {
        this.recommendedCpm = recommendedCpm;
        return this;
    }
    
    public String getRecommendedCpm50() {
        return this.recommendedCpm50;
    }
    
    public TargStats setRecommendedCpm50(final String recommendedCpm50) {
        this.recommendedCpm50 = recommendedCpm50;
        return this;
    }
    
    public String getRecommendedCpm70() {
        return this.recommendedCpm70;
    }
    
    public TargStats setRecommendedCpm70(final String recommendedCpm70) {
        this.recommendedCpm70 = recommendedCpm70;
        return this;
    }
    
    public String getRecommendedCpm90() {
        return this.recommendedCpm90;
    }
    
    public TargStats setRecommendedCpm90(final String recommendedCpm90) {
        this.recommendedCpm90 = recommendedCpm90;
        return this;
    }
    
    public Integer getTotalAliveAudience() {
        return this.totalAliveAudience;
    }
    
    public TargStats setTotalAliveAudience(final Integer totalAliveAudience) {
        this.totalAliveAudience = totalAliveAudience;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.totalAliveAudience, this.recommendedCpc90, this.recommendedCpm50, this.recommendedCpc50, this.recommendedCpm, this.recommendedCpc70, this.audienceCount, this.recommendedCpc, this.recommendedCpm70, this.recommendedCpm90);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TargStats targStats = (TargStats)o;
        return Objects.equals(this.recommendedCpc50, targStats.recommendedCpc50) && Objects.equals(this.recommendedCpm70, targStats.recommendedCpm70) && Objects.equals(this.totalAliveAudience, targStats.totalAliveAudience) && Objects.equals(this.recommendedCpm50, targStats.recommendedCpm50) && Objects.equals(this.recommendedCpc, targStats.recommendedCpc) && Objects.equals(this.recommendedCpm90, targStats.recommendedCpm90) && Objects.equals(this.audienceCount, targStats.audienceCount) && Objects.equals(this.recommendedCpm, targStats.recommendedCpm) && Objects.equals(this.recommendedCpc90, targStats.recommendedCpc90) && Objects.equals(this.recommendedCpc70, targStats.recommendedCpc70);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TargStats{");
        sb.append("recommendedCpc50='").append(this.recommendedCpc50).append("'");
        sb.append(", recommendedCpm70='").append(this.recommendedCpm70).append("'");
        sb.append(", totalAliveAudience=").append(this.totalAliveAudience);
        sb.append(", recommendedCpm50='").append(this.recommendedCpm50).append("'");
        sb.append(", recommendedCpc='").append(this.recommendedCpc).append("'");
        sb.append(", recommendedCpm90='").append(this.recommendedCpm90).append("'");
        sb.append(", audienceCount=").append(this.audienceCount);
        sb.append(", recommendedCpm='").append(this.recommendedCpm).append("'");
        sb.append(", recommendedCpc90='").append(this.recommendedCpc90).append("'");
        sb.append(", recommendedCpc70='").append(this.recommendedCpc70).append("'");
        sb.append('}');
        return sb.toString();
    }
}
