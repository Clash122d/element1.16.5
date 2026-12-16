// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms.Lead;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetLeadsResponse implements Validable
{
    @SerializedName("leads")
    @Required
    private List<Lead> leads;
    @SerializedName("next_page_token")
    private String nextPageToken;
    
    public List<Lead> getLeads() {
        return this.leads;
    }
    
    public GetLeadsResponse setLeads(final List<Lead> leads) {
        this.leads = leads;
        return this;
    }
    
    public String getNextPageToken() {
        return this.nextPageToken;
    }
    
    public GetLeadsResponse setNextPageToken(final String nextPageToken) {
        this.nextPageToken = nextPageToken;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.nextPageToken, this.leads);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetLeadsResponse getLeadsResponse = (GetLeadsResponse)o;
        return Objects.equals(this.nextPageToken, getLeadsResponse.nextPageToken) && Objects.equals(this.leads, getLeadsResponse.leads);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetLeadsResponse{");
        sb.append("nextPageToken='").append(this.nextPageToken).append("'");
        sb.append(", leads=").append(this.leads);
        sb.append('}');
        return sb.toString();
    }
}
