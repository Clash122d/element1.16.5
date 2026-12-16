// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Lead implements Validable
{
    @SerializedName("ad_id")
    private Integer adId;
    @SerializedName("answers")
    @Required
    private List<Answer> answers;
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("lead_id")
    @Required
    private Integer leadId;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Integer getAdId() {
        return this.adId;
    }
    
    public Lead setAdId(final Integer adId) {
        this.adId = adId;
        return this;
    }
    
    public List<Answer> getAnswers() {
        return this.answers;
    }
    
    public Lead setAnswers(final List<Answer> answers) {
        this.answers = answers;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public Lead setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getLeadId() {
        return this.leadId;
    }
    
    public Lead setLeadId(final Integer leadId) {
        this.leadId = leadId;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public Lead setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.adId, this.answers, this.userId, this.leadId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Lead lead = (Lead)o;
        return Objects.equals(this.date, lead.date) && Objects.equals(this.adId, lead.adId) && Objects.equals(this.userId, lead.userId) && Objects.equals(this.answers, lead.answers) && Objects.equals(this.leadId, lead.leadId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Lead{");
        sb.append("date=").append(this.date);
        sb.append(", adId=").append(this.adId);
        sb.append(", userId=").append(this.userId);
        sb.append(", answers=").append(this.answers);
        sb.append(", leadId=").append(this.leadId);
        sb.append('}');
        return sb.toString();
    }
}
