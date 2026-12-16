// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetSitesResponseSitesSite implements Validable
{
    @SerializedName("domains")
    private String domains;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("status_moder")
    private String statusModer;
    @SerializedName("status_user")
    private String statusUser;
    
    public String getDomains() {
        return this.domains;
    }
    
    public GetSitesResponseSitesSite setDomains(final String domains) {
        this.domains = domains;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public GetSitesResponseSitesSite setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getStatusModer() {
        return this.statusModer;
    }
    
    public GetSitesResponseSitesSite setStatusModer(final String statusModer) {
        this.statusModer = statusModer;
        return this;
    }
    
    public String getStatusUser() {
        return this.statusUser;
    }
    
    public GetSitesResponseSitesSite setStatusUser(final String statusUser) {
        this.statusUser = statusUser;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.statusUser, this.domains, this.id, this.statusModer);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetSitesResponseSitesSite getSitesResponseSitesSite = (GetSitesResponseSitesSite)o;
        return Objects.equals(this.statusModer, getSitesResponseSitesSite.statusModer) && Objects.equals(this.domains, getSitesResponseSitesSite.domains) && Objects.equals(this.statusUser, getSitesResponseSitesSite.statusUser) && Objects.equals(this.id, getSitesResponseSitesSite.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetSitesResponseSitesSite{");
        sb.append("statusModer='").append(this.statusModer).append("'");
        sb.append(", domains='").append(this.domains).append("'");
        sb.append(", statusUser='").append(this.statusUser).append("'");
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
