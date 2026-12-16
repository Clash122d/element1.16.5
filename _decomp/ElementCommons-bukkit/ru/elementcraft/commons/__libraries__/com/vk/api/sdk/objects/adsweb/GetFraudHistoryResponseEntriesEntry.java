// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetFraudHistoryResponseEntriesEntry implements Validable
{
    @SerializedName("day")
    @Required
    private String day;
    @SerializedName("site_id")
    @Required
    private Integer siteId;
    
    public String getDay() {
        return this.day;
    }
    
    public GetFraudHistoryResponseEntriesEntry setDay(final String day) {
        this.day = day;
        return this;
    }
    
    public Integer getSiteId() {
        return this.siteId;
    }
    
    public GetFraudHistoryResponseEntriesEntry setSiteId(final Integer siteId) {
        this.siteId = siteId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.siteId, this.day);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetFraudHistoryResponseEntriesEntry getFraudHistoryResponseEntriesEntry = (GetFraudHistoryResponseEntriesEntry)o;
        return Objects.equals(this.siteId, getFraudHistoryResponseEntriesEntry.siteId) && Objects.equals(this.day, getFraudHistoryResponseEntriesEntry.day);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetFraudHistoryResponseEntriesEntry{");
        sb.append("siteId=").append(this.siteId);
        sb.append(", day='").append(this.day).append("'");
        sb.append('}');
        return sb.toString();
    }
}
