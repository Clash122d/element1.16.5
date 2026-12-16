// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.GetSitesResponseSitesSite;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetSitesResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("sites")
    private List<GetSitesResponseSitesSite> sites;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetSitesResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<GetSitesResponseSitesSite> getSites() {
        return this.sites;
    }
    
    public GetSitesResponse setSites(final List<GetSitesResponseSitesSite> sites) {
        this.sites = sites;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.sites);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetSitesResponse getSitesResponse = (GetSitesResponse)o;
        return Objects.equals(this.count, getSitesResponse.count) && Objects.equals(this.sites, getSitesResponse.sites);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetSitesResponse{");
        sb.append("count=").append(this.count);
        sb.append(", sites=").append(this.sites);
        sb.append('}');
        return sb.toString();
    }
}
