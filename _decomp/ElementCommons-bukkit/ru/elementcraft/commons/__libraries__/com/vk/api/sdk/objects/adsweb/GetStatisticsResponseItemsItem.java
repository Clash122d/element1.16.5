// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetStatisticsResponseItemsItem implements Validable
{
    @SerializedName("ad_unit_id")
    private Integer adUnitId;
    @SerializedName("day_max")
    private String dayMax;
    @SerializedName("day_min")
    private String dayMin;
    @SerializedName("days_count")
    private Integer daysCount;
    @SerializedName("hour_max")
    private String hourMax;
    @SerializedName("hour_min")
    private String hourMin;
    @SerializedName("hours_count")
    private Integer hoursCount;
    @SerializedName("month_max")
    private String monthMax;
    @SerializedName("month_min")
    private String monthMin;
    @SerializedName("months_count")
    private Integer monthsCount;
    @SerializedName("overall_count")
    private Integer overallCount;
    @SerializedName("site_id")
    private Integer siteId;
    
    public Integer getAdUnitId() {
        return this.adUnitId;
    }
    
    public GetStatisticsResponseItemsItem setAdUnitId(final Integer adUnitId) {
        this.adUnitId = adUnitId;
        return this;
    }
    
    public String getDayMax() {
        return this.dayMax;
    }
    
    public GetStatisticsResponseItemsItem setDayMax(final String dayMax) {
        this.dayMax = dayMax;
        return this;
    }
    
    public String getDayMin() {
        return this.dayMin;
    }
    
    public GetStatisticsResponseItemsItem setDayMin(final String dayMin) {
        this.dayMin = dayMin;
        return this;
    }
    
    public Integer getDaysCount() {
        return this.daysCount;
    }
    
    public GetStatisticsResponseItemsItem setDaysCount(final Integer daysCount) {
        this.daysCount = daysCount;
        return this;
    }
    
    public String getHourMax() {
        return this.hourMax;
    }
    
    public GetStatisticsResponseItemsItem setHourMax(final String hourMax) {
        this.hourMax = hourMax;
        return this;
    }
    
    public String getHourMin() {
        return this.hourMin;
    }
    
    public GetStatisticsResponseItemsItem setHourMin(final String hourMin) {
        this.hourMin = hourMin;
        return this;
    }
    
    public Integer getHoursCount() {
        return this.hoursCount;
    }
    
    public GetStatisticsResponseItemsItem setHoursCount(final Integer hoursCount) {
        this.hoursCount = hoursCount;
        return this;
    }
    
    public String getMonthMax() {
        return this.monthMax;
    }
    
    public GetStatisticsResponseItemsItem setMonthMax(final String monthMax) {
        this.monthMax = monthMax;
        return this;
    }
    
    public String getMonthMin() {
        return this.monthMin;
    }
    
    public GetStatisticsResponseItemsItem setMonthMin(final String monthMin) {
        this.monthMin = monthMin;
        return this;
    }
    
    public Integer getMonthsCount() {
        return this.monthsCount;
    }
    
    public GetStatisticsResponseItemsItem setMonthsCount(final Integer monthsCount) {
        this.monthsCount = monthsCount;
        return this;
    }
    
    public Integer getOverallCount() {
        return this.overallCount;
    }
    
    public GetStatisticsResponseItemsItem setOverallCount(final Integer overallCount) {
        this.overallCount = overallCount;
        return this;
    }
    
    public Integer getSiteId() {
        return this.siteId;
    }
    
    public GetStatisticsResponseItemsItem setSiteId(final Integer siteId) {
        this.siteId = siteId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.hoursCount, this.overallCount, this.dayMin, this.hourMax, this.monthMin, this.siteId, this.daysCount, this.hourMin, this.dayMax, this.monthsCount, this.adUnitId, this.monthMax);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetStatisticsResponseItemsItem getStatisticsResponseItemsItem = (GetStatisticsResponseItemsItem)o;
        return Objects.equals(this.adUnitId, getStatisticsResponseItemsItem.adUnitId) && Objects.equals(this.hourMax, getStatisticsResponseItemsItem.hourMax) && Objects.equals(this.hoursCount, getStatisticsResponseItemsItem.hoursCount) && Objects.equals(this.dayMin, getStatisticsResponseItemsItem.dayMin) && Objects.equals(this.monthMin, getStatisticsResponseItemsItem.monthMin) && Objects.equals(this.siteId, getStatisticsResponseItemsItem.siteId) && Objects.equals(this.dayMax, getStatisticsResponseItemsItem.dayMax) && Objects.equals(this.daysCount, getStatisticsResponseItemsItem.daysCount) && Objects.equals(this.monthsCount, getStatisticsResponseItemsItem.monthsCount) && Objects.equals(this.monthMax, getStatisticsResponseItemsItem.monthMax) && Objects.equals(this.hourMin, getStatisticsResponseItemsItem.hourMin) && Objects.equals(this.overallCount, getStatisticsResponseItemsItem.overallCount);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetStatisticsResponseItemsItem{");
        sb.append("adUnitId=").append(this.adUnitId);
        sb.append(", hourMax='").append(this.hourMax).append("'");
        sb.append(", hoursCount=").append(this.hoursCount);
        sb.append(", dayMin='").append(this.dayMin).append("'");
        sb.append(", monthMin='").append(this.monthMin).append("'");
        sb.append(", siteId=").append(this.siteId);
        sb.append(", dayMax='").append(this.dayMax).append("'");
        sb.append(", daysCount=").append(this.daysCount);
        sb.append(", monthsCount=").append(this.monthsCount);
        sb.append(", monthMax='").append(this.monthMax).append("'");
        sb.append(", hourMin='").append(this.hourMin).append("'");
        sb.append(", overallCount=").append(this.overallCount);
        sb.append('}');
        return sb.toString();
    }
}
