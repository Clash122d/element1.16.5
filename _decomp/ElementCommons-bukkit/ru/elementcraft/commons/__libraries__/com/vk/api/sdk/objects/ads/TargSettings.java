// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TargSettings extends Criteria implements Validable
{
    @SerializedName("campaign_id")
    private String campaignId;
    @SerializedName("id")
    private String id;
    
    public String getCampaignId() {
        return this.campaignId;
    }
    
    public TargSettings setCampaignId(final String campaignId) {
        this.campaignId = campaignId;
        return this;
    }
    
    public String getId() {
        return this.id;
    }
    
    public TargSettings setId(final String id) {
        this.id = id;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.campaignId, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TargSettings targSettings = (TargSettings)o;
        return Objects.equals(this.id, targSettings.id) && Objects.equals(this.campaignId, targSettings.campaignId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TargSettings{");
        sb.append("id='").append(this.id).append("'");
        sb.append(", campaignId='").append(this.campaignId).append("'");
        sb.append('}');
        return sb.toString();
    }
}
