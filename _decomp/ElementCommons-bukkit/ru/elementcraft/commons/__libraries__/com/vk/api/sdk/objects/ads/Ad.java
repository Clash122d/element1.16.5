// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Ad implements Validable
{
    @SerializedName("ad_format")
    @Required
    private Integer adFormat;
    @SerializedName("ad_platform")
    @Required
    private JsonPrimitive adPlatform;
    @SerializedName("ad_platform_no_ad_network")
    private Integer adPlatformNoAdNetwork;
    @SerializedName("ad_platform_no_wall")
    private Integer adPlatformNoWall;
    @SerializedName("age_restriction")
    private Integer ageRestriction;
    @SerializedName("all_limit")
    @Required
    private String allLimit;
    @SerializedName("approved")
    @Required
    private AdApproved approved;
    @SerializedName("autobidding")
    private BoolInt autobidding;
    @SerializedName("autobidding_max_cost")
    private String autobiddingMaxCost;
    @SerializedName("campaign_id")
    @Required
    private Integer campaignId;
    @SerializedName("category1_id")
    private Integer category1Id;
    @SerializedName("category2_id")
    private Integer category2Id;
    @SerializedName("conversion_event_id")
    private Integer conversionEventId;
    @SerializedName("conversion_pixel_id")
    private Integer conversionPixelId;
    @SerializedName("cost_type")
    @Required
    private AdCostType costType;
    @SerializedName("cpa")
    private String cpa;
    @SerializedName("cpc")
    private String cpc;
    @SerializedName("cpm")
    private String cpm;
    @SerializedName("create_time")
    private Integer createTime;
    @SerializedName("day_limit")
    private String dayLimit;
    @SerializedName("disclaimer_finance")
    private Integer disclaimerFinance;
    @SerializedName("disclaimer_finance_license_no")
    private String disclaimerFinanceLicenseNo;
    @SerializedName("disclaimer_finance_name")
    private String disclaimerFinanceName;
    @SerializedName("disclaimer_medical")
    private BoolInt disclaimerMedical;
    @SerializedName("disclaimer_specialist")
    private BoolInt disclaimerSpecialist;
    @SerializedName("disclaimer_supplements")
    private BoolInt disclaimerSupplements;
    @SerializedName("events_retargeting_groups")
    private List<EventsRetargetingGroup> eventsRetargetingGroups;
    @SerializedName("goal_type")
    private Integer goalType;
    @SerializedName("has_campaign_budget_optimization")
    private Boolean hasCampaignBudgetOptimization;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("impressions_limit")
    private Integer impressionsLimit;
    @SerializedName("impressions_limit_period")
    private Integer impressionsLimitPeriod;
    @SerializedName("impressions_limited")
    private BoolInt impressionsLimited;
    @SerializedName("is_promo")
    private Boolean isPromo;
    @SerializedName("link_id")
    private Integer linkId;
    @SerializedName("link_owner_id")
    private Long linkOwnerId;
    @SerializedName("link_type")
    private Integer linkType;
    @SerializedName("link_url")
    private String linkUrl;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("ocpm")
    private String ocpm;
    @SerializedName("publisher_platforms")
    private String publisherPlatforms;
    @SerializedName("publisher_platforms_auto")
    private BoolInt publisherPlatformsAuto;
    @SerializedName("start_time")
    private Integer startTime;
    @SerializedName("status")
    @Required
    private AdStatus status;
    @SerializedName("stop_time")
    private Integer stopTime;
    @SerializedName("suggested_criteria")
    private Integer suggestedCriteria;
    @SerializedName("update_time")
    private Integer updateTime;
    @SerializedName("user_goal_type")
    private Integer userGoalType;
    @SerializedName("video")
    private BoolInt video;
    @SerializedName("weekly_schedule_hours")
    private List<String> weeklyScheduleHours;
    @SerializedName("weekly_schedule_use_holidays")
    private Integer weeklyScheduleUseHolidays;
    
    public Integer getAdFormat() {
        return this.adFormat;
    }
    
    public Ad setAdFormat(final Integer adFormat) {
        this.adFormat = adFormat;
        return this;
    }
    
    public JsonPrimitive getAdPlatform() {
        return this.adPlatform;
    }
    
    public Ad setAdPlatform(final JsonPrimitive adPlatform) {
        this.adPlatform = adPlatform;
        return this;
    }
    
    public Integer getAdPlatformNoAdNetwork() {
        return this.adPlatformNoAdNetwork;
    }
    
    public Ad setAdPlatformNoAdNetwork(final Integer adPlatformNoAdNetwork) {
        this.adPlatformNoAdNetwork = adPlatformNoAdNetwork;
        return this;
    }
    
    public Integer getAdPlatformNoWall() {
        return this.adPlatformNoWall;
    }
    
    public Ad setAdPlatformNoWall(final Integer adPlatformNoWall) {
        this.adPlatformNoWall = adPlatformNoWall;
        return this;
    }
    
    public Integer getAgeRestriction() {
        return this.ageRestriction;
    }
    
    public Ad setAgeRestriction(final Integer ageRestriction) {
        this.ageRestriction = ageRestriction;
        return this;
    }
    
    public String getAllLimit() {
        return this.allLimit;
    }
    
    public Ad setAllLimit(final String allLimit) {
        this.allLimit = allLimit;
        return this;
    }
    
    public AdApproved getApproved() {
        return this.approved;
    }
    
    public Ad setApproved(final AdApproved approved) {
        this.approved = approved;
        return this;
    }
    
    public boolean isAutobidding() {
        return this.autobidding == BoolInt.YES;
    }
    
    public BoolInt getAutobidding() {
        return this.autobidding;
    }
    
    public String getAutobiddingMaxCost() {
        return this.autobiddingMaxCost;
    }
    
    public Ad setAutobiddingMaxCost(final String autobiddingMaxCost) {
        this.autobiddingMaxCost = autobiddingMaxCost;
        return this;
    }
    
    public Integer getCampaignId() {
        return this.campaignId;
    }
    
    public Ad setCampaignId(final Integer campaignId) {
        this.campaignId = campaignId;
        return this;
    }
    
    public Integer getCategory1Id() {
        return this.category1Id;
    }
    
    public Ad setCategory1Id(final Integer category1Id) {
        this.category1Id = category1Id;
        return this;
    }
    
    public Integer getCategory2Id() {
        return this.category2Id;
    }
    
    public Ad setCategory2Id(final Integer category2Id) {
        this.category2Id = category2Id;
        return this;
    }
    
    public Integer getConversionEventId() {
        return this.conversionEventId;
    }
    
    public Ad setConversionEventId(final Integer conversionEventId) {
        this.conversionEventId = conversionEventId;
        return this;
    }
    
    public Integer getConversionPixelId() {
        return this.conversionPixelId;
    }
    
    public Ad setConversionPixelId(final Integer conversionPixelId) {
        this.conversionPixelId = conversionPixelId;
        return this;
    }
    
    public AdCostType getCostType() {
        return this.costType;
    }
    
    public Ad setCostType(final AdCostType costType) {
        this.costType = costType;
        return this;
    }
    
    public String getCpa() {
        return this.cpa;
    }
    
    public Ad setCpa(final String cpa) {
        this.cpa = cpa;
        return this;
    }
    
    public String getCpc() {
        return this.cpc;
    }
    
    public Ad setCpc(final String cpc) {
        this.cpc = cpc;
        return this;
    }
    
    public String getCpm() {
        return this.cpm;
    }
    
    public Ad setCpm(final String cpm) {
        this.cpm = cpm;
        return this;
    }
    
    public Integer getCreateTime() {
        return this.createTime;
    }
    
    public Ad setCreateTime(final Integer createTime) {
        this.createTime = createTime;
        return this;
    }
    
    public String getDayLimit() {
        return this.dayLimit;
    }
    
    public Ad setDayLimit(final String dayLimit) {
        this.dayLimit = dayLimit;
        return this;
    }
    
    public Integer getDisclaimerFinance() {
        return this.disclaimerFinance;
    }
    
    public Ad setDisclaimerFinance(final Integer disclaimerFinance) {
        this.disclaimerFinance = disclaimerFinance;
        return this;
    }
    
    public String getDisclaimerFinanceLicenseNo() {
        return this.disclaimerFinanceLicenseNo;
    }
    
    public Ad setDisclaimerFinanceLicenseNo(final String disclaimerFinanceLicenseNo) {
        this.disclaimerFinanceLicenseNo = disclaimerFinanceLicenseNo;
        return this;
    }
    
    public String getDisclaimerFinanceName() {
        return this.disclaimerFinanceName;
    }
    
    public Ad setDisclaimerFinanceName(final String disclaimerFinanceName) {
        this.disclaimerFinanceName = disclaimerFinanceName;
        return this;
    }
    
    public boolean isDisclaimerMedical() {
        return this.disclaimerMedical == BoolInt.YES;
    }
    
    public BoolInt getDisclaimerMedical() {
        return this.disclaimerMedical;
    }
    
    public boolean isDisclaimerSpecialist() {
        return this.disclaimerSpecialist == BoolInt.YES;
    }
    
    public BoolInt getDisclaimerSpecialist() {
        return this.disclaimerSpecialist;
    }
    
    public boolean isDisclaimerSupplements() {
        return this.disclaimerSupplements == BoolInt.YES;
    }
    
    public BoolInt getDisclaimerSupplements() {
        return this.disclaimerSupplements;
    }
    
    public List<EventsRetargetingGroup> getEventsRetargetingGroups() {
        return this.eventsRetargetingGroups;
    }
    
    public Ad setEventsRetargetingGroups(final List<EventsRetargetingGroup> eventsRetargetingGroups) {
        this.eventsRetargetingGroups = eventsRetargetingGroups;
        return this;
    }
    
    public Integer getGoalType() {
        return this.goalType;
    }
    
    public Ad setGoalType(final Integer goalType) {
        this.goalType = goalType;
        return this;
    }
    
    public Boolean getHasCampaignBudgetOptimization() {
        return this.hasCampaignBudgetOptimization;
    }
    
    public Ad setHasCampaignBudgetOptimization(final Boolean hasCampaignBudgetOptimization) {
        this.hasCampaignBudgetOptimization = hasCampaignBudgetOptimization;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Ad setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Integer getImpressionsLimit() {
        return this.impressionsLimit;
    }
    
    public Ad setImpressionsLimit(final Integer impressionsLimit) {
        this.impressionsLimit = impressionsLimit;
        return this;
    }
    
    public Integer getImpressionsLimitPeriod() {
        return this.impressionsLimitPeriod;
    }
    
    public Ad setImpressionsLimitPeriod(final Integer impressionsLimitPeriod) {
        this.impressionsLimitPeriod = impressionsLimitPeriod;
        return this;
    }
    
    public boolean isImpressionsLimited() {
        return this.impressionsLimited == BoolInt.YES;
    }
    
    public BoolInt getImpressionsLimited() {
        return this.impressionsLimited;
    }
    
    public Boolean getIsPromo() {
        return this.isPromo;
    }
    
    public Ad setIsPromo(final Boolean isPromo) {
        this.isPromo = isPromo;
        return this;
    }
    
    public Integer getLinkId() {
        return this.linkId;
    }
    
    public Ad setLinkId(final Integer linkId) {
        this.linkId = linkId;
        return this;
    }
    
    public Long getLinkOwnerId() {
        return this.linkOwnerId;
    }
    
    public Ad setLinkOwnerId(final Long linkOwnerId) {
        this.linkOwnerId = linkOwnerId;
        return this;
    }
    
    public Integer getLinkType() {
        return this.linkType;
    }
    
    public Ad setLinkType(final Integer linkType) {
        this.linkType = linkType;
        return this;
    }
    
    public String getLinkUrl() {
        return this.linkUrl;
    }
    
    public Ad setLinkUrl(final String linkUrl) {
        this.linkUrl = linkUrl;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Ad setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getOcpm() {
        return this.ocpm;
    }
    
    public Ad setOcpm(final String ocpm) {
        this.ocpm = ocpm;
        return this;
    }
    
    public String getPublisherPlatforms() {
        return this.publisherPlatforms;
    }
    
    public Ad setPublisherPlatforms(final String publisherPlatforms) {
        this.publisherPlatforms = publisherPlatforms;
        return this;
    }
    
    public boolean isPublisherPlatformsAuto() {
        return this.publisherPlatformsAuto == BoolInt.YES;
    }
    
    public BoolInt getPublisherPlatformsAuto() {
        return this.publisherPlatformsAuto;
    }
    
    public Integer getStartTime() {
        return this.startTime;
    }
    
    public Ad setStartTime(final Integer startTime) {
        this.startTime = startTime;
        return this;
    }
    
    public AdStatus getStatus() {
        return this.status;
    }
    
    public Ad setStatus(final AdStatus status) {
        this.status = status;
        return this;
    }
    
    public Integer getStopTime() {
        return this.stopTime;
    }
    
    public Ad setStopTime(final Integer stopTime) {
        this.stopTime = stopTime;
        return this;
    }
    
    public Integer getSuggestedCriteria() {
        return this.suggestedCriteria;
    }
    
    public Ad setSuggestedCriteria(final Integer suggestedCriteria) {
        this.suggestedCriteria = suggestedCriteria;
        return this;
    }
    
    public Integer getUpdateTime() {
        return this.updateTime;
    }
    
    public Ad setUpdateTime(final Integer updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    
    public Integer getUserGoalType() {
        return this.userGoalType;
    }
    
    public Ad setUserGoalType(final Integer userGoalType) {
        this.userGoalType = userGoalType;
        return this;
    }
    
    public boolean isVideo() {
        return this.video == BoolInt.YES;
    }
    
    public BoolInt getVideo() {
        return this.video;
    }
    
    public List<String> getWeeklyScheduleHours() {
        return this.weeklyScheduleHours;
    }
    
    public Ad setWeeklyScheduleHours(final List<String> weeklyScheduleHours) {
        this.weeklyScheduleHours = weeklyScheduleHours;
        return this;
    }
    
    public Integer getWeeklyScheduleUseHolidays() {
        return this.weeklyScheduleUseHolidays;
    }
    
    public Ad setWeeklyScheduleUseHolidays(final Integer weeklyScheduleUseHolidays) {
        this.weeklyScheduleUseHolidays = weeklyScheduleUseHolidays;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.allLimit, this.category2Id, this.adPlatform, this.approved, this.cpa, this.eventsRetargetingGroups, this.costType, this.cpc, this.linkUrl, this.disclaimerFinanceLicenseNo, this.id, this.adPlatformNoWall, this.impressionsLimitPeriod, this.userGoalType, this.cpm, this.suggestedCriteria, this.campaignId, this.disclaimerSpecialist, this.disclaimerSupplements, this.linkOwnerId, this.autobidding, this.name, this.conversionPixelId, this.publisherPlatformsAuto, this.status, this.adPlatformNoAdNetwork, this.hasCampaignBudgetOptimization, this.disclaimerMedical, this.category1Id, this.weeklyScheduleHours, this.video, this.isPromo, this.startTime, this.stopTime, this.disclaimerFinanceName, this.autobiddingMaxCost, this.impressionsLimit, this.goalType, this.weeklyScheduleUseHolidays, this.ocpm, this.publisherPlatforms, this.updateTime, this.conversionEventId, this.disclaimerFinance, this.linkId, this.dayLimit, this.createTime, this.impressionsLimited, this.ageRestriction, this.linkType, this.adFormat);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Ad ad = (Ad)o;
        return Objects.equals(this.costType, ad.costType) && Objects.equals(this.linkId, ad.linkId) && Objects.equals(this.approved, ad.approved) && Objects.equals(this.cpa, ad.cpa) && Objects.equals(this.disclaimerFinance, ad.disclaimerFinance) && Objects.equals(this.cpc, ad.cpc) && Objects.equals(this.publisherPlatformsAuto, ad.publisherPlatformsAuto) && Objects.equals(this.linkUrl, ad.linkUrl) && Objects.equals(this.id, ad.id) && Objects.equals(this.publisherPlatforms, ad.publisherPlatforms) && Objects.equals(this.campaignId, ad.campaignId) && Objects.equals(this.category2Id, ad.category2Id) && Objects.equals(this.adFormat, ad.adFormat) && Objects.equals(this.cpm, ad.cpm) && Objects.equals(this.createTime, ad.createTime) && Objects.equals(this.hasCampaignBudgetOptimization, ad.hasCampaignBudgetOptimization) && Objects.equals(this.adPlatformNoAdNetwork, ad.adPlatformNoAdNetwork) && Objects.equals(this.disclaimerFinanceLicenseNo, ad.disclaimerFinanceLicenseNo) && Objects.equals(this.autobidding, ad.autobidding) && Objects.equals(this.category1Id, ad.category1Id) && Objects.equals(this.startTime, ad.startTime) && Objects.equals(this.impressionsLimit, ad.impressionsLimit) && Objects.equals(this.name, ad.name) && Objects.equals(this.status, ad.status) && Objects.equals(this.goalType, ad.goalType) && Objects.equals(this.autobiddingMaxCost, ad.autobiddingMaxCost) && Objects.equals(this.stopTime, ad.stopTime) && Objects.equals(this.dayLimit, ad.dayLimit) && Objects.equals(this.video, ad.video) && Objects.equals(this.weeklyScheduleUseHolidays, ad.weeklyScheduleUseHolidays) && Objects.equals(this.allLimit, ad.allLimit) && Objects.equals(this.impressionsLimited, ad.impressionsLimited) && Objects.equals(this.weeklyScheduleHours, ad.weeklyScheduleHours) && Objects.equals(this.updateTime, ad.updateTime) && Objects.equals(this.suggestedCriteria, ad.suggestedCriteria) && Objects.equals(this.adPlatformNoWall, ad.adPlatformNoWall) && Objects.equals(this.disclaimerSupplements, ad.disclaimerSupplements) && Objects.equals(this.ocpm, ad.ocpm) && Objects.equals(this.impressionsLimitPeriod, ad.impressionsLimitPeriod) && Objects.equals(this.linkOwnerId, ad.linkOwnerId) && Objects.equals(this.linkType, ad.linkType) && Objects.equals(this.conversionEventId, ad.conversionEventId) && Objects.equals(this.disclaimerSpecialist, ad.disclaimerSpecialist) && Objects.equals(this.adPlatform, ad.adPlatform) && Objects.equals(this.disclaimerFinanceName, ad.disclaimerFinanceName) && Objects.equals(this.eventsRetargetingGroups, ad.eventsRetargetingGroups) && Objects.equals(this.ageRestriction, ad.ageRestriction) && Objects.equals(this.isPromo, ad.isPromo) && Objects.equals(this.userGoalType, ad.userGoalType) && Objects.equals(this.conversionPixelId, ad.conversionPixelId) && Objects.equals(this.disclaimerMedical, ad.disclaimerMedical);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Ad{");
        sb.append("costType=").append(this.costType);
        sb.append(", linkId=").append(this.linkId);
        sb.append(", approved=").append(this.approved);
        sb.append(", cpa='").append(this.cpa).append("'");
        sb.append(", disclaimerFinance=").append(this.disclaimerFinance);
        sb.append(", cpc='").append(this.cpc).append("'");
        sb.append(", publisherPlatformsAuto=").append(this.publisherPlatformsAuto);
        sb.append(", linkUrl='").append(this.linkUrl).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", publisherPlatforms='").append(this.publisherPlatforms).append("'");
        sb.append(", campaignId=").append(this.campaignId);
        sb.append(", category2Id=").append(this.category2Id);
        sb.append(", adFormat=").append(this.adFormat);
        sb.append(", cpm='").append(this.cpm).append("'");
        sb.append(", createTime=").append(this.createTime);
        sb.append(", hasCampaignBudgetOptimization=").append(this.hasCampaignBudgetOptimization);
        sb.append(", adPlatformNoAdNetwork=").append(this.adPlatformNoAdNetwork);
        sb.append(", disclaimerFinanceLicenseNo='").append(this.disclaimerFinanceLicenseNo).append("'");
        sb.append(", autobidding=").append(this.autobidding);
        sb.append(", category1Id=").append(this.category1Id);
        sb.append(", startTime=").append(this.startTime);
        sb.append(", impressionsLimit=").append(this.impressionsLimit);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", status=").append(this.status);
        sb.append(", goalType=").append(this.goalType);
        sb.append(", autobiddingMaxCost='").append(this.autobiddingMaxCost).append("'");
        sb.append(", stopTime=").append(this.stopTime);
        sb.append(", dayLimit='").append(this.dayLimit).append("'");
        sb.append(", video=").append(this.video);
        sb.append(", weeklyScheduleUseHolidays=").append(this.weeklyScheduleUseHolidays);
        sb.append(", allLimit='").append(this.allLimit).append("'");
        sb.append(", impressionsLimited=").append(this.impressionsLimited);
        sb.append(", weeklyScheduleHours='").append(this.weeklyScheduleHours).append("'");
        sb.append(", updateTime=").append(this.updateTime);
        sb.append(", suggestedCriteria=").append(this.suggestedCriteria);
        sb.append(", adPlatformNoWall=").append(this.adPlatformNoWall);
        sb.append(", disclaimerSupplements=").append(this.disclaimerSupplements);
        sb.append(", ocpm='").append(this.ocpm).append("'");
        sb.append(", impressionsLimitPeriod=").append(this.impressionsLimitPeriod);
        sb.append(", linkOwnerId=").append(this.linkOwnerId);
        sb.append(", linkType=").append(this.linkType);
        sb.append(", conversionEventId=").append(this.conversionEventId);
        sb.append(", disclaimerSpecialist=").append(this.disclaimerSpecialist);
        sb.append(", adPlatform=").append(this.adPlatform);
        sb.append(", disclaimerFinanceName='").append(this.disclaimerFinanceName).append("'");
        sb.append(", eventsRetargetingGroups=").append(this.eventsRetargetingGroups);
        sb.append(", ageRestriction=").append(this.ageRestriction);
        sb.append(", isPromo=").append(this.isPromo);
        sb.append(", userGoalType=").append(this.userGoalType);
        sb.append(", conversionPixelId=").append(this.conversionPixelId);
        sb.append(", disclaimerMedical=").append(this.disclaimerMedical);
        sb.append('}');
        return sb.toString();
    }
}
