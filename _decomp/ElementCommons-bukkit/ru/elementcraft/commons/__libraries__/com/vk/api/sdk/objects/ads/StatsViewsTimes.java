// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StatsViewsTimes implements Validable
{
    @SerializedName("views_ads_times_1")
    private Integer viewsAdsTimes1;
    @SerializedName("views_ads_times_10")
    private Integer viewsAdsTimes10;
    @SerializedName("views_ads_times_11_plus")
    private Integer viewsAdsTimes11Plus;
    @SerializedName("views_ads_times_2")
    private Integer viewsAdsTimes2;
    @SerializedName("views_ads_times_3")
    private Integer viewsAdsTimes3;
    @SerializedName("views_ads_times_4")
    private Integer viewsAdsTimes4;
    @SerializedName("views_ads_times_5")
    private String viewsAdsTimes5;
    @SerializedName("views_ads_times_6")
    private Integer viewsAdsTimes6;
    @SerializedName("views_ads_times_7")
    private Integer viewsAdsTimes7;
    @SerializedName("views_ads_times_8")
    private Integer viewsAdsTimes8;
    @SerializedName("views_ads_times_9")
    private Integer viewsAdsTimes9;
    
    public Integer getViewsAdsTimes1() {
        return this.viewsAdsTimes1;
    }
    
    public StatsViewsTimes setViewsAdsTimes1(final Integer viewsAdsTimes1) {
        this.viewsAdsTimes1 = viewsAdsTimes1;
        return this;
    }
    
    public Integer getViewsAdsTimes10() {
        return this.viewsAdsTimes10;
    }
    
    public StatsViewsTimes setViewsAdsTimes10(final Integer viewsAdsTimes10) {
        this.viewsAdsTimes10 = viewsAdsTimes10;
        return this;
    }
    
    public Integer getViewsAdsTimes11Plus() {
        return this.viewsAdsTimes11Plus;
    }
    
    public StatsViewsTimes setViewsAdsTimes11Plus(final Integer viewsAdsTimes11Plus) {
        this.viewsAdsTimes11Plus = viewsAdsTimes11Plus;
        return this;
    }
    
    public Integer getViewsAdsTimes2() {
        return this.viewsAdsTimes2;
    }
    
    public StatsViewsTimes setViewsAdsTimes2(final Integer viewsAdsTimes2) {
        this.viewsAdsTimes2 = viewsAdsTimes2;
        return this;
    }
    
    public Integer getViewsAdsTimes3() {
        return this.viewsAdsTimes3;
    }
    
    public StatsViewsTimes setViewsAdsTimes3(final Integer viewsAdsTimes3) {
        this.viewsAdsTimes3 = viewsAdsTimes3;
        return this;
    }
    
    public Integer getViewsAdsTimes4() {
        return this.viewsAdsTimes4;
    }
    
    public StatsViewsTimes setViewsAdsTimes4(final Integer viewsAdsTimes4) {
        this.viewsAdsTimes4 = viewsAdsTimes4;
        return this;
    }
    
    public String getViewsAdsTimes5() {
        return this.viewsAdsTimes5;
    }
    
    public StatsViewsTimes setViewsAdsTimes5(final String viewsAdsTimes5) {
        this.viewsAdsTimes5 = viewsAdsTimes5;
        return this;
    }
    
    public Integer getViewsAdsTimes6() {
        return this.viewsAdsTimes6;
    }
    
    public StatsViewsTimes setViewsAdsTimes6(final Integer viewsAdsTimes6) {
        this.viewsAdsTimes6 = viewsAdsTimes6;
        return this;
    }
    
    public Integer getViewsAdsTimes7() {
        return this.viewsAdsTimes7;
    }
    
    public StatsViewsTimes setViewsAdsTimes7(final Integer viewsAdsTimes7) {
        this.viewsAdsTimes7 = viewsAdsTimes7;
        return this;
    }
    
    public Integer getViewsAdsTimes8() {
        return this.viewsAdsTimes8;
    }
    
    public StatsViewsTimes setViewsAdsTimes8(final Integer viewsAdsTimes8) {
        this.viewsAdsTimes8 = viewsAdsTimes8;
        return this;
    }
    
    public Integer getViewsAdsTimes9() {
        return this.viewsAdsTimes9;
    }
    
    public StatsViewsTimes setViewsAdsTimes9(final Integer viewsAdsTimes9) {
        this.viewsAdsTimes9 = viewsAdsTimes9;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.viewsAdsTimes3, this.viewsAdsTimes2, this.viewsAdsTimes1, this.viewsAdsTimes9, this.viewsAdsTimes11Plus, this.viewsAdsTimes8, this.viewsAdsTimes7, this.viewsAdsTimes6, this.viewsAdsTimes5, this.viewsAdsTimes10, this.viewsAdsTimes4);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StatsViewsTimes statsViewsTimes = (StatsViewsTimes)o;
        return Objects.equals(this.viewsAdsTimes10, statsViewsTimes.viewsAdsTimes10) && Objects.equals(this.viewsAdsTimes9, statsViewsTimes.viewsAdsTimes9) && Objects.equals(this.viewsAdsTimes8, statsViewsTimes.viewsAdsTimes8) && Objects.equals(this.viewsAdsTimes7, statsViewsTimes.viewsAdsTimes7) && Objects.equals(this.viewsAdsTimes6, statsViewsTimes.viewsAdsTimes6) && Objects.equals(this.viewsAdsTimes5, statsViewsTimes.viewsAdsTimes5) && Objects.equals(this.viewsAdsTimes4, statsViewsTimes.viewsAdsTimes4) && Objects.equals(this.viewsAdsTimes11Plus, statsViewsTimes.viewsAdsTimes11Plus) && Objects.equals(this.viewsAdsTimes3, statsViewsTimes.viewsAdsTimes3) && Objects.equals(this.viewsAdsTimes2, statsViewsTimes.viewsAdsTimes2) && Objects.equals(this.viewsAdsTimes1, statsViewsTimes.viewsAdsTimes1);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StatsViewsTimes{");
        sb.append("viewsAdsTimes10=").append(this.viewsAdsTimes10);
        sb.append(", viewsAdsTimes9=").append(this.viewsAdsTimes9);
        sb.append(", viewsAdsTimes8=").append(this.viewsAdsTimes8);
        sb.append(", viewsAdsTimes7=").append(this.viewsAdsTimes7);
        sb.append(", viewsAdsTimes6=").append(this.viewsAdsTimes6);
        sb.append(", viewsAdsTimes5='").append(this.viewsAdsTimes5).append("'");
        sb.append(", viewsAdsTimes4=").append(this.viewsAdsTimes4);
        sb.append(", viewsAdsTimes11Plus=").append(this.viewsAdsTimes11Plus);
        sb.append(", viewsAdsTimes3=").append(this.viewsAdsTimes3);
        sb.append(", viewsAdsTimes2=").append(this.viewsAdsTimes2);
        sb.append(", viewsAdsTimes1=").append(this.viewsAdsTimes1);
        sb.append('}');
        return sb.toString();
    }
}
