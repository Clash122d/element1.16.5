// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DemographicStatsPeriodItemBase implements Validable
{
    @SerializedName("clicks_rate")
    private Number clicksRate;
    @SerializedName("impressions_rate")
    private Number impressionsRate;
    
    public Number getClicksRate() {
        return this.clicksRate;
    }
    
    public DemographicStatsPeriodItemBase setClicksRate(final Number clicksRate) {
        this.clicksRate = clicksRate;
        return this;
    }
    
    public Number getImpressionsRate() {
        return this.impressionsRate;
    }
    
    public DemographicStatsPeriodItemBase setImpressionsRate(final Number impressionsRate) {
        this.impressionsRate = impressionsRate;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.clicksRate, this.impressionsRate);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DemographicStatsPeriodItemBase demographicStatsPeriodItemBase = (DemographicStatsPeriodItemBase)o;
        return Objects.equals(this.impressionsRate, demographicStatsPeriodItemBase.impressionsRate) && Objects.equals(this.clicksRate, demographicStatsPeriodItemBase.clicksRate);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DemographicStatsPeriodItemBase{");
        sb.append("impressionsRate=").append(this.impressionsRate);
        sb.append(", clicksRate=").append(this.clicksRate);
        sb.append('}');
        return sb.toString();
    }
}
