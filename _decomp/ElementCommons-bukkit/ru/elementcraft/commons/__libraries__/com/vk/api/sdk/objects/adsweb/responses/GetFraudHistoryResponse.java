// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.GetFraudHistoryResponseEntriesEntry;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetFraudHistoryResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("entries")
    private List<GetFraudHistoryResponseEntriesEntry> entries;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetFraudHistoryResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<GetFraudHistoryResponseEntriesEntry> getEntries() {
        return this.entries;
    }
    
    public GetFraudHistoryResponse setEntries(final List<GetFraudHistoryResponseEntriesEntry> entries) {
        this.entries = entries;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.entries, this.count);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetFraudHistoryResponse getFraudHistoryResponse = (GetFraudHistoryResponse)o;
        return Objects.equals(this.entries, getFraudHistoryResponse.entries) && Objects.equals(this.count, getFraudHistoryResponse.count);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetFraudHistoryResponse{");
        sb.append("entries=").append(this.entries);
        sb.append(", count=").append(this.count);
        sb.append('}');
        return sb.toString();
    }
}
