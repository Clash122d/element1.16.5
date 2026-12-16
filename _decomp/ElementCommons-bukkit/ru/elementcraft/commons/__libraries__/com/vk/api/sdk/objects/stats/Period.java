// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stats;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Period implements Validable
{
    @SerializedName("activity")
    private Activity activity;
    @SerializedName("period_from")
    private Integer periodFrom;
    @SerializedName("period_to")
    private Integer periodTo;
    @SerializedName("reach")
    private Reach reach;
    @SerializedName("visitors")
    private Views visitors;
    
    public Activity getActivity() {
        return this.activity;
    }
    
    public Period setActivity(final Activity activity) {
        this.activity = activity;
        return this;
    }
    
    public Integer getPeriodFrom() {
        return this.periodFrom;
    }
    
    public Period setPeriodFrom(final Integer periodFrom) {
        this.periodFrom = periodFrom;
        return this;
    }
    
    public Integer getPeriodTo() {
        return this.periodTo;
    }
    
    public Period setPeriodTo(final Integer periodTo) {
        this.periodTo = periodTo;
        return this;
    }
    
    public Reach getReach() {
        return this.reach;
    }
    
    public Period setReach(final Reach reach) {
        this.reach = reach;
        return this;
    }
    
    public Views getVisitors() {
        return this.visitors;
    }
    
    public Period setVisitors(final Views visitors) {
        this.visitors = visitors;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.visitors, this.periodTo, this.activity, this.reach, this.periodFrom);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Period period = (Period)o;
        return Objects.equals(this.visitors, period.visitors) && Objects.equals(this.activity, period.activity) && Objects.equals(this.reach, period.reach) && Objects.equals(this.periodFrom, period.periodFrom) && Objects.equals(this.periodTo, period.periodTo);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Period{");
        sb.append("visitors=").append(this.visitors);
        sb.append(", activity=").append(this.activity);
        sb.append(", reach=").append(this.reach);
        sb.append(", periodFrom=").append(this.periodFrom);
        sb.append(", periodTo=").append(this.periodTo);
        sb.append('}');
        return sb.toString();
    }
}
