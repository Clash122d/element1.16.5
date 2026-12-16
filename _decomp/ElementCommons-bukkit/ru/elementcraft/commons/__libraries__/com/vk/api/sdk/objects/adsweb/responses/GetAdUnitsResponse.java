// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.GetAdUnitsResponseAdUnitsAdUnit;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetAdUnitsResponse implements Validable
{
    @SerializedName("ad_units")
    private List<GetAdUnitsResponseAdUnitsAdUnit> adUnits;
    @SerializedName("count")
    @Required
    private Integer count;
    
    public List<GetAdUnitsResponseAdUnitsAdUnit> getAdUnits() {
        return this.adUnits;
    }
    
    public GetAdUnitsResponse setAdUnits(final List<GetAdUnitsResponseAdUnitsAdUnit> adUnits) {
        this.adUnits = adUnits;
        return this;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetAdUnitsResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.adUnits);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetAdUnitsResponse getAdUnitsResponse = (GetAdUnitsResponse)o;
        return Objects.equals(this.adUnits, getAdUnitsResponse.adUnits) && Objects.equals(this.count, getAdUnitsResponse.count);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetAdUnitsResponse{");
        sb.append("adUnits=").append(this.adUnits);
        sb.append(", count=").append(this.count);
        sb.append('}');
        return sb.toString();
    }
}
