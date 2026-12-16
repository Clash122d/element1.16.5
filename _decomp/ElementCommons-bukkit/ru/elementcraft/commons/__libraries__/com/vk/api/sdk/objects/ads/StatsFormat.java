// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StatsFormat implements Validable
{
    @SerializedName("clicks")
    private Integer clicks;
    @SerializedName("conversion_count")
    private Integer conversionCount;
    @SerializedName("conversion_cr")
    private String conversionCr;
    @SerializedName("conversions_external")
    private Integer conversionsExternal;
    @SerializedName("ctr")
    private String ctr;
    @SerializedName("day")
    private String day;
    @SerializedName("day_from")
    private String dayFrom;
    @SerializedName("day_to")
    private String dayTo;
    @SerializedName("effective_cost_per_click")
    private String effectiveCostPerClick;
    @SerializedName("effective_cost_per_message")
    private String effectiveCostPerMessage;
    @SerializedName("effective_cost_per_mille")
    private String effectiveCostPerMille;
    @SerializedName("effective_cpf")
    private String effectiveCpf;
    @SerializedName("impressions")
    private Integer impressions;
    @SerializedName("join_rate")
    private Integer joinRate;
    @SerializedName("link_external_clicks")
    private Integer linkExternalClicks;
    @SerializedName("message_sends")
    private Integer messageSends;
    @SerializedName("message_sends_by_any_user")
    private Integer messageSendsByAnyUser;
    @SerializedName("mobile_app_stat")
    private List<MobileStatItem> mobileAppStat;
    @SerializedName("month")
    private String month;
    @SerializedName("overall")
    private Integer overall;
    @SerializedName("reach")
    private Integer reach;
    @SerializedName("spent")
    private String spent;
    @SerializedName("uniq_views_count")
    private Integer uniqViewsCount;
    @SerializedName("video_plays_unique_100_percents")
    private Integer videoPlaysUnique100Percents;
    @SerializedName("video_plays_unique_10_seconds")
    private Integer videoPlaysUnique10Seconds;
    @SerializedName("video_plays_unique_25_percents")
    private Integer videoPlaysUnique25Percents;
    @SerializedName("video_plays_unique_3_seconds")
    private Integer videoPlaysUnique3Seconds;
    @SerializedName("video_plays_unique_50_percents")
    private Integer videoPlaysUnique50Percents;
    @SerializedName("video_plays_unique_75_percents")
    private Integer videoPlaysUnique75Percents;
    @SerializedName("video_plays_unique_started")
    private Integer videoPlaysUniqueStarted;
    @SerializedName("year")
    private Integer year;
    
    public Integer getClicks() {
        return this.clicks;
    }
    
    public StatsFormat setClicks(final Integer clicks) {
        this.clicks = clicks;
        return this;
    }
    
    public Integer getConversionCount() {
        return this.conversionCount;
    }
    
    public StatsFormat setConversionCount(final Integer conversionCount) {
        this.conversionCount = conversionCount;
        return this;
    }
    
    public String getConversionCr() {
        return this.conversionCr;
    }
    
    public StatsFormat setConversionCr(final String conversionCr) {
        this.conversionCr = conversionCr;
        return this;
    }
    
    public Integer getConversionsExternal() {
        return this.conversionsExternal;
    }
    
    public StatsFormat setConversionsExternal(final Integer conversionsExternal) {
        this.conversionsExternal = conversionsExternal;
        return this;
    }
    
    public String getCtr() {
        return this.ctr;
    }
    
    public StatsFormat setCtr(final String ctr) {
        this.ctr = ctr;
        return this;
    }
    
    public String getDay() {
        return this.day;
    }
    
    public StatsFormat setDay(final String day) {
        this.day = day;
        return this;
    }
    
    public String getDayFrom() {
        return this.dayFrom;
    }
    
    public StatsFormat setDayFrom(final String dayFrom) {
        this.dayFrom = dayFrom;
        return this;
    }
    
    public String getDayTo() {
        return this.dayTo;
    }
    
    public StatsFormat setDayTo(final String dayTo) {
        this.dayTo = dayTo;
        return this;
    }
    
    public String getEffectiveCostPerClick() {
        return this.effectiveCostPerClick;
    }
    
    public StatsFormat setEffectiveCostPerClick(final String effectiveCostPerClick) {
        this.effectiveCostPerClick = effectiveCostPerClick;
        return this;
    }
    
    public String getEffectiveCostPerMessage() {
        return this.effectiveCostPerMessage;
    }
    
    public StatsFormat setEffectiveCostPerMessage(final String effectiveCostPerMessage) {
        this.effectiveCostPerMessage = effectiveCostPerMessage;
        return this;
    }
    
    public String getEffectiveCostPerMille() {
        return this.effectiveCostPerMille;
    }
    
    public StatsFormat setEffectiveCostPerMille(final String effectiveCostPerMille) {
        this.effectiveCostPerMille = effectiveCostPerMille;
        return this;
    }
    
    public String getEffectiveCpf() {
        return this.effectiveCpf;
    }
    
    public StatsFormat setEffectiveCpf(final String effectiveCpf) {
        this.effectiveCpf = effectiveCpf;
        return this;
    }
    
    public Integer getImpressions() {
        return this.impressions;
    }
    
    public StatsFormat setImpressions(final Integer impressions) {
        this.impressions = impressions;
        return this;
    }
    
    public Integer getJoinRate() {
        return this.joinRate;
    }
    
    public StatsFormat setJoinRate(final Integer joinRate) {
        this.joinRate = joinRate;
        return this;
    }
    
    public Integer getLinkExternalClicks() {
        return this.linkExternalClicks;
    }
    
    public StatsFormat setLinkExternalClicks(final Integer linkExternalClicks) {
        this.linkExternalClicks = linkExternalClicks;
        return this;
    }
    
    public Integer getMessageSends() {
        return this.messageSends;
    }
    
    public StatsFormat setMessageSends(final Integer messageSends) {
        this.messageSends = messageSends;
        return this;
    }
    
    public Integer getMessageSendsByAnyUser() {
        return this.messageSendsByAnyUser;
    }
    
    public StatsFormat setMessageSendsByAnyUser(final Integer messageSendsByAnyUser) {
        this.messageSendsByAnyUser = messageSendsByAnyUser;
        return this;
    }
    
    public List<MobileStatItem> getMobileAppStat() {
        return this.mobileAppStat;
    }
    
    public StatsFormat setMobileAppStat(final List<MobileStatItem> mobileAppStat) {
        this.mobileAppStat = mobileAppStat;
        return this;
    }
    
    public String getMonth() {
        return this.month;
    }
    
    public StatsFormat setMonth(final String month) {
        this.month = month;
        return this;
    }
    
    public Integer getOverall() {
        return this.overall;
    }
    
    public StatsFormat setOverall(final Integer overall) {
        this.overall = overall;
        return this;
    }
    
    public Integer getReach() {
        return this.reach;
    }
    
    public StatsFormat setReach(final Integer reach) {
        this.reach = reach;
        return this;
    }
    
    public String getSpent() {
        return this.spent;
    }
    
    public StatsFormat setSpent(final String spent) {
        this.spent = spent;
        return this;
    }
    
    public Integer getUniqViewsCount() {
        return this.uniqViewsCount;
    }
    
    public StatsFormat setUniqViewsCount(final Integer uniqViewsCount) {
        this.uniqViewsCount = uniqViewsCount;
        return this;
    }
    
    public Integer getVideoPlaysUnique100Percents() {
        return this.videoPlaysUnique100Percents;
    }
    
    public StatsFormat setVideoPlaysUnique100Percents(final Integer videoPlaysUnique100Percents) {
        this.videoPlaysUnique100Percents = videoPlaysUnique100Percents;
        return this;
    }
    
    public Integer getVideoPlaysUnique10Seconds() {
        return this.videoPlaysUnique10Seconds;
    }
    
    public StatsFormat setVideoPlaysUnique10Seconds(final Integer videoPlaysUnique10Seconds) {
        this.videoPlaysUnique10Seconds = videoPlaysUnique10Seconds;
        return this;
    }
    
    public Integer getVideoPlaysUnique25Percents() {
        return this.videoPlaysUnique25Percents;
    }
    
    public StatsFormat setVideoPlaysUnique25Percents(final Integer videoPlaysUnique25Percents) {
        this.videoPlaysUnique25Percents = videoPlaysUnique25Percents;
        return this;
    }
    
    public Integer getVideoPlaysUnique3Seconds() {
        return this.videoPlaysUnique3Seconds;
    }
    
    public StatsFormat setVideoPlaysUnique3Seconds(final Integer videoPlaysUnique3Seconds) {
        this.videoPlaysUnique3Seconds = videoPlaysUnique3Seconds;
        return this;
    }
    
    public Integer getVideoPlaysUnique50Percents() {
        return this.videoPlaysUnique50Percents;
    }
    
    public StatsFormat setVideoPlaysUnique50Percents(final Integer videoPlaysUnique50Percents) {
        this.videoPlaysUnique50Percents = videoPlaysUnique50Percents;
        return this;
    }
    
    public Integer getVideoPlaysUnique75Percents() {
        return this.videoPlaysUnique75Percents;
    }
    
    public StatsFormat setVideoPlaysUnique75Percents(final Integer videoPlaysUnique75Percents) {
        this.videoPlaysUnique75Percents = videoPlaysUnique75Percents;
        return this;
    }
    
    public Integer getVideoPlaysUniqueStarted() {
        return this.videoPlaysUniqueStarted;
    }
    
    public StatsFormat setVideoPlaysUniqueStarted(final Integer videoPlaysUniqueStarted) {
        this.videoPlaysUniqueStarted = videoPlaysUniqueStarted;
        return this;
    }
    
    public Integer getYear() {
        return this.year;
    }
    
    public StatsFormat setYear(final Integer year) {
        this.year = year;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.mobileAppStat, this.year, this.reach, this.messageSendsByAnyUser, this.effectiveCpf, this.videoPlaysUnique75Percents, this.messageSends, this.videoPlaysUnique3Seconds, this.videoPlaysUniqueStarted, this.uniqViewsCount, this.dayTo, this.dayFrom, this.joinRate, this.day, this.effectiveCostPerMessage, this.videoPlaysUnique50Percents, this.effectiveCostPerClick, this.ctr, this.spent, this.videoPlaysUnique10Seconds, this.videoPlaysUnique100Percents, this.conversionCr, this.impressions, this.effectiveCostPerMille, this.conversionCount, this.month, this.clicks, this.overall, this.linkExternalClicks, this.videoPlaysUnique25Percents, this.conversionsExternal);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StatsFormat statsFormat = (StatsFormat)o;
        return Objects.equals(this.messageSendsByAnyUser, statsFormat.messageSendsByAnyUser) && Objects.equals(this.year, statsFormat.year) && Objects.equals(this.reach, statsFormat.reach) && Objects.equals(this.videoPlaysUnique50Percents, statsFormat.videoPlaysUnique50Percents) && Objects.equals(this.videoPlaysUniqueStarted, statsFormat.videoPlaysUniqueStarted) && Objects.equals(this.effectiveCostPerMille, statsFormat.effectiveCostPerMille) && Objects.equals(this.dayTo, statsFormat.dayTo) && Objects.equals(this.linkExternalClicks, statsFormat.linkExternalClicks) && Objects.equals(this.uniqViewsCount, statsFormat.uniqViewsCount) && Objects.equals(this.effectiveCpf, statsFormat.effectiveCpf) && Objects.equals(this.conversionsExternal, statsFormat.conversionsExternal) && Objects.equals(this.videoPlaysUnique75Percents, statsFormat.videoPlaysUnique75Percents) && Objects.equals(this.day, statsFormat.day) && Objects.equals(this.joinRate, statsFormat.joinRate) && Objects.equals(this.ctr, statsFormat.ctr) && Objects.equals(this.videoPlaysUnique25Percents, statsFormat.videoPlaysUnique25Percents) && Objects.equals(this.effectiveCostPerMessage, statsFormat.effectiveCostPerMessage) && Objects.equals(this.messageSends, statsFormat.messageSends) && Objects.equals(this.spent, statsFormat.spent) && Objects.equals(this.conversionCount, statsFormat.conversionCount) && Objects.equals(this.videoPlaysUnique3Seconds, statsFormat.videoPlaysUnique3Seconds) && Objects.equals(this.impressions, statsFormat.impressions) && Objects.equals(this.videoPlaysUnique10Seconds, statsFormat.videoPlaysUnique10Seconds) && Objects.equals(this.month, statsFormat.month) && Objects.equals(this.effectiveCostPerClick, statsFormat.effectiveCostPerClick) && Objects.equals(this.conversionCr, statsFormat.conversionCr) && Objects.equals(this.clicks, statsFormat.clicks) && Objects.equals(this.overall, statsFormat.overall) && Objects.equals(this.dayFrom, statsFormat.dayFrom) && Objects.equals(this.videoPlaysUnique100Percents, statsFormat.videoPlaysUnique100Percents) && Objects.equals(this.mobileAppStat, statsFormat.mobileAppStat);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StatsFormat{");
        sb.append("messageSendsByAnyUser=").append(this.messageSendsByAnyUser);
        sb.append(", year=").append(this.year);
        sb.append(", reach=").append(this.reach);
        sb.append(", videoPlaysUnique50Percents=").append(this.videoPlaysUnique50Percents);
        sb.append(", videoPlaysUniqueStarted=").append(this.videoPlaysUniqueStarted);
        sb.append(", effectiveCostPerMille='").append(this.effectiveCostPerMille).append("'");
        sb.append(", dayTo='").append(this.dayTo).append("'");
        sb.append(", linkExternalClicks=").append(this.linkExternalClicks);
        sb.append(", uniqViewsCount=").append(this.uniqViewsCount);
        sb.append(", effectiveCpf='").append(this.effectiveCpf).append("'");
        sb.append(", conversionsExternal=").append(this.conversionsExternal);
        sb.append(", videoPlaysUnique75Percents=").append(this.videoPlaysUnique75Percents);
        sb.append(", day='").append(this.day).append("'");
        sb.append(", joinRate=").append(this.joinRate);
        sb.append(", ctr='").append(this.ctr).append("'");
        sb.append(", videoPlaysUnique25Percents=").append(this.videoPlaysUnique25Percents);
        sb.append(", effectiveCostPerMessage='").append(this.effectiveCostPerMessage).append("'");
        sb.append(", messageSends=").append(this.messageSends);
        sb.append(", spent='").append(this.spent).append("'");
        sb.append(", conversionCount=").append(this.conversionCount);
        sb.append(", videoPlaysUnique3Seconds=").append(this.videoPlaysUnique3Seconds);
        sb.append(", impressions=").append(this.impressions);
        sb.append(", videoPlaysUnique10Seconds=").append(this.videoPlaysUnique10Seconds);
        sb.append(", month='").append(this.month).append("'");
        sb.append(", effectiveCostPerClick='").append(this.effectiveCostPerClick).append("'");
        sb.append(", conversionCr='").append(this.conversionCr).append("'");
        sb.append(", clicks=").append(this.clicks);
        sb.append(", overall=").append(this.overall);
        sb.append(", dayFrom='").append(this.dayFrom).append("'");
        sb.append(", videoPlaysUnique100Percents=").append(this.videoPlaysUnique100Percents);
        sb.append(", mobileAppStat=").append(this.mobileAppStat);
        sb.append('}');
        return sb.toString();
    }
}
