// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddressTimetableDay implements Validable
{
    @SerializedName("break_close_time")
    private Integer breakCloseTime;
    @SerializedName("break_open_time")
    private Integer breakOpenTime;
    @SerializedName("close_time")
    @Required
    private Integer closeTime;
    @SerializedName("open_time")
    @Required
    private Integer openTime;
    
    public Integer getBreakCloseTime() {
        return this.breakCloseTime;
    }
    
    public AddressTimetableDay setBreakCloseTime(final Integer breakCloseTime) {
        this.breakCloseTime = breakCloseTime;
        return this;
    }
    
    public Integer getBreakOpenTime() {
        return this.breakOpenTime;
    }
    
    public AddressTimetableDay setBreakOpenTime(final Integer breakOpenTime) {
        this.breakOpenTime = breakOpenTime;
        return this;
    }
    
    public Integer getCloseTime() {
        return this.closeTime;
    }
    
    public AddressTimetableDay setCloseTime(final Integer closeTime) {
        this.closeTime = closeTime;
        return this;
    }
    
    public Integer getOpenTime() {
        return this.openTime;
    }
    
    public AddressTimetableDay setOpenTime(final Integer openTime) {
        this.openTime = openTime;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.breakOpenTime, this.breakCloseTime, this.closeTime, this.openTime);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AddressTimetableDay addressTimetableDay = (AddressTimetableDay)o;
        return Objects.equals(this.breakOpenTime, addressTimetableDay.breakOpenTime) && Objects.equals(this.openTime, addressTimetableDay.openTime) && Objects.equals(this.breakCloseTime, addressTimetableDay.breakCloseTime) && Objects.equals(this.closeTime, addressTimetableDay.closeTime);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddressTimetableDay{");
        sb.append("breakOpenTime=").append(this.breakOpenTime);
        sb.append(", openTime=").append(this.openTime);
        sb.append(", breakCloseTime=").append(this.breakCloseTime);
        sb.append(", closeTime=").append(this.closeTime);
        sb.append('}');
        return sb.toString();
    }
}
