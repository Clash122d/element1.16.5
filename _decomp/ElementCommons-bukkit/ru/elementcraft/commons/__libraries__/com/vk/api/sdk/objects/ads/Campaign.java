// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Campaign implements Validable
{
    @SerializedName("ads_count")
    private Integer adsCount;
    @SerializedName("all_limit")
    @Required
    private String allLimit;
    @SerializedName("create_time")
    private Integer createTime;
    @SerializedName("day_limit")
    @Required
    private String dayLimit;
    @SerializedName("goal_type")
    private Integer goalType;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_cbo_enabled")
    private Boolean isCboEnabled;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("start_time")
    @Required
    private Integer startTime;
    @SerializedName("status")
    @Required
    private CampaignStatus status;
    @SerializedName("stop_time")
    @Required
    private Integer stopTime;
    @SerializedName("type")
    @Required
    private CampaignType type;
    @SerializedName("update_time")
    private Integer updateTime;
    @SerializedName("user_goal_type")
    private Integer userGoalType;
    @SerializedName("views_limit")
    private Integer viewsLimit;
    
    public Integer getAdsCount() {
        return this.adsCount;
    }
    
    public Campaign setAdsCount(final Integer adsCount) {
        this.adsCount = adsCount;
        return this;
    }
    
    public String getAllLimit() {
        return this.allLimit;
    }
    
    public Campaign setAllLimit(final String allLimit) {
        this.allLimit = allLimit;
        return this;
    }
    
    public Integer getCreateTime() {
        return this.createTime;
    }
    
    public Campaign setCreateTime(final Integer createTime) {
        this.createTime = createTime;
        return this;
    }
    
    public String getDayLimit() {
        return this.dayLimit;
    }
    
    public Campaign setDayLimit(final String dayLimit) {
        this.dayLimit = dayLimit;
        return this;
    }
    
    public Integer getGoalType() {
        return this.goalType;
    }
    
    public Campaign setGoalType(final Integer goalType) {
        this.goalType = goalType;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Campaign setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsCboEnabled() {
        return this.isCboEnabled;
    }
    
    public Campaign setIsCboEnabled(final Boolean isCboEnabled) {
        this.isCboEnabled = isCboEnabled;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Campaign setName(final String name) {
        this.name = name;
        return this;
    }
    
    public Integer getStartTime() {
        return this.startTime;
    }
    
    public Campaign setStartTime(final Integer startTime) {
        this.startTime = startTime;
        return this;
    }
    
    public CampaignStatus getStatus() {
        return this.status;
    }
    
    public Campaign setStatus(final CampaignStatus status) {
        this.status = status;
        return this;
    }
    
    public Integer getStopTime() {
        return this.stopTime;
    }
    
    public Campaign setStopTime(final Integer stopTime) {
        this.stopTime = stopTime;
        return this;
    }
    
    public CampaignType getType() {
        return this.type;
    }
    
    public Campaign setType(final CampaignType type) {
        this.type = type;
        return this;
    }
    
    public Integer getUpdateTime() {
        return this.updateTime;
    }
    
    public Campaign setUpdateTime(final Integer updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    
    public Integer getUserGoalType() {
        return this.userGoalType;
    }
    
    public Campaign setUserGoalType(final Integer userGoalType) {
        this.userGoalType = userGoalType;
        return this;
    }
    
    public Integer getViewsLimit() {
        return this.viewsLimit;
    }
    
    public Campaign setViewsLimit(final Integer viewsLimit) {
        this.viewsLimit = viewsLimit;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.goalType, this.allLimit, this.viewsLimit, this.updateTime, this.type, this.dayLimit, this.createTime, this.isCboEnabled, this.name, this.stopTime, this.startTime, this.id, this.adsCount, this.userGoalType, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Campaign campaign = (Campaign)o;
        return Objects.equals(this.goalType, campaign.goalType) && Objects.equals(this.stopTime, campaign.stopTime) && Objects.equals(this.createTime, campaign.createTime) && Objects.equals(this.isCboEnabled, campaign.isCboEnabled) && Objects.equals(this.dayLimit, campaign.dayLimit) && Objects.equals(this.viewsLimit, campaign.viewsLimit) && Objects.equals(this.type, campaign.type) && Objects.equals(this.allLimit, campaign.allLimit) && Objects.equals(this.startTime, campaign.startTime) && Objects.equals(this.updateTime, campaign.updateTime) && Objects.equals(this.adsCount, campaign.adsCount) && Objects.equals(this.name, campaign.name) && Objects.equals(this.id, campaign.id) && Objects.equals(this.userGoalType, campaign.userGoalType) && Objects.equals(this.status, campaign.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Campaign{");
        sb.append("goalType=").append(this.goalType);
        sb.append(", stopTime=").append(this.stopTime);
        sb.append(", createTime=").append(this.createTime);
        sb.append(", isCboEnabled=").append(this.isCboEnabled);
        sb.append(", dayLimit='").append(this.dayLimit).append("'");
        sb.append(", viewsLimit=").append(this.viewsLimit);
        sb.append(", type=").append(this.type);
        sb.append(", allLimit='").append(this.allLimit).append("'");
        sb.append(", startTime=").append(this.startTime);
        sb.append(", updateTime=").append(this.updateTime);
        sb.append(", adsCount=").append(this.adsCount);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", userGoalType=").append(this.userGoalType);
        sb.append(", status=").append(this.status);
        sb.append('}');
        return sb.toString();
    }
}
